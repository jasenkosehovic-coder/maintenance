# Copilot Instructions for CAMO Maintenance Dashboard

## Project Overview
CoreUI Angular 20 admin dashboard template with JWT authentication, role-based access control, and integrated charts. The app uses standalone components (no NgModules), lazy-loaded routes, and CoreUI component library for UI.

## Architecture Patterns

### Authentication & Authorization
- **Service**: AuthService (src/app/auth/shared/) handles JWT token lifecycle, automatic token refresh 1 minute before expiry
- **Guards**: AuthGuard and AdminGuard (src/app/auth/) protect routes  
- **Interceptor**: TokenInterceptor (src/app/) attaches JWT to requests, handles 401/403 errors
- **Token Storage**: localStorage keys are `authenticationToken`, `refreshToken`, `expiresAt`, `username`
- **Role-Based Navigation**: nav-data-roles.ts filters navigation items by user roles from AuthService

### Component Structure
- **Standalone Components**: All components use `imports: [...]` array (no modules)
- **Lazy Loading**: Feature routes use `loadComponent()` and `loadChildren()` with dynamic imports
- **Tests**: Use `TestBed.configureTestingModule()` with component imports, setup `IconSetService` before creating fixture
- **State Management**: Mostly reactive with RxJS operators (`tap`, `catchError`, `takeUntilDestroyed`)

### Routing & Navigation
- **Config**: app.routes.ts is root configuration; DefaultLayoutComponent serves as shell layout
- **Feature Routes**: Each view (dashboard, forms, etc.) has `routes.ts` file with child routes
- **Hash Location**: Routes use hash-based routing (`withHashLocation()`)
- **Layout Wrapper**: DefaultLayoutComponent filters nav items by user roles in constructor

## Critical Developer Workflows

### Build & Dev
```bash
npm start          # Dev server on http://localhost:4200 (auto-opens)
npm build          # Production build to dist/
npm watch          # Build in watch mode
npm test           # Run Karma/Jasmine tests in Chrome
```

### API Configuration
- **Base URL**: environment.ts defines `apiUrl: 'http://localhost:8080/api/v1'`
- **Endpoints**: Login at `/auth/login`, token refresh at `/auth/refresh/token`, exclude these from interceptor

### Testing
- **Setup Pattern**: Import `IconSetService`, set `iconSubset` before `createComponent()`
- **Async Components**: Use `waitForAsync()` for charts/animations, `NoopAnimationsModule` for tabs
- **Cleanup**: Some tests need `{ teardown: { destroyAfterEach: false } }` to avoid "Injector already destroyed" errors

## Project-Specific Conventions

### Code Style
- **Dependency Injection**: Use `inject()` helper or constructor parameters (modern pattern in AppComponent)
- **File Structure**: Component file + template (.html) + styles (.scss) + .spec.ts in same folder
- **Naming**: Components end with `.component.ts`, services with `.service.ts`, guards/interceptors with descriptive names
- **SCSS Modules**: styles.scss is entry point; custom vars in _custom.scss

### CoreUI Integration
- **Icon Setup**: IconSetService (src/app/icons/icon-subset.ts) must be configured with icon subset before component creation
- **Modules**: Import specific modules (CardModule, FormModule, GridModule) not whole library
- **Button/Form Directives**: Use coreui directives like `[cDropdownToggle]`, `[cButtonSubmit]` for consistency

### Data Models
- **DTOs**: In `pages/login/dto/` folder for request/response payloads
- **Interfaces**: Type navigation items with `INavDataWithRoles` (extends CoreUI `INavData`)

## Common Tasks & Patterns

### Adding a New Feature Route
1. Create feature folder in `src/app/views/[feature]/`
2. Add `routes.ts` with lazy-loaded child routes
3. Add route to `app.routes.ts` with `loadChildren()`
4. Create views as standalone components with CoreUI imports
5. Add tests using TestBed pattern with IconSetService setup

### Adding Authenticated API Call
1. Inject `HttpClient` in component/service
2. Call endpoint with full URL using `environment.apiUrl`
3. TokenInterceptor automatically attaches JWT
4. Handle errors: 401 triggers logout, 403 handled in interceptor

### Modifying Navigation
- Edit _nav.ts (src/app/layout/default-layout/) for structure/labels
- Add `roles: ['admin', 'user']` property to items to filter by role
- DefaultLayoutComponent filters in constructor via `authService.getRoles()`

## Integration Points

### External APIs
- Backend at `http://localhost:8080/api/v1` (configurable in environment files)
- Authentication: POST `/auth/login`, POST `/auth/refresh/token`
- JWT format: Decoded via `jwt-decode` library in AuthService

### Dependencies
- **@coreui/angular**: UI components, SidebarModule, DropdownModule, etc.
- **@coreui/icons-angular**: Icon rendering, requires IconSetService configuration
- **chart.js + @coreui/angular-chartjs**: Dashboard charts
- **rxjs**: Observable-based async patterns (v7.8+)
- **lodash-es**: Utility functions (tree-shaking friendly)

## Performance & Build Targets

- **Prod Bundle Limits**: 7MB initial, 2KB component styles max (enforced in angular.json)
- **Route Preloading**: None configured (explicit lazy loading only)
- **Tree Shaking**: Use named imports from @coreui, use `lodash-es` not `lodash`

## Debugging Tips

1. **Token Issues**: Check localStorage for `authenticationToken`, `expiresAt`; verify refresh endpoint returns valid token
2. **Route Guard Failures**: Verify `AuthService.getRoles()` includes required role; check guard implementation
3. **Component Not Rendering**: Ensure CoreUI modules imported in component's `imports` array; IconSetService configured
4. **Test Failures**: Most require `TestBed.configureTestingModule()` setup; add `provideRouter([])` if routing used; configure IconSetService before fixture creation
