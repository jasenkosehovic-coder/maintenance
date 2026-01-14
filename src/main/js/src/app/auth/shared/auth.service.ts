import { Injectable, Output, EventEmitter } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, throwError, of } from 'rxjs';
import { LoginRequestPayload } from '../../pages/login/dto/login-request.payload';
import { LoginResponse } from '../../pages/login/dto/login-response.payload';
import { LoginDataResponse, UserMessageDTO } from '../../pages/login/dto/loginData-response';
import { map, tap, catchError } from 'rxjs/operators';
import { Router } from '@angular/router';
import { environment } from '../../../environments/environment';
import { jwtDecode } from 'jwt-decode';

@Injectable({
  providedIn: 'root',
})
export class AuthService {

  @Output() loggedIn: EventEmitter<boolean> = new EventEmitter();
  @Output() username: EventEmitter<string> = new EventEmitter();

  private readonly fallbackIdleTimeoutMs = 5 * 60 * 1000;
  private readonly lastActivityKey = 'lastActivityAt';
  private readonly tokenTtlKey = 'accessTokenTtlMs';
  private readonly selectedAircraftKey = 'selectedAircraftId';
  private readonly selectedAircraftLabelKey = 'selectedAircraftLabel';
  private tokenRefreshTimeout: any;

  constructor(private httpClient: HttpClient,
    private router: Router) {
    this.initActivityTracking();
  }


  login(loginRequestPayload: LoginRequestPayload): Observable<boolean> {
    return this.httpClient.post<LoginDataResponse>(`${environment.apiUrl}/auth/login`,
      loginRequestPayload).pipe(map(data => {

        this.storeDataTokens(data);
        this.updateLastActivity();
        this.scheduleTokenRefresh();

        this.loggedIn.emit(true);
        this.username.emit(data.username);
        return true;
      }));
  }

  refreshToken() {
    const refreshToken = this.getRefreshToken();

    return this.httpClient.post<LoginResponse>(`${environment.apiUrl}/auth/refresh`,
      {},
      {
        headers: {
          Authorization: `Bearer ${refreshToken}`
        }
      })
      .pipe(tap(response => {
        this.storeTokens(response);
        this.scheduleTokenRefresh();
      }));
  }

  scheduleTokenRefresh(): void {
    this.clearTokenRefreshTimer();

    const expiresAtMs = this.getExpiresAtMs();
    if (!expiresAtMs) return;

    const expiresIn = expiresAtMs - Date.now();

    const refreshTime = expiresIn;

    if (refreshTime > 0) {
      this.tokenRefreshTimeout = setTimeout(() => {
        if (this.isIdleTooLong() || this.isRefreshTokenExpired()) {
          this.logout();
          return;
        }

        this.refreshToken().subscribe();
      }, refreshTime);
    }
  }

  private storeTokens(response: LoginResponse): void {
    sessionStorage.setItem('authenticationToken', response.authenticationToken);
    sessionStorage.setItem('username', response.username);
    sessionStorage.setItem('refreshToken', response.refreshToken);
    sessionStorage.setItem('expiresAt', this.toExpiresAtMsString(response.expiresAt));
    this.setTokenTtl(response.expiresAt);
  }

  private storeDataTokens(response: LoginDataResponse): void {

    sessionStorage.setItem('authenticationToken', response.authenticationToken);
    sessionStorage.setItem('refreshToken', response.refreshToken);
    sessionStorage.setItem('expiresAt', this.toExpiresAtMsString(response.expiresAt));
    sessionStorage.setItem('username', response.username);
    sessionStorage.setItem('userId', response.userId?.toString() ?? '');
    this.setTokenTtl(response.expiresAt);

    sessionStorage.setItem('companyId', response.companyId?.toString() ?? '');
    sessionStorage.setItem('companyName', response.companyName ?? '');
    sessionStorage.setItem('companyPicture', response.companyPicture ?? '');
    sessionStorage.setItem('companyPictureType', response.companyPictureType ?? '');
    sessionStorage.setItem('firstName', response.firstName ?? '');
    sessionStorage.setItem('lastName', response.lastName ?? '');
    sessionStorage.setItem('mail', response.mail ?? '');
    sessionStorage.setItem('oib', response.oib ?? '');
    sessionStorage.setItem('userPicture', response.picture ?? '');
    sessionStorage.setItem('userPictureType', response.pictureType ?? '');
    sessionStorage.setItem('licenceDate', this.toDateString(response.licenceDate));

    // Roles kao JSON array
    if (response.roles) {
      sessionStorage.setItem('roles', JSON.stringify(response.roles));
    }
    if (response.userMessageList) {
      sessionStorage.setItem('userMessageList', JSON.stringify(response.userMessageList));
    }
  }


