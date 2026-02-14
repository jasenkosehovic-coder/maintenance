# Copilot Instructions for CamoMaintenance

## Project Overview
CamoMaintenance is a full-stack Spring Boot and Angular application designed for maintenance management. It features JWT authentication, role-based access control, and report generation capabilities.

## Architecture
- **Backend**: Spring Boot 3.5, REST API at `/api/v1/*`, context root `/camo`
- **Frontend**: Angular 20 with standalone components and CoreUI dashboard
- **Database**: MySQL with Hibernate ORM

### Key Components
- **Entities**: Represent the data model, auto-generated from the database schema.
- **DTOs**: Data Transfer Objects for communication between client and server.
- **Repositories**: Spring Data JPA interfaces for data access.
- **Services**: Business logic layer, handling operations and transactions.

## Developer Workflows
### Building the Project
Run the following command to build both frontend and backend:
```bash
mvn clean install
```

### Running the Application
To run the backend:
```bash
mvn spring-boot:run -D"spring-boot.run.profiles"=dev
```
Frontend can be started with:
```bash
cd src/main/js && npm start
```

### Testing
- **Backend Tests**: Use Mockito and Spring Test framework.
```bash
mvn test
```
- **Frontend Tests**: Use Karma and Jasmine.
```bash
cd src/main/js && npm test
```

## Project-Specific Conventions
- **DTO Naming**: Use `ComponentRequestDTO` and `ComponentResponseDTO` for component data.
- **Repository Methods**: Naming conventions like `findBy...` for query methods.

## Integration Points
- **JWT Authentication**: Handled in `AuthController` and `AuthService`.
- **Email Notifications**: Managed by `MailService` with async processing.

## Cross-Component Communication
- **State Management**: Use RxJS for state sharing across components.
- **HTTP Calls**: All communication with the backend is done via REST endpoints.

## Example Updates
### Adding a New Column to the Component Table
1. **Entity Update**: Add a new field `private String group;` in the `Component` entity class.
2. **DTO Update**: Add the same field in `ComponentRequestDTO` and `ComponentResponseDTO`.
3. **Repository**: Ensure the repository methods accommodate the new field if necessary.
4. **Service**: Update service methods to handle the new field appropriately.

Full-stack Spring Boot 3.5 + Angular 20 maintenance management system with JWT authentication, role-based access control, PDF/Excel report generation, and email notifications.

## Architecture Overview

### Full-Stack Integration
- **Backend**: Spring Boot 3.5 (Java 21), REST API at `/api/v1/*`, context root `/camo`
- **Frontend**: Angular 20 standalone components, CoreUI dashboard, hash-based routing
- **Database**: MySQL with Hibernate ORM (entity generation from DB schema)
- **Key Features**: JWT auth, async email, report generation (Jasper/POI), PDF manipulation (iText)
- **Build**: Maven root build with npm for frontend; both run via `mvn clean install`

### Request Flow
1. Angular sends JWT token via `Authorization: Bearer <token>` header (TokenInterceptor)
2. Backend validates JWT in JwtAuthFilter → SecurityConfig chain
3. @PreAuthorize annotations enforce role-based method security
4. Response includes refresh token if expired (1-min buffer logic)
5. Frontend handles 401/403 → redirects to login (AuthGuard)

## Critical Developer Workflows

### Local Development Setup
```bash
# Terminal 1: Start MySQL docker container (Windows: use WSL)
sudo docker run --name mysql-server -e MYSQL_ROOT_PASSWORD=6asp2nk \
  -e MYSQL_DATABASE=camo_maintenance -e MYSQL_USER=jasa_amer \
  -e MYSQL_PASSWORD=sokop123 -p 3306:3306 -d mysql:8.0

# Terminal 2: Full-stack build (builds frontend + backend)
mvn clean install

# Terminal 3: Run backend (picks up changes via spring-boot plugin)
mvn spring-boot:run -D"spring-boot.run.profiles"=dev
# Backend available at: http://localhost:8080/camo

# Terminal 4: Run frontend dev server
cd src/main/js && npm start
# Frontend available at: http://localhost:4200
```

### Generate JPA Entities from Database
```bash
mvn clean install -P generate-entity-mysql
# Generates entities in src/main/java from hibernate.reveng.xml mapping
```

### Testing & Quality
```bash
# Backend unit tests (Mockito + Spring Test)
mvn test

# Frontend tests (Karma + Jasmine)
cd src/main/js && npm test

# Frontend production build
cd src/main/js && npm build
```

## Backend Architecture Patterns

### Project Structure
- `controller/`: REST endpoints (e.g., AuthController, AircraftController)
- `service/`: Business logic with @Transactional (e.g., AuthenticationService, MailService)
- `repositories/`: Spring Data JPA interfaces
- `dto/`: Data transfer objects (e.g., AuthRequest, AuthResponse)
- `entites/`: JPA entities (auto-generated from DB)
- `mapper/`: MapStruct mappers for DTO ↔ Entity conversion
- `config/`: SecurityConfig, JpaConfig, CorsConfigProperties, etc.
- `security/`: JwtAuthFilter, AuthService with token lifecycle
- `exception/`: Custom exception handling
- `util/`: Helper classes

### Authentication & JWT
- **Token Flow**: AuthController.login() → AuthService.authenticate() creates access + refresh tokens
- **Validation**: JwtAuthFilter checks Authorization header, sets SecurityContextHolder
- **Refresh**: 1-minute pre-expiry buffer triggers refresh-token endpoint
- **Logout**: Username blacklisted in-memory (UserContextService)
- **Config Source**: JwtConfigProperties reads from application.yml (`jwt.secret`, `jwt.expirationMs`)

