import { Injectable } from '@angular/core';

export interface AtlPrefillData {
  atlNumber?: string;
  flightDate?: string;
  note?: string;
  maintenanceEntry?: boolean;
  payload?: Record<string, any>;
  lockFields?: boolean;
}

@Injectable({
  providedIn: 'root'
})
export class AtlPrefillService {
  private prefill: AtlPrefillData | null = null;

  setPrefill(data: AtlPrefillData): void {
    this.prefill = data;
  }

  consumePrefill(): AtlPrefillData | null {
    const data = this.prefill;
    this.prefill = null;
    return data;
  }
}