  logout(): void {
    const username = this.getUserName();

    if (username) {
      this.httpClient.post(
        `${environment.apiUrl}/auth/logout`,
        {},
        {
          headers: {
            'Username': username
          }
        }
      ).subscribe({
        next: () => console.log('Logged out on server for user: ' + username),
        error: err => console.warn('Server logout error for :' + username, err)
      });
    }

    sessionStorage.removeItem('username');
    sessionStorage.removeItem('userId');
    sessionStorage.removeItem('refreshToken');
    sessionStorage.removeItem('expiresAt');
    sessionStorage.removeItem('authenticationToken');

    sessionStorage.removeItem('companyId');
    sessionStorage.removeItem('companyName');
    sessionStorage.removeItem('companyPicture');
    sessionStorage.removeItem('companyPictureType');
    sessionStorage.removeItem('firstName');
    sessionStorage.removeItem('lastName');
    sessionStorage.removeItem('mail');
    sessionStorage.removeItem('oib');
    sessionStorage.removeItem('userPicture');
    sessionStorage.removeItem('userPictureType');
    sessionStorage.removeItem('licenceDate');

    sessionStorage.removeItem('roles');
    sessionStorage.removeItem('userMessageList');
    sessionStorage.removeItem('lastActivityAt');
    sessionStorage.removeItem(this.selectedAircraftKey);
    sessionStorage.removeItem(this.selectedAircraftLabelKey);
    sessionStorage.removeItem(this.lastActivityKey);
    sessionStorage.removeItem(this.tokenTtlKey);
    this.clearTokenRefreshTimer();
    this.router.navigate(['/login']);
  }

  clearTokenRefreshTimer(): void {
    if (this.tokenRefreshTimeout) {
      clearTimeout(this.tokenRefreshTimeout);
    }
  }

  ensureValidToken(): Observable<boolean> {
    if (!this.getJwtToken()) {
      return of(false);
    }

    if (!this.isAccessTokenExpired()) {
      return of(true);
    }

    if (this.isRefreshTokenExpired()) {
      this.logout();
      return of(false);
    }

    if (this.isIdleTooLong()) {
      this.logout();
      return of(false);
    }

    return this.refreshToken().pipe(
      map(() => true),
      catchError(() => {
        this.logout();
        return of(false);
      })
    );
  }

  getJwtToken() {
    return sessionStorage.getItem('authenticationToken');
  }

  getUserName() {
    return sessionStorage.getItem('username');
  }

  getUserId(): number | null {
    const value = sessionStorage.getItem('userId');
    return value ? Number(value) : null;
  }

  setSelectedAircraftId(aircraftId: number | null): void {
    if (aircraftId == null || Number.isNaN(aircraftId)) {
      sessionStorage.removeItem(this.selectedAircraftKey);
      return;
    }
    sessionStorage.setItem(this.selectedAircraftKey, String(aircraftId));
  }

  getSelectedAircraftId(): number | null {
    const value = sessionStorage.getItem(this.selectedAircraftKey);
    return value ? Number(value) : null;
  }

  setSelectedAircraftLabel(label: string | null): void {
    if (!label) {
      sessionStorage.removeItem(this.selectedAircraftLabelKey);
      return;
    }
    sessionStorage.setItem(this.selectedAircraftLabelKey, label);
  }

  getSelectedAircraftLabel(): string {
    return sessionStorage.getItem(this.selectedAircraftLabelKey) ?? '';
  }
  getRefreshToken() {
    return sessionStorage.getItem('refreshToken');
  }

  isLoggedIn(): boolean {
    return this.getJwtToken() != null && !this.isAccessTokenExpired();
  }

  getExpiresAt(): string | null {
    return sessionStorage.getItem('expiresAt');
  }

  isAccessTokenExpired(): boolean {
    const expiresAtMs = this.getExpiresAtMs();
    if (!expiresAtMs) return true;

    return Date.now() >= expiresAtMs;
  }

  isRefreshTokenExpired(): boolean {
    const token = this.getRefreshToken();
    if (!token) return true;

    try {
      const decoded: any = jwtDecode(token);
      if (!decoded || typeof decoded.exp !== 'number') {
        return true;
      }

      return Date.now() >= decoded.exp * 1000;
    } catch {
      return true;
    }
  }

  getRolesByJwt(): string[] {
    const token = this.getJwtToken();
    if (!token) return [];

    const decoded: any = jwtDecode(token);
    return decoded.roles || [];
  }

  hasRole(role: string): boolean {
    return this.getRolesByJwt().includes(role);
  }

  getCompanyId(): number | null {
    const value = sessionStorage.getItem('companyId');
    return value ? Number(value) : null;
  }

