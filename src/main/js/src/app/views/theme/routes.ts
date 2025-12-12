import { Routes } from '@angular/router';
import { AdminGuard } from 'src/app/auth/admin.guard';
import { AuthGuard } from 'src/app/auth/auth.guard';

export const routes: Routes = [
  {
    path: '',
    data: {
      title: 'Theme'
    },
    children: [
      {
        path: '',
        redirectTo: 'colors',
        pathMatch: 'full'
      },
      {
        path: 'colors',
        loadComponent: () => import('./colors.component').then(m => m.ColorsComponent),
        data: {
          title: 'Colors'
        },
        canActivate: [AdminGuard]
      },
      {
        path: 'typography',
        loadComponent: () => import('./typography.component').then(m => m.TypographyComponent),
        data: {
          title: 'Typography'
        },
        canActivate: [AuthGuard]
      }
    ]
  }
];