### Data Access Layer
- All repositories extend `CrudRepository<Entity, ID>`
- Entities are JPA-annotated POJOs (generated via hibernate-tools-maven-plugin)
- Query methods use naming conventions: `findByUsername()`, `findByAircraftId()`
- Transactions: @Transactional on service methods (read-only optimization available)
- Profile separation: dev/test/prod with different datasources in application.yml

### Async Operations
- **Email**: MailService uses @Async for non-blocking notifications
- **Reports**: Jasper/POI processing offloaded to thread pool
- **Enable**: @EnableAsync on main class (already configured)

## Frontend Architecture Patterns

### Component & Module System
- **No NgModules**: Pure standalone components with `imports: [...]` array
- **Lazy Loading**: Feature modules use `loadComponent()` and `loadChildren()`
- **Layout**: DefaultLayoutComponent wraps feature routes, filters nav items by user roles
- **Routing**: app.routes.ts is root config; features have child routes.ts files
- **Hash Routing**: Uses `withHashLocation()` for SPA compatibility

### Authentication Integration
- **AuthService** (src/app/auth/shared/auth.service.ts): Manages JWT lifecycle
  - `login()` → stores tokens in localStorage, sets `authenticationToken`, `refreshToken`, `expiresAt`, `username`
  - Auto-refresh 1 min before expiry via interval subscription
  - `getToken()` and `getRefreshToken()` accessors for TokenInterceptor
- **TokenInterceptor**: Adds `Authorization: Bearer <token>` header; catches 401/403 → redirect to /login
- **AuthGuard**: Checks `isAuthenticated()` before route activation
- **AdminGuard**: Checks `hasRole('ADMIN')` before route activation
- **Role-Based Nav**: nav-data-roles.ts filters navigation items via `AuthService.getUserRoles()`

### API Configuration
- **Base URL**: environment.ts defines `apiUrl: 'http://localhost:8080/api/v1'`
- **Endpoints**: Exclude `/auth/login` and `/auth/refresh` from token injection in interceptor
- **Error Handling**: Interceptor catches 401 (expired token) and 403 (insufficient permissions)

### Testing Conventions
- **Setup**: Import `IconSetService`, call `iconSubset([])` before `createComponent()`
- **Async Tests**: Use `waitForAsync()` wrapper for chart/animation dependent tests
- **Module Imports**: Always include required services/pipes in TestBed imports array
- **Cleanup Issues**: Some tests need `{ teardown: { destroyAfterEach: false } }` to prevent "Injector already destroyed" errors

## Project-Specific Conventions

### Code Patterns
- **Dependency Injection**: Constructor parameters preferred for services; use `inject()` helper for standalone logic
- **Reactive Programming**: Prefer RxJS operators (`tap`, `catchError`, `takeUntilDestroyed`) over imperative code
- **MapStruct Mappers**: Auto-generate via annotation processor; methods named `dtoToEntity()`, `entityToDto()`
- **Request/Response Models**: Always use DTOs for API contracts, never expose entities directly

### File Organization
**Java Side:**
- Entity class + Repository interface in same folder hierarchy
- Service class wraps repository, adds business logic
- Controller method → Service method mapping is 1:1 (thin controllers)
- Use Lombok `@Data`, `@Getter`, `@Setter` to reduce boilerplate

**Angular Side:**
- Component folder contains: component.ts, component.html, component.scss, component.spec.ts
- Shared services in `src/app/shared/` (e.g., auth, notification services)
- Feature modules organize by domain (users, aircraft, parts)
- Validators in shared/validators.ts with custom functions for form validation

### Report Generation
- **Jasper Reports**: JasperReports 7.1.0 for complex reports; templates in resources/templates/
- **Excel**: Apache POI 5.4.0 for spreadsheet exports; use POI's streaming API for large datasets
- **PDF**: iText 5.5.13 for PDF manipulation; use for form filling, watermarking

### Database Management
- Schema versions: SQL scripts in src/main/resources/sql/ (v1-v4)
- Apply on first run: mysql-connector-java creates tables if `ddl-auto: update` in application.yml
- Entity generation: Run `-P generate-entity-mysql` after schema changes; uses hibernate.reveng.xml mapping
- Migrations: Add new v*.sql scripts; manual execution or auto via Spring

### Email System
- **Service**: MailService with @Async methods for non-blocking delivery
- **Template**: notificationMailTemplate.html in templates/ folder (Thymeleaf)
- **Builder**: MailContentBuilder prepares HTML body
- **Config**: SMTP settings in application.yml (profile-specific)

## Cross-Component Communication

- **State Sharing**: AuthService is singleton; other state via RxJS Subjects/BehaviorSubjects
- **HTTP Calls**: All backend communication via REST endpoints; JSON request/response bodies
- **Error Handling**: Backend returns consistent error DTOs; frontend maps to user notifications
- **Logout Flow**: Backend invalidates token; frontend clears localStorage and navigates to /login

## Key Files Reference

| Component | File(s) |
|-----------|---------|
| JWT Config | src/main/java/.../config/JwtConfigProperties.java |
| Security Chain | src/main/java/.../config/SecurityConfig.java |
| Auth Endpoints | src/main/java/.../controller/AuthController.java |
| Auth Logic | src/main/java/.../security/AuthService.java |
| Angular Auth | src/main/js/src/app/auth/shared/auth.service.ts |
| JWT Filter | src/main/java/.../security/JwtAuthFilter.java |
| Root Routes | src/main/js/src/app/app.routes.ts |
| Build Config | pom.xml (root), src/main/js/angular.json |
| DB Config | src/main/resources/application.yml, hibernate.properties |
| Entity Mapping | src/main/resources/hibernate/hibernate.reveng.xml |
