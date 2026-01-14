# WARP.md

This file provides guidance to WARP (warp.dev) when working with code in this repository.

## Build, run, and test

### Backend (Spring Boot / Maven)

The backend is a Spring Boot 3 / Java 21 application defined by `pom.xml` with the main class `com.itteam.camo.CamoMaintenance`.

Preferred on Windows is the Maven Wrapper `mvnw.cmd` from the repo root; `mvn` works if Maven is installed globally.

- **Full build (backend + tests)**
  - PowerShell / cmd from repo root:
    - `./mvnw.cmd clean install`

- **Generate JPA entities from the database**
  - Uses the `generate-entity-mysql` Maven profile and Hibernate reverse-engineering config under `src/main/resources/hibernate/`:
    - `./mvnw.cmd clean install -P generate-entity-mysql`

- **Run the backend (dev/test/prod profiles)**
  - Context path and port are configured in `src/main/resources/application.yml`:
    - Port: `8080`
    - Context path: `/camo`
  - Run with an explicit Spring profile (example `dev`):
    - `./mvnw.cmd spring-boot:run -D"spring-boot.run.profiles"=dev`
  - After start, the base URL is:
    - `http://localhost:8080/camo`

- **Run all backend tests**
  - `./mvnw.cmd test`

- **Run a single backend test class / method**
  - Single class (example existing test):
    - `./mvnw.cmd -Dtest=camoMaintenanceTests test`
  - Single test method in a class:
    - `./mvnw.cmd -Dtest=ClassName#methodName test`

### Frontend (Angular CoreUI dashboard)

The frontend Angular 20 / CoreUI app lives under `src/main/js` and is managed via the `package.json` there.

From `src/main/js`:

- **Install dependencies**
  - `npm install`

- **Dev server (auto-open browser)**
  - `npm start`
  - Serves the app at `http://localhost:4200` with hot reload.

- **Build frontend**
  - `npm run build`
  - Angular CLI also supports `ng build` directly if installed globally.

- **Run all unit tests (Karma/Jasmine)**
  - `npm test`
  - Equivalent to `ng test` using the Angular CLI.

- **Run a single frontend test file**
  - Angular CLI supports including specific spec files, e.g.:
    - `ng test --include src/app/path/to/your.component.spec.ts`
  - Alternatively, focus tests within a spec using Jasmine’s `fdescribe` / `fit` when debugging.

### Database and supporting services

- The backend uses a MySQL database named `camo_maintenance`, configured via `spring.datasource.*` properties in `src/main/resources/application.yml` and in `src/main/resources/hibernate/hibernate.properties` (for reverse engineering).
- The root `README.md` contains Docker instructions for running a local MySQL 8 container named `mysql-server` and initializing its schema via `script-mysql.sh`. Use those instructions as the source of truth; do not duplicate credentials in new files.

## Backend architecture (Spring Boot)

### Package layout and responsibilities

Backend Java code is under `src/main/java/com/itteam/camo` with the following high-level structure:

- `CamoMaintenance` – main Spring Boot application class
  - Annotated with `@SpringBootApplication`, `@EnableAsync`, and `@EnableTransactionManagement`.
  - Starts the app and logs that the main class is starting.

- `config`
  - **`SecurityConfig`**
    - Configures stateless Spring Security with JWT-based auth.
    - CORS enabled via `corsConfigurationSource()` and `CorsConfigProperties`.
    - Endpoint rules:
      - `/api/v1/auth/**` and `/api/v1/appinfo` are public.
      - Swagger/OpenAPI endpoints (`/swagger-ui/**`, `/v3/api-docs/**`, etc.) are public.
      - `/api/v1/admin/**` requires role `admin`.
      - `/api/v1/**` requires role `user`.
      - `/api/**` is currently permitted for all with a `// TODO this is just for developing` comment – tightening this is a likely future hardening step.
    - Registers `JwtAuthFilter` before `UsernamePasswordAuthenticationFilter`.
    - Uses `NoOpPasswordEncoder` with a `//TODO just for testing` comment; switching to `BCryptPasswordEncoder` will affect how passwords are stored/validated.
  - **`CorsConfigProperties`**
    - Binds `cors-configuration.*` properties from `application.yml` (allowed origins, headers, methods, exposed headers, credentials).
  - **`JwtConfigProperties`**
    - Binds `jwt.*` settings from `application.yml` (secret, token lifetimes, lockout thresholds, etc.).
  - **`WebConfig`**
    - Implements `WebMvcConfigurer`.
    - Adds global CORS mappings using values from `CorsConfigProperties`.
    - Registers resource handlers for Swagger UI and WebJars.
  - **`TomcatConfig`**
    - Customizes the embedded Tomcat `Connector` to use `https` as the scheme (even though SSL is disabled by default in `application.yml`). This is relevant if SSL is later enabled.

