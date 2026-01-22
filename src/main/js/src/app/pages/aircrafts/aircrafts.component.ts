import { Component } from '@angular/core';
import { CrudTableComponent } from '../../components/tables/crud-table/crud-table.component';
import { CrudActionsConfig, CrudFieldConfig } from '../../components/tables/crud-table/crud-field-config';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../../environments/environment';
import { AuthService } from '../../auth/shared/auth.service';
import { forkJoin } from 'rxjs';

interface AircraftResponse {
  aircraftId: number;
  makeName: string;
  modelName: string;
  registration: string;
  serial: string;
  aircraftStatus?: string | null;
  ammReference?: string | null;
  manufactureDate?: string | null;
  mpdReference?: string | null;
  mtowKg?: number | null;
  totalCycles?: number | null;
  totalHours?: string | null;
  installDate?: string | null;
  installCycles?: number | null;
  installHours?: string | null;
  cautionCycles?: number | null;
  cautionHours?: string | null;
  cautionDate?: string | null;
  companyId?: number | null;
  active?: boolean | null;
  defaultAircraft?: boolean | null;
}

interface AircraftRequest {
  makeName: string;
  modelName: string;
  registration: string;
  serial: string;
  aircraftStatus: string | null;
  ammReference: string | null;
  manufactureDate: string | null;
  mpdReference: string | null;
  mtowKg: number | null;
  totalCycles: number | null;
  totalHours: string | null;
  installDate: string | null;
  installCycles: number | null;
  installHours: string | null;
  cautionCycles: number | null;
  cautionHours: string | null;
  cautionDate: string | null;
  companyId: number | null;
  active: boolean | null;
  defaultAircraft: boolean | null;
}

@Component({
  selector: 'app-aircrafts',
  standalone: true,
  imports: [
    CrudTableComponent
  ],
  templateUrl: './aircrafts.component.html',
  styleUrl: './aircrafts.component.scss',
})
export class AircraftsComponent {
  headers = [
    'makeName',
    'modelName',
    'registration',
    'serial',
    'aircraftStatus',
    'ammReference',
    'mpdReference',
    'mtowKg',
    'manufactureDate',
    'totalCycles',
    'totalHours',
    'installDate',
    'installCycles',
    'installHours',
    'cautionDate',
    'cautionCycles',
    'cautionHours',
    'active',
    'defaultAircraft'
  ];

  filter = [
    'makeName',
    'modelName',
    'registration',
    'serial',
    'aircraftStatus',
    'ammReference',
    'mpdReference',
    'mtowKg',
    'manufactureDate',
    'totalCycles',
    'totalHours',
    'installDate',
    'installCycles',
    'installHours',
    'cautionDate',
    'cautionCycles',
    'cautionHours',
    'active',
    'defaultAircraft'
  ];

  aircrafts: any[] = [];

  actions: CrudActionsConfig = {
    add: true,
    edit: true,
    delete: true,
    export: true
  };

  fields: CrudFieldConfig[] = [
    {
      key: 'makeName',
      label: 'Make Name',
      type: 'text',
      visible: true,
      required: true,
      readOnly: true,
      placeholder: 'Make',
      requiredMessage: 'Make name is required.'
    },
    {
      key: 'modelName',
      label: 'Model Name',
      type: 'text',
      visible: true,
      required: true,
      readOnly: true,
      placeholder: 'Model',
      requiredMessage: 'Model name is required.'
    },
    {
      key: 'registration',
      label: 'Registration',
      type: 'text',
      visible: true,
      required: true,
      placeholder: 'Registration',
      requiredMessage: 'Registration is required.'
    },
    {
      key: 'serial',
      label: 'Serial',
      readOnly: true,
      type: 'text',
      visible: true,
      required: true,
      placeholder: 'Serial',
      requiredMessage: 'Serial is required.'
    },
    {
      key: 'aircraftStatus',
      label: 'Aircraft Status',
      type: 'select',
      visible: true,
      options: [
        { label: 'FLY', value: 'FLY' },
        { label: 'SERVICE', value: 'SERVICE' },
        { label: 'GARAGE', value: 'GARAGE' }
      ],
      placeholder: 'Status'
    },
    {
      key: 'ammReference',
      label: 'AMM Reference',
      type: 'text',
      visible: true,
      placeholder: 'AMM reference'
    },
    {
      key: 'mpdReference',
      label: 'MPD Reference',
      type: 'text',
      visible: true,
      placeholder: 'MPD reference'
    },
    {
      key: 'mtowKg',
      label: 'MTOW (kg)',
      type: 'number',
      min: 0,
      visible: true,
      placeholder: 'MTOW in kg'
    },
    {
      key: 'manufactureDate',
      label: 'Manufacture Date',
      type: 'date',
      visible: true,
      placeholder: 'DD-MM-YYYY'
    },
    {
      key: 'totalCycles',
      label: 'Total Cycles',
      type: 'number',
      min: 0,
      visible: true,
      placeholder: 'Total cycles'
    },
    {
      key: 'totalHours',
      label: 'Total Hours',
      type: 'text',
      visible: true,
      placeholder: 'HH:MM format',
      defaultValue: '00:00',
      pattern: '^\\d{1,5}:[0-5]\\d$',
      patternMessage: 'Use HH:MM format (12345:59).',
      generalErrorMessage: 'Invalid hours value.'
    },
    {
      key: 'installDate',
      label: 'Install Date',
      type: 'date',
      visible: true,
      placeholder: 'DD-MM-YYYY'
    },
    {
      key: 'installCycles',
      label: 'Install Cycles',
      type: 'number',
      visible: true,
      min: 0,
      placeholder: 'Install cycles'
    },
    {
      key: 'installHours',
      label: 'Install Hours',
      type: 'text',
      visible: true,
      placeholder: 'HH:MM format',
      defaultValue: '00:00',
      pattern: '^\\d{1,5}:[0-5]\\d$',
      patternMessage: 'Use HH:MM format (12345:59).',
      generalErrorMessage: 'Invalid hours value.'

    },
    {
      key: 'cautionDate',
      label: 'Caution Date',
      type: 'date',
      visible: true,
      placeholder: 'DD-MM-YYYY'
    },
    {
      key: 'cautionCycles',
      label: 'Caution Cycles',
      type: 'number',
      min: 0,
      visible: true,
      placeholder: 'Caution cycles'
    },
    {
      key: 'cautionHours',
      label: 'Caution Hours',
      type: 'text',
      visible: true,
      placeholder: 'HH:MM format',
      defaultValue: '00:00',
      pattern: '^\\d{1,5}:[0-5]\\d$',
      patternMessage: 'Use HH:MM format (12345:59).',
      generalErrorMessage: 'Invalid hours value.'
    },
    {
      key: 'active',
      label: 'Active',
      type: 'boolean',
      visible: true,
      defaultValue: true
    },
    {
      key: 'defaultAircraft',
      label: 'Default',
      type: 'boolean',
      visible: true,
      defaultValue: false
    }
  ];

