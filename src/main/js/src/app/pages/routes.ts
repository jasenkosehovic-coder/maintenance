import { Routes } from '@angular/router';
import { AdminGuard } from '../auth/admin.guard';
import { AuthGuard } from '../auth/auth.guard';

export const routes: Routes = [
  {
    path: 'table',
    loadComponent: () => import('./test-crud-table/test-crud-table.component').then(m => m.TestCrudTableComponent),
    data: {
      title: 'Table'
    },
    
  },
    {
    path: 'test',
    loadComponent: () => import('./test-table/test.component').then(m => m.TestComponent),
    data: {
      title: 'Test'
    },
  },
  {
    path: 'atl',
    loadComponent: () => import('./atl/atl.component').then(m => m.AtlComponent),
    data: {
      title: 'ATL'
    },
  },
  {
    path: 'add-atl',
    loadComponent: () => import('./add-atl/add-atl.component').then(m => m.AddAtlComponent),
    data: {
      title: 'Add ATL'
    },
  },
  {
    path: 'users',
    loadComponent: () => import('./users/users.component').then(m => m.UsersComponent),
    data: {
      title: 'Users'
    },
  },
  {
    path: 'aircrafts',
    loadComponent: () => import('./aircrafts/aircrafts.component').then(m => m.AircraftsComponent),
    data: {
      title: 'Aircrafts'
    },
  },
  {
    path: 'components',
    loadComponent: () => import('./components/components.component').then(m => m.ComponentsComponent),
    data: {
      title: 'Components'
    },
  },
  {
    path: 'positions',
    loadComponent: () => import('./positions/positions.component').then(m => m.PositionsComponent),
    data: {
      title: 'Position'
    },
  },
  {
    path: 'ulazne-fakture',
    loadComponent: () => import('./ulazne-fakture/ulazne-fakture.component').then(m => m.UlazneFaktureComponent),
    data: {
      title: 'Ulazne Fakture'
    },
  },
  {
    path: 'ulazne-fakture/:invoiceHeaderId/stavke',
    loadComponent: () => import('./invoice-stavke/invoice-stavke.component').then(m => m.InvoiceStavkeComponent),
    data: {
      title: 'Stavke Fakture'
    },
  },
  {
    path: '404',
    loadComponent: () => import('./page404/page404.component').then(m => m.Page404Component),
    data: {
      title: 'Page 404'
    }
  },
    {
    path: '403',
    loadComponent: () => import('./page403/page403.component').then(m => m.Page403Component),
    data: {
      title: 'Page 403'
    }
  },
  {
    path: '500',
    loadComponent: () => import('./page500/page500.component').then(m => m.Page500Component),
    data: {
      title: 'Page 500'
    }
  },
  {
    path: 'login',
    loadComponent: () => import('./login/login.component').then(m => m.LoginComponent),
    data: {
      title: 'Login Page'
    }
  },
  {
    path: 'register',
    loadComponent: () => import('./register/register.component').then(m => m.RegisterComponent),
    data: {
      title: 'Register Page'
    }
  }
];