- `controller`
  - REST controllers under `/api/v1/...` handling application use cases.
  - **`AuthController`**
    - Base path `/api/v1/auth`.
    - `POST /login` – delegates to `AuthService.authenticate`, returning a `LoginData` DTO with tokens and user context.
    - `POST /refresh` – reads `Authorization` header (`Bearer <refreshToken>`) and calls `AuthService.refreshToken`.
    - `POST /logout` – uses a `Username` header to clear the stored refresh token via `AuthService.logout`.
  - **`UsersController`**
    - Base path `/api/v1/users`.
    - CRUD-style endpoints:
      - `GET /` – list users as `UserResponseDTO` using `UsersService.getUsers()`.
      - `POST /` – create a user from `UserRequestDTO` (transactional).
      - `PUT /{userName}` – update existing user.
      - `DELETE /{userName}` – delete a single user.
      - `POST /delete-many` – bulk delete by list of usernames.
  - Other controllers (`AdminController`, `AircraftController`, `AtlController`, `CompaniesController`, `RolesController`, `UserAircraftsController`, `UserMessageController`, `AppInfoController`) follow the same pattern: thin HTTP layer delegating to services and returning DTOs.

- `service`
  - Houses business logic and orchestrates repositories, security context, and utilities.
  - **`AuthService`**
    - Core authentication service used by `AuthController`.
    - Responsibilities:
      - Validates login credentials with `UsersRepository.findByUserAndPass` and current date.
      - Tracks login attempts per username and IP via `LoginAttemptService`; blocks accounts that exceed the configured max attempts.
      - On successful auth, derives roles from associated `UserRoles`, generates access/refresh tokens via `JwtService`, stores refresh token and last login on the `Users` entity, and populates a `LoginData` DTO (including roles, company info, license date, and user-specific messages from `UserMessageService`).
      - Refreshes tokens by validating the submitted refresh token against the user’s stored value and expiration.
      - Logout clears the stored refresh token and updates audit fields.
      - `revokeAccessToken` persists a token into `RevokedTokens` to invalidate it server-side.
  - **`JwtService`**
    - Wraps `io.jsonwebtoken` operations, using the symmetric key and lifetimes from `JwtConfigProperties`.
    - Generates access tokens (with `roles` claim) and refresh tokens.
    - Extracts username and expiration from JWTs.
    - Validates refresh tokens against the user record and expiration.
  - **`UsersService`**
    - CRUD operations for `Users` and associated roles/aircraft.
    - Enforces business rules such as:
      - Usernames must be unique and non-blank.
      - Current logged-in user (from `AuthenticationService.getCurrentUserName()`) cannot delete themself (applies to single and bulk deletes).
      - Role assignments are managed via `UserRoles` entities; old roles are deleted and replaced atomically.
    - Maps entities to DTOs in `toResponseUserDto`, including active roles, company, and license date.
  - Additional services (`AircraftService`, `UserMessageService`, `MailService`, `MailContentBuilder`, `UserContextService`, etc.) encapsulate their respective domains (aircraft management, user notifications, email sending, per-request user context, etc.).

- `repositories`
  - Spring Data JPA repositories for the entity model under `entites`.
  - Examples: `UsersRepository`, `RolesRepository`, `CompaniesRepository`, `RevokedTokensRepository`, `UserAircraftsRepository`, `UserMessageRepository`.
  - Provide query methods such as `findByUserName`, `findAllWithRelations`, `existsByToken`, and bulk operations like `deleteByUsers`.

- `entites` (JPA entity model)
  - Contains the DB-mapped entities for CAMO maintenance concepts, e.g.:
    - Users & security: `Users`, `Roles`, `UserRoles`, `RevokedTokens`, `UserAircrafts`, `UserMessage`.
    - Domain model: `Aircraft`, `Component`, `TaskDefinition`, `TaskTypes`, `ParagraphInformation*`, `Si*` entities, `Companies`, `Countries`, `Zone`, etc.
  - The `hibernate3-maven-plugin` configuration plus `hibernate.properties` and `hibernate.reveng.xml` support regenerating entities directly from the MySQL schema when needed.

- `dto`
  - Request/response data transfer objects for controllers, including:
    - Auth: `AuthRequest`, `AuthResponse`, `LoginData`.
    - User/admin: `UserRequestDTO`, `UserResponseDTO`, `UserAircraftDTO`, `RoleOptionDTO`, `CompanyOptionDTO`, `Aircraft*DTO`, `Atl*DTO`, etc.
  - **Response envelope**:
    - `UnifiedResponse<T>` is a generic wrapper with fields `response` and `isSuccessful`.
    - `ResponseFactory.getResponse` builds `ResponseEntity<UnifiedResponse<T>>` with the appropriate HTTP status and success flag; used heavily by the global error handler.

