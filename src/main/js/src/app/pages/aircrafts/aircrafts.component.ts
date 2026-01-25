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
  ampReference?: string | null;
  manufactureDate?: string | null;
  mtowKg?: number | null;
  csn?: number | null;
  tsn?: string | null;
  phaseInDate?: string | null;
  phaseInCycles?: number | null;
  phaseInHours?: string | null;
  dsgCycles?: number | null;
  dsgHours?: string | null;
  cautionCycles?: number | null;
  cautionHours?: string | null;
  cautionDays?: number | null;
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
  ampReference: string | null;
  manufactureDate: string | null;
  mtowKg: number | null;
  csn: number | null;
  tsn: string | null;
  phaseInDate: string | null;
  phaseInCycles: number | null;
  phaseInHours: string | null;
  dsgCycles: number | null;
  dsgHours: string | null;
  cautionCycles: number | null;
  cautionHours: string | null;
  cautionDays: number | null;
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
    'ampReference',
    'mtowKg',
    'manufactureDate',
    'phaseInDate',
    'phaseInCycles',
    'phaseInHours',
    'csn',
    'tsn',
    'dsgCycles',
    'dsgHours',
    'cautionDays',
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
    'ampReference',
    'mtowKg',
    'manufactureDate',
    'phaseInDate',
    'phaseInCycles',
    'phaseInHours',
    'csn',
    'tsn',
    'dsgCycles',
    'dsgHours',
    'cautionDays',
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
        { label: 'Airworthy', value: 'AIR' },
        { label: 'Non airworthy', value: 'NONAIR' },
        { label: 'In maintenance', value: 'MNT' },
        { label: 'Parked', value: 'PARK' },
        { label: 'Stored', value: 'STOR' },
        { label: 'Sancioned', value: 'SANC' },
        { label: 'AOG', value: 'AOG' }
      ],
      placeholder: 'Status'
    },
    {
      key: 'ampReference',
      label: 'AMP Reference',
      type: 'text',
      visible: true,
      placeholder: 'AMP reference'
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
      key: 'csn',
      label: 'CSN',
      type: 'number',
      readOnly: true,
      min: 0,
      visible: true,
      placeholder: 'CSN'
    },
    {
      key: 'tsn',
      label: 'TSN',
      type: 'text',
      visible: true,
      readOnly: true,
      placeholder: 'HH:MM format',
      defaultValue: '00:00',
      pattern: '^\\d{1,6}:[0-6]\\d$',
      patternMessage: 'Use HH:MM format (123456:59).',
      generalErrorMessage: 'Invalid hours value.'
    },
    {
      key: 'phaseInDate',
      label: 'PhaseIn Date',
      type: 'date',
      readOnly: true,
      visible: true,
      placeholder: 'DD-MM-YYYY'
    },
    {
      key: 'phaseInCycles',
      label: 'PhaseIn Cycles',
      type: 'number',
      visible: true,
      readOnly: true,
      min: 0,
      placeholder: 'PhaseIn cycles'
    },
    {
      key: 'phaseInHours',
      label: 'PhaseIn Hours',
      type: 'text',
      visible: true,
      readOnly: true,
      placeholder: 'HH:MM format',
      defaultValue: '00:00',
      pattern: '^\\d{1,6}:[0-6]\\d$',
      patternMessage: 'Use HH:MM format (12345:59).',
      generalErrorMessage: 'Invalid hours value.'
    },
    {
      key: 'dsgCycles',
      label: 'DSG Cycles',
      type: 'number',
      min: 0,
      visible: true,
      readOnly: true,
      placeholder: 'DSG cycles'
    },
    {
      key: 'dsgHours',
      label: 'DSG Hours',
      type: 'text',
      visible: true,
      readOnly: true,
      placeholder: 'HH:MM format',
      defaultValue: '00:00',
      pattern: '^\\d{1,6}:[0-6]\\d$',
      patternMessage: 'Use HH:MM format (12345:59).',
      generalErrorMessage: 'Invalid hours value.'
    },
    {
      key: 'cautionDays',
      label: 'Caution Days',
      type: 'number',
      min: 0,
      visible: true,
      placeholder: 'Caution days'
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
      pattern: '^\\d{1,6}:[0-6]\\d$',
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
      ampReference: row.ampReference || null,
      manufactureDate: row.manufactureDate || null,
      mtowKg: this.toNumberOrNull(row.mtowKg),
      csn: this.toNumberOrNull(row.csn),
      tsn: row.tsn || null,
      phaseInDate: row.phaseInDate || null,
      phaseInCycles: this.toNumberOrNull(row.phaseInCycles),
      phaseInHours: row.phaseInHours || null,
      dsgCycles: this.toNumberOrNull(row.dsgCycles),
      dsgHours: row.dsgHours || null,
      cautionCycles: this.toNumberOrNull(row.cautionCycles),
      cautionHours: row.cautionHours || null,
      cautionDays: this.toNumberOrNull(row.cautionDays),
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

  isRowHighlighted(row: any): boolean {
    if (!row) return false;
    const dsgCycles = this.toNumberOrNull(row.dsgCycles) || 0;
    const csn = this.toNumberOrNull(row.csn) || 0;
    const dsgHours = row.dsgHours || '00:00';
    const tsn = row.tsn || '00:00';
    const dsgHH = this.extractHours(dsgHours);
    const tsnHH = this.extractHours(tsn);
    return csn >= dsgCycles || tsnHH >= dsgHH;
  }

  getRowClasses(row: any): any {
    return {
      'row-highlighted': this.isRowHighlighted(row)
    };
  }

  private extractHours(timeString: string): number {
    if (!timeString || typeof timeString !== 'string') return 0;
    const parts = timeString.split(':');
    return parseInt(parts[0], 10) || 0;
  }
}