  constructor(private http: HttpClient, private authService: AuthService) { }

  ngOnInit() {
    this.loadAircrafts();
  }

  loadAircrafts() {
    const userId = this.authService.getUserId();
    if (!userId) {
      this.aircrafts = [];
      return;
    }
    this.http.get<AircraftResponse[]>(`${environment.apiUrl}/aircraft/user/${userId}`).subscribe(res => {
      this.aircrafts = res;
    });
  }

  onAdd(row: any) {
    const userId = this.authService.getUserId();
    if (!userId) {
      return;
    }
    const payload = this.toRequest(row);
    this.http.post<AircraftResponse>(`${environment.apiUrl}/aircraft/user/${userId}`, payload).subscribe({
      next: () => this.loadAircrafts()
    });
  }

  onEdit(row: any) {
    const userId = this.authService.getUserId();
    if (!userId || !row?.aircraftId) {
      return;
    }
    const payload = this.toRequest(row);
    this.http.put<AircraftResponse>(`${environment.apiUrl}/aircraft/user/${userId}/${row.aircraftId}`, payload).subscribe({
      next: () => this.loadAircrafts()
    });
  }

  onDelete(row: any) {
    const userId = this.authService.getUserId();
    if (!userId || !row?.aircraftId) {
      return;
    }
    this.http.delete(`${environment.apiUrl}/aircraft/user/${userId}/${row.aircraftId}`).subscribe({
      next: () => this.loadAircrafts()
    });
  }

  onDeleteMany(rows: any[]) {
    const userId = this.authService.getUserId();
    if (!userId || !rows || rows.length === 0) {
      return;
    }
    const deletions = rows
      .map(row => row?.aircraftId)
      .filter((aircraftId: number | undefined) => !!aircraftId)
      .map((aircraftId: number) =>
        this.http.delete(`${environment.apiUrl}/aircraft/user/${userId}/${aircraftId}`)
      );
    if (deletions.length === 0) {
      return;
    }
    forkJoin(deletions).subscribe({
      next: () => this.loadAircrafts()
    });
  }

  private toRequest(row: any): AircraftRequest {
    return {
      makeName: row.makeName,
      modelName: row.modelName,
      registration: row.registration,
      serial: row.serial,
      aircraftStatus: row.aircraftStatus || null,
      ammReference: row.ammReference || null,
      manufactureDate: row.manufactureDate || null,
      mpdReference: row.mpdReference || null,
      mtowKg: this.toNumberOrNull(row.mtowKg),
      totalCycles: this.toNumberOrNull(row.totalCycles),
      totalHours: row.totalHours || null,
      installDate: row.installDate || null,
      installCycles: this.toNumberOrNull(row.installCycles),
      installHours: row.installHours || null,
      cautionCycles: this.toNumberOrNull(row.cautionCycles),
      cautionHours: row.cautionHours || null,
      cautionDate: row.cautionDate || null,
      companyId: this.authService.getCompanyId(),
      active: row.active ?? true,
      defaultAircraft: row.defaultAircraft ?? false
    };
  }

  private toNumberOrNull(value: any): number | null {
    if (value === null || value === undefined || value === '') {
      return null;
    }
    const num = Number(value);
    return Number.isNaN(num) ? null : num;
  }
}
