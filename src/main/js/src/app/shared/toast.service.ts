import { Injectable } from '@angular/core';
import { HttpErrorResponse } from '@angular/common/http';
import { Subject } from 'rxjs';

export type ToastColor = 'primary' | 'secondary' | 'success' | 'info' | 'warning' | 'danger' | 'dark' | 'light';

export interface ToastMessage {
  id: number;
  title: string;
  message: string;
  color: ToastColor;
}

@Injectable({
  providedIn: 'root'
})
export class ToastService {
  private toastId = 0;
  private readonly toastSubject = new Subject<ToastMessage>();

  toast$ = this.toastSubject.asObservable();

  showError(message: string) {
    this.emitToast({
      title: 'Error',
      message,
      color: 'danger'
    });
  }

  showApiError(error: HttpErrorResponse) {
    const messages = this.resolveErrorMessages(error);
    messages.forEach(message => this.showError(message));
  }

  private emitToast(partial: Omit<ToastMessage, 'id'>) {
    this.toastSubject.next({
      id: ++this.toastId,
      ...partial
    });
  }

  private resolveErrorMessages(error: HttpErrorResponse): string[] {
    const fallback = error.message || 'Request failed.';
    const payload = error.error;

    if (!payload) {
      return [fallback];
    }

    if (typeof payload === 'string') {
      return [payload];
    }

    const response = payload.response;
    if (response) {
      const messages = Array.isArray(response.messages) ? response.messages.filter(Boolean) : [];
      if (messages.length > 0) {
        return messages;
      }
      if (response.exception) {
        return [response.exception];
      }
    }

    if (payload.message) {
      return [payload.message];
    }
    if (payload.error) {
      return [payload.error];
    }

    return [fallback];
  }
}