- `exception`
  - Custom exception hierarchy: `ResourceNotFoundException`, `ResourceExistsException`, `UnauthorizedException`, `AuthorizationFailedException`, `BadRequestException`, `BusinessRuleException`, `NoContentFoundException`, `ParseException`, `FileUploadException`, `FileDeletionException`, `InvalidDataException`, `HashMissmatchException`, `ConversionException`, `HttpErrorException`, `ReportExportException`, `ForbiddenException`, etc.
  - **`ErrorHandler`** (`@ControllerAdvice`)
    - Centralizes exception handling and logging.
    - For each exception type, builds an `ErrorResponse` (timestamp, HTTP status, error text, exception trace, and a list of messages) and returns it wrapped in `UnifiedResponse<ErrorResponse>` via `ResponseFactory`.
    - A final catch-all `@ExceptionHandler(Exception.class)` returns a 500 response and logs the full stack trace.

- `security`
  - **`JwtAuthFilter`**
    - A `OncePerRequestFilter` that processes incoming requests (except those under `/api/v1/auth/`).
    - Extracts the `Authorization: Bearer <token>` header, validates that the token is not revoked (`RevokedTokensRepository`), checks expiration, loads the `Users` entity by username, and populates the Spring Security context with a `UsernamePasswordAuthenticationToken` whose authorities are derived from user roles (`ROLE_<roleCode>`).
  - **`LoginAttemptService`** (not opened here, but wired into `AuthService`)
    - Manages per-username/IP login attempt counters and lockout logic using thresholds from `JwtConfigProperties`.

- `mapper`
  - MapStruct-based mappers (e.g. `UserMapper`) to map between entity model and DTOs, leveraging the MapStruct processor configured in `pom.xml`.

- `model`
  - Email-related models such as `MailContent` and `NotificationEmail`, used by the mailing services.

- `util`
  - General-purpose helpers for file and document handling and other utilities:
    - `ExcelHelper`, `PdfHelper`, `MergePdfFiles` for report/export functionality.
    - `FileHelper`, `FileHashGenerator`, `TempMultipartFile` for file upload and integrity operations.
    - `MessageUtil`, `GeneralHelper` for smaller shared helpers.

- `src/main/resources`
  - `application.yml` – central configuration for server port/context path, datasource, JPA, logging, mail, JWT, CORS, and frontend base URL (`app.frontend.baseUrl`).
  - `hibernate/hibernate.properties` and `hibernate.reveng.xml` – DB connection and type-mapping configuration used by the Hibernate tools plugin.

- Tests
  - `src/test/java/com/itteam/camo/camoMaintenanceTests` is a `@SpringBootTest` that verifies the application context loads; more granular tests are generally authored per domain/service/controller.

## Frontend architecture (Angular / CoreUI dashboard)

The Angular app in `src/main/js` is based on the CoreUI Free Angular Admin Template and customized for the CAMO Maintenance dashboard. The following details summarize the important conventions and integration points (largely captured in `.github/copilot-instructions.md`).

### Authentication and authorization (frontend)

- **Auth service and JWT lifecycle**
  - `AuthService` (under `src/app/auth/shared/`) manages JWT access/refresh token lifecycle.
  - Implements automatic token refresh approximately one minute before expiry.
  - Persists auth state in `localStorage` with specific keys:
    - `authenticationToken`
    - `refreshToken`
    - `expiresAt`
    - `username`

- **Route guards**
  - `AuthGuard` and `AdminGuard` (under `src/app/auth/`) protect routes based on authentication state and roles.

- **HTTP interceptor**
  - `TokenInterceptor` (in `src/app/`) attaches the JWT access token to outgoing HTTP requests.
  - Skips authentication endpoints (e.g., login and refresh) that must be called without an existing token.
  - Handles 401/403 errors centrally (e.g., by redirecting to login or clearing session).

- **Role-based navigation**
  - Navigation items are described in `nav-data-roles.ts`, which extends CoreUI `INavData` to include allowed roles (`INavDataWithRoles`).
  - `DefaultLayoutComponent` uses `AuthService` to obtain the current user roles and filters navigation items at runtime so users only see options they’re authorized for.

- **API base URL**
  - Frontend `environment.ts` defines `apiUrl`, pointing to the backend REST API, e.g. `http://localhost:8080/api/v1`.
  - Auth endpoints used by the frontend:
    - `POST /auth/login`
    - `POST /auth/refresh`
  - These are expected to align with `AuthController` on the backend and are excluded from interceptor token handling where appropriate.

