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
    localStorage.setItem('authenticationToken', response.authenticationToken);
    localStorage.setItem('username', response.username);
    localStorage.setItem('refreshToken', response.refreshToken);
    localStorage.setItem('expiresAt', response.expiresAt.toString());
  }

  private storeDataTokens(response: LoginDataResponse): void {

    localStorage.setItem('authenticationToken', response.authenticationToken);
    localStorage.setItem('refreshToken', response.refreshToken);
    localStorage.setItem('expiresAt', response.expiresAt.toString());
    localStorage.setItem('username', response.username);

    localStorage.setItem('companyId', response.companyId?.toString() ?? '');
    localStorage.setItem('companyName', response.companyName ?? '');
    localStorage.setItem('firstName', response.firstName ?? '');
    localStorage.setItem('lastName', response.lastName ?? '');

    // Roles kao JSON array
    if (response.roles) {
      localStorage.setItem('roles', JSON.stringify(response.roles));
    }
    if (response.userMessageList) {
      localStorage.setItem('userMessageList', JSON.stringify(response.userMessageList));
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

    localStorage.removeItem('username');
    localStorage.removeItem('refreshToken');
    localStorage.removeItem('expiresAt');
    localStorage.removeItem('authenticationToken');

    localStorage.removeItem('companyId');
    localStorage.removeItem('companyName');
    localStorage.removeItem('firstName');
    localStorage.removeItem('lastName');

    localStorage.removeItem('roles');
    localStorage.removeItem('userMessageList');
    this.clearTokenRefreshTimer();
    this.router.navigate(['/login']);
  }

  clearTokenRefreshTimer(): void {
    if (this.tokenRefreshTimeout) {
      clearTimeout(this.tokenRefreshTimeout);
    }
  }

  getJwtToken() {
    return localStorage.getItem('authenticationToken');
  }

  getUserName() {
    return localStorage.getItem('username');
  }
  getRefreshToken() {
    return localStorage.getItem('refreshToken');
  }

  isLoggedIn(): boolean {
    return this.getJwtToken() != null;
  }

  getExpiresAt(): string | null {
    return localStorage.getItem('expiresAt');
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
    const value = localStorage.getItem('companyId');
    return value ? Number(value) : null;
  }

  getCompanyName(): string {
    return localStorage.getItem('companyName') ?? '';
  }

  getFirstName(): string {
    return localStorage.getItem('firstName') ?? '';
  }

  getLastName(): string {
    return localStorage.getItem('lastName') ?? '';
  }

  getRoles(): string[] {
    return JSON.parse(localStorage.getItem('roles') ?? '[]');
  }

  getUserMessages(): UserMessageDTO[] {
    return JSON.parse(localStorage.getItem('userMessageList') ?? '[]');
  }

}