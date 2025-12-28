import { Injectable } from '@angular/core';
import { CanActivate, Router, UrlTree } from '@angular/router';
import { Observable } from 'rxjs';
import { map } from 'rxjs/operators';
import { AuthService } from './shared/auth.service';

@Injectable({
  providedIn: 'root'
})
export class AdminGuard implements CanActivate {

  constructor(private authService: AuthService, private router: Router) {}

  canActivate(): Observable<boolean | UrlTree> {
    return this.authService.ensureValidToken().pipe(
      map(isValid => {
        if (!isValid) {
          return this.router.createUrlTree(['/login']);
        }

        if (this.authService.hasRole('admin')) {
          return true;
        }

        return this.router.createUrlTree(['/403']);
      })
    );
  }
}