  getCompanyName(): string {
    return sessionStorage.getItem('companyName') ?? '';
  }

  getCompanyPicture(): string {
    return sessionStorage.getItem('companyPicture') ?? '';
  }

  getCompanyPictureType(): string {
    return sessionStorage.getItem('companyPictureType') ?? '';
  }

  getFirstName(): string {
    return sessionStorage.getItem('firstName') ?? '';
  }

  getLastName(): string {
    return sessionStorage.getItem('lastName') ?? '';
  }

  getMail(): string {
    return sessionStorage.getItem('mail') ?? '';
  }

  getOib(): string {
    return sessionStorage.getItem('oib') ?? '';
  }

  getUserPicture(): string {
    return sessionStorage.getItem('userPicture') ?? '';
  }

  getUserPictureType(): string {
    return sessionStorage.getItem('userPictureType') ?? '';
  }

  getLicenceDate(): string | null {
    return sessionStorage.getItem('licenceDate');
  }

  getRoles(): string[] {
    return JSON.parse(sessionStorage.getItem('roles') ?? '[]');
  }

  getUserMessages(): UserMessageDTO[] {
    return JSON.parse(sessionStorage.getItem('userMessageList') ?? '[]');
  }

  private initActivityTracking(): void {
    if (typeof window === 'undefined') {
      return;
    }

    const update = () => this.updateLastActivity();
    ['click', 'keydown', 'mousemove', 'scroll', 'touchstart'].forEach(event => {
      window.addEventListener(event, update, { passive: true });
    });
  }

  private updateLastActivity(): void {
    sessionStorage.setItem(this.lastActivityKey, String(Date.now()));
  }

  private getIdleTimeoutMs(): number {
    const stored = Number(sessionStorage.getItem(this.tokenTtlKey));
    if (Number.isFinite(stored) && stored > 0) {
      return stored;
    }

    return this.fallbackIdleTimeoutMs;
  }

  private isIdleTooLong(): boolean {
    const lastActivity = Number(sessionStorage.getItem(this.lastActivityKey));
    if (!Number.isFinite(lastActivity)) {
      return false;
    }

    return Date.now() - lastActivity >= this.getIdleTimeoutMs();
  }

  private getExpiresAtMs(): number | null {
    const expiresAt = this.getExpiresAt();
    if (!expiresAt) return null;

    const numeric = Number(expiresAt);
    if (Number.isFinite(numeric)) {
      return numeric;
    }

    const parsed = new Date(expiresAt).getTime();
    if (Number.isNaN(parsed)) return null;

    return parsed;
  }

  private setTokenTtl(expiresAt: string | Date | number): void {
    const expiresAtMs = this.toExpiresAtMs(expiresAt);
    if (!expiresAtMs) return;

    const ttl = expiresAtMs - Date.now();
    if (ttl > 0) {
      sessionStorage.setItem(this.tokenTtlKey, String(ttl));
    }
  }

  private toExpiresAtMs(expiresAt: string | Date | number): number | null {
    if (typeof expiresAt === 'string') {
      const numeric = Number(expiresAt);
      if (Number.isFinite(numeric)) {
        return numeric;
      }

      const parsed = new Date(expiresAt).getTime();
      return Number.isNaN(parsed) ? null : parsed;
    }

    if (typeof expiresAt === 'number') {
      return expiresAt;
    }

    const parsed = new Date(expiresAt).getTime();
    return Number.isNaN(parsed) ? null : parsed;
  }

  private toDateString(value: string | Date | number | null | undefined): string {
    if (!value) {
      return '';
    }

    if (typeof value === 'string') {
      const trimmed = value.trim();
      const match = trimmed.match(/^(\d{4}-\d{2}-\d{2})/);
      if (match) {
        return match[1];
      }
      const parsed = new Date(trimmed);
      if (!Number.isNaN(parsed.getTime())) {
        return parsed.toISOString().slice(0, 10);
      }
      return '';
    }

    if (typeof value === 'number') {
      const parsed = new Date(value);
      return Number.isNaN(parsed.getTime()) ? '' : parsed.toISOString().slice(0, 10);
    }

    const parsed = new Date(value);
    return Number.isNaN(parsed.getTime()) ? '' : parsed.toISOString().slice(0, 10);
  }

  private toExpiresAtMsString(expiresAt: string | Date | number): string {
    if (typeof expiresAt === 'string') {
      const numeric = Number(expiresAt);
      if (Number.isFinite(numeric)) {
        return String(numeric);
      }

      const parsed = new Date(expiresAt).getTime();
      return Number.isNaN(parsed) ? '' : String(parsed);
    }

    if (typeof expiresAt === 'number') {
      return String(expiresAt);
    }

    return String(new Date(expiresAt).getTime());
  }

}
