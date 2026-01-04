import { Component, OnDestroy, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Subscription } from 'rxjs';
import { ToastBodyComponent, ToastComponent, ToastHeaderComponent, ToasterComponent } from '@coreui/angular';
import { ToastMessage, ToastService } from './toast.service';

@Component({
  selector: 'app-toast-host',
  standalone: true,
  imports: [
    CommonModule,
    ToasterComponent,
    ToastComponent,
    ToastHeaderComponent,
    ToastBodyComponent
  ],
  templateUrl: './toast-host.component.html'
})
export class ToastHostComponent implements OnInit, OnDestroy {
  toasts: ToastMessage[] = [];
  private subscription?: Subscription;

  constructor(private toastService: ToastService) {}

  ngOnInit() {
    this.subscription = this.toastService.toast$.subscribe(toast => {
      this.toasts = [...this.toasts, toast];
    });
  }

  ngOnDestroy() {
    this.subscription?.unsubscribe();
  }

  onToastVisibleChange(visible: boolean, id: number) {
    if (!visible) {
      this.toasts = this.toasts.filter(toast => toast.id !== id);
    }
  }
}
