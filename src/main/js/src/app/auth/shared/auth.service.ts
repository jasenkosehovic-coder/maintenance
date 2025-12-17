import { Injectable, Output, EventEmitter } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { LoginRequestPayload } from '../../pages/login/dto/login-request.payload';
import { LoginResponse } from '../../pages/login/dto/login-response.payload';
import { LoginDataResponse, UserMessageDTO } from '../../pages/login/dto/loginData-response';
import { map, tap } from 'rxjs/operators';
import { Router } from '@angular/router';
import { environment } from '../../../environments/environment';
import { jwtDecode } from 'jwt-decode';

@Injectable({
  providedIn: 'root',
})
export class AuthService {

  @Output() loggedIn: EventEmitter<boolean> = new EventEmitter();
  @Output() username: EventEmitter<string> = new EventEmitter();

  refreshTokenPayload = {
    refreshToken: this.getRefreshToken(),
    username: this.getUserName()
  }
  private tokenRefreshTimeout: any;

  constructor(private httpClient: HttpClient,
    private router: Router) {
  }


  login(loginRequestPayload: LoginRequestPayload): Observable<boolean> {
    return this.httpClient.post<LoginDataResponse>(`${environment.apiUrl}/auth/login`,
      loginRequestPayload).pipe(map(data => {

        this.storeDataTokens(data);
        this.scheduleTokenRefresh();

        this.loggedIn.emit(true);
        this.username.emit(data.username);
        return true;
      }));
  }

  refreshToken() {
    return this.httpClient.post<LoginResponse>(`${environment.apiUrl}/auth/refresh/token`,
      this.refreshTokenPayload)
      .pipe(tap(response => {
        this.storeTokens(response);
        this.scheduleTokenRefresh();
      }));
  }

  scheduleTokenRefresh(): void {
    const expiresAt = this.getExpiresAt();
    if (!expiresAt) return;

    const expiresIn = new Date(expiresAt).getTime() - Date.now();

    // Refresh token 1 min prije isteka
    const refreshTime = expiresIn - 60 * 1000;

    if (refreshTime > 0) {
      this.tokenRefreshTimeout = setTimeout(() => {
        this.refreshToken().subscribe();
      }, refreshTime);
    }
  }

  private storeTokens(response: LoginResponse): void {
    sessionStorage.setItem('authenticationToken', response.authenticationToken);
    sessionStorage.setItem('username', response.username);
    sessionStorage.setItem('refreshToken', response.refreshToken);
    sessionStorage.setItem('expiresAt', response.expiresAt.toString());
  }

  private storeDataTokens(response: LoginDataResponse): void {

    sessionStorage.setItem('authenticationToken', response.authenticationToken);
    sessionStorage.setItem('refreshToken', response.refreshToken);
    sessionStorage.setItem('expiresAt', response.expiresAt.toString());
    sessionStorage.setItem('username', response.username);

    sessionStorage.setItem('companyId', response.companyId?.toString() ?? '');
    sessionStorage.setItem('companyName', response.companyName ?? '');
    sessionStorage.setItem('firstName', response.firstName ?? '');
    sessionStorage.setItem('lastName', response.lastName ?? '');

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
    sessionStorage.removeItem('refreshToken');
    sessionStorage.removeItem('expiresAt');
    sessionStorage.removeItem('authenticationToken');

    sessionStorage.removeItem('companyId');
    sessionStorage.removeItem('companyName');
    sessionStorage.removeItem('firstName');
    sessionStorage.removeItem('lastName');

    sessionStorage.removeItem('roles');
    sessionStorage.removeItem('userMessageList');
    this.clearTokenRefreshTimer();
    this.router.navigate(['/login']);
  }

  clearTokenRefreshTimer(): void {
    if (this.tokenRefreshTimeout) {
      clearTimeout(this.tokenRefreshTimeout);
    }
  }

  getJwtToken() {
    return sessionStorage.getItem('authenticationToken');
  }

  getUserName() {
    return sessionStorage.getItem('username');
  }
  getRefreshToken() {
    return sessionStorage.getItem('refreshToken');
  }

  isLoggedIn(): boolean {
    return this.getJwtToken() != null;
  }

  getExpiresAt(): string | null {
    return sessionStorage.getItem('expiresAt');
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

  getFirstName(): string {
    return sessionStorage.getItem('firstName') ?? '';
  }

  getLastName(): string {
    return sessionStorage.getItem('lastName') ?? '';
  }

  getRoles(): string[] {
    return JSON.parse(sessionStorage.getItem('roles') ?? '[]');
  }

  getUserMessages(): UserMessageDTO[] {
    return JSON.parse(sessionStorage.getItem('userMessageList') ?? '[]');
  }

}
