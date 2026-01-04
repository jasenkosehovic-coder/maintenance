import { Component } from '@angular/core';
import { RouterLink, RouterOutlet } from '@angular/router';
import { NgScrollbar } from 'ngx-scrollbar';
import { IconDirective } from '@coreui/icons-angular';
import {
  ContainerComponent,
  ShadowOnScrollDirective,
  SidebarBrandComponent,
  SidebarComponent,
  SidebarFooterComponent,
  SidebarHeaderComponent,
  SidebarNavComponent,
  SidebarToggleDirective,
  SidebarTogglerDirective
} from '@coreui/angular';
import { DefaultFooterComponent, DefaultHeaderComponent } from './';
import { navItems } from './_nav';
import { AuthService } from '../../auth/shared/auth.service';
import { INavDataWithRoles } from './nav-data-roles';
import { ToastHostComponent } from '../../shared/toast-host.component';

function isOverflown(element: HTMLElement) {
  return (
    element.scrollHeight > element.clientHeight ||
    element.scrollWidth > element.clientWidth
  );
}

@Component({
  selector: 'app-dashboard',
  templateUrl: './default-layout.component.html',
  styleUrls: ['./default-layout.component.scss'],
  imports: [
    SidebarComponent,
    SidebarHeaderComponent,
    SidebarBrandComponent,
    SidebarNavComponent,
    SidebarFooterComponent,
    SidebarToggleDirective,
    SidebarTogglerDirective,
    ContainerComponent,
    DefaultFooterComponent,
    DefaultHeaderComponent,
    IconDirective,
    NgScrollbar,
    RouterOutlet,
    RouterLink,
    ShadowOnScrollDirective,
    ToastHostComponent,

  ]
})
export class DefaultLayoutComponent {
    public filteredNavItems: INavDataWithRoles[] = [];

  constructor(private authService: AuthService) {

    const userRoles = this.authService.getRoles();

    this.filteredNavItems = navItems.map(item => ({
      ...item,
      children: item.children?.filter(child =>
        !child.roles || child.roles.some(r => userRoles.includes(r))
      )
    })).filter(item =>
      (!item.roles || item.roles.some(r => userRoles.includes(r))) &&
      (!item.children || item.children.length > 0)
    );
  }
}
