import { Injectable } from '@angular/core';
import {
  HttpInterceptor,
  HttpRequest,
  HttpHandler,
  HttpEvent,
  HttpErrorResponse
} from '@angular/common/http';
import { Observable, BehaviorSubject, throwError } from 'rxjs';
import {
  catchError,
  switchMap,
  filter,
  take,
  finalize
} from 'rxjs/operators';
import { AuthService } from './auth/shared/auth.service';
import { ToastService } from './shared/toast.service';

@Injectable({
  providedIn: 'root'
})
export class TokenInterceptor implements HttpInterceptor {

  private isRefreshing = false;
  private refreshTokenSubject = new BehaviorSubject<string | null>(null);

  constructor(
    private authService: AuthService,
    private toastService: ToastService
  ) { }

  intercept(req: HttpRequest<any>, next: HttpHandler): Observable<HttpEvent<any>> {
    const excludedEndpoints = ['/login', '/refresh'];

    if (excludedEndpoints.some(url => req.url.includes(url))) {
      return next.handle(req);
    }

    const jwtToken = this.authService.getJwtToken();

    if (jwtToken) {
      req = this.addToken(req, jwtToken);
    }

    return next.handle(req).pipe(
      catchError(err => {
        if (err instanceof HttpErrorResponse && err.status === 401) {
          this.authService.logout();
          this.toastService.showApiError(err);
          return throwError(() => err);
        }

        if (err instanceof HttpErrorResponse && err.status === 403) {
          return this.handle403Error(req, next);
        }

        if (err instanceof HttpErrorResponse) {
          this.toastService.showApiError(err);
        }

        return throwError(() => err);
      })
    );
  }

  private handle403Error(req: HttpRequest<any>, next: HttpHandler): Observable<any> {
    if (!this.isRefreshing) {

      this.isRefreshing = true;
      this.refreshTokenSubject.next(null);

      return this.authService.refreshToken().pipe(
        switchMap(tokenResponse => {
          const newToken = tokenResponse.authenticationToken;

          this.refreshTokenSubject.next(newToken);

          return next.handle(this.addToken(req, newToken));
        }),
        catchError(error => {
          this.authService.logout();
          if (error instanceof HttpErrorResponse) {
            this.toastService.showApiError(error);
          }
          return throwError(() => error);
        }),
        finalize(() => this.isRefreshing = false)
      );

    } else {
      return this.refreshTokenSubject.pipe(
        filter(token => token !== null),
        take(1),
        switchMap(token => next.handle(this.addToken(req, token!)))
      );
    }
  }

  private addToken(req: HttpRequest<any>, token: string) {
    return req.clone({
      setHeaders: {
        Authorization: `Bearer ${token}`
      }
    });
  }
}