### Component and routing patterns

- **Standalone components**
  - The Angular app uses standalone components (no NgModules) with an `imports: [...]` array per component instead of module-level declarations.

- **Lazy-loaded routes**
  - Root routing config is defined in `app.routes.ts`, using `DefaultLayoutComponent` as the shell layout.
  - Feature domains use their own `routes.ts` files and are lazily loaded via `loadComponent()` / `loadChildren()` with dynamic imports.
  - Routing uses hash-based navigation via `withHashLocation()` to improve compatibility with certain hosting setups.

- **State management**
  - Relies primarily on RxJS streams with operators such as `tap`, `catchError`, and `takeUntilDestroyed` for cleanup.

### Testing conventions (frontend)

- **TestBed setup**
  - Component tests use `TestBed.configureTestingModule()` with standalone component imports.
  - `IconSetService` must be provided and configured with the icon subset (from `src/app/icons/icon-subset.ts`) before calling `TestBed.createComponent()`; missing this is a common cause of failing tests when icons are used.

- **Async and animations**
  - For components using charts or animations, tests often wrap setup in `waitForAsync()`.
  - `NoopAnimationsModule` is included in tests for components that use Angular animations (e.g., tabs) to stabilize timing.

- **Teardown configuration**
  - Some tests require `{ teardown: { destroyAfterEach: false } }` in the TestBed configuration to avoid "Injector already destroyed" errors.

- **Routing in tests**
  - When a component depends on routing, `provideRouter([])` (or similar minimal route setup) is typically added to the test module providers.

### CoreUI integration

- **Icon system**
  - `IconSetService` is used globally and must be configured with a curated `iconSubset` to avoid bundling the entire CoreUI icon set.

- **Component imports**
  - Only import the specific CoreUI Angular modules needed by a component (e.g., `CardModule`, `FormModule`, `GridModule`, dropdown modules) rather than importing the entire library.

- **Directives and styling**
  - Uses CoreUI directives such as `[cDropdownToggle]`, `[cButtonSubmit]`, etc., for consistent styling and behavior.
  - Global SCSS entrypoint is `styles.scss`, with custom overrides in `_custom.scss`.

### Data models and navigation types

- DTO-style interfaces (e.g., login request/response, navigation models) are colocated with their feature folders (e.g., `pages/login/dto/`).
- Navigation items use a custom interface `INavDataWithRoles` that extends CoreUI’s `INavData` to include an array of role identifiers for filtering.

### Typical cross-cutting flows

- **End-to-end login flow**
  1. User submits credentials from the Angular login page.
  2. Frontend posts to backend `/api/v1/auth/login` (per `environment.apiUrl`).
  3. Backend `AuthController` delegates to `AuthService.authenticate`, which validates credentials and returns `LoginData` containing JWTs, roles, and user info.
  4. Angular’s `AuthService` stores tokens and metadata in `localStorage` and updates in-memory auth state.
  5. Subsequent HTTP calls include the JWT via `TokenInterceptor` and are authorized server-side by `SecurityConfig` and `JwtAuthFilter`.
  6. Navigation is filtered by role so users see only authorized sections.

- **Adding a new authenticated API call (frontend)**
  1. Inject `HttpClient` into a component or service.
  2. Build the URL using `environment.apiUrl` and the desired backend path.
  3. Rely on `TokenInterceptor` to attach the access token.
  4. Handle 401/403 responses according to existing interceptor and UI patterns.

## Repository-specific notes for Warp

- When modifying security:
  - Review both `SecurityConfig` and `JwtAuthFilter` to understand which paths are public, which are protected, and how roles map to endpoints.
  - Be mindful of the temporary `permitAll()` configuration for `/api/**` – hardening this will require updating the Angular app if it calls endpoints outside `/api/v1/...`.

- When working on user/role features:
  - Keep `Users`, `Roles`, `UserRoles`, and `UserAircrafts` entities and their repositories in sync with `UsersService` logic (especially around cascade deletes and business rules preventing self-deletion).

- When generating or updating entities from the database:
  - The `generate-entity-mysql` profile uses the reverse-engineering configuration in `src/main/resources/hibernate/` and may overwrite generated classes. Hand-edited entities should be reviewed before regenerating.

- Configuration-sensitive changes:
  - Central application settings (DB connections, mail, JWT, CORS, frontend base URL) live in `src/main/resources/application.yml`. Consider environment-specific overrides rather than changing values inline.

- For frontend changes involving navigation or roles:
  - Update both the CoreUI nav configuration (`_nav.ts` / `nav-data-roles.ts`) and the backend security configuration if new routes require new role mappings.
