import { Component } from '@angular/core';
import { CrudTableComponent } from '../../components/tables/crud-table/crud-table.component';
import { CrudActionsConfig, CrudFieldConfig } from '../../components/tables/crud-table/crud-field-config';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../../environments/environment';
import { AuthService } from '../../auth/shared/auth.service';
import { forkJoin } from 'rxjs';

interface PositionOptionResponse {
  id: number;
  name: string | null;
  aircraftId: number | null;
}

interface ComponentResponse {
  componentId: number;
  positionId: number | null;
  partNumber: string | null;
  serialNumber: string;
  makeName?: string | null;
  modelName?: string | null;
  parentPartNumber?: string | null;
  parentSerialNumber?: string | null;
  manufacturingDate?: string | null;
  name?: string | null;
  csn?: number | null;
  tsn?: string | null;
  csi?: number | null;
  tsi?: string | null;
  cso?: number | null;
  tso?: string | null;
  installCycles?: number | null;
  installDate?: string | null;
  installHours?: string | null;
  active?: boolean | null;
  status?: string | null;
  limitCycles?: number | null;
  limitDate?: string | null;
  limitHours?: string | null;
  ata?: string | null;
  replaceComponentSerial?: string | null;
}

interface ComponentRequest {
  positionId: number | null;
  aircraftId: number | null;
  partNumber: string | null;
  serialNumber: string;
  makeName: string | null;
  modelName: string | null;
  parentPartNumber: string | null;
  parentSerialNumber: string | null;
  manufacturingDate: string | null;
  name: string | null;
  csn: number | null;
  tsn: string | null;
  csi: number | null;
  tsi: string | null;
  cso: number | null;
  tso: string | null;
  installCycles: number | null;
  installDate: string | null;
  installHours: string | null;
  active: boolean | null;
  status: string | null;
  limitCycles: number | null;
  limitDate: string | null;
  limitHours: string | null;
  ata: string | null;
  replaceComponentSerial: string | null;
}

@Component({
  selector: 'app-components',
  standalone: true,
  imports: [
    CrudTableComponent
  ],
  templateUrl: './components.component.html',
  styleUrl: './components.component.scss',
})
export class ComponentsComponent {
  headers = [
    'partNumber',
    'serialNumber',
    'positionId',
    'name',
    'makeName',
    'modelName',
    'status',
    'parentPartNumber',
    'parentSerialNumber',
    'manufacturingDate',
    'installDate',
    'installCycles',
    'installHours',
    'csn',
    'tsn',
    'csi',
    'tsi',
    'cso',
    'tso',
    'dueDate',
    'limitCycles',
    'limitHours',
    'ata',
    'replaceComponentSerial',
    'active'
  ];

  filter = [
    'partNumber',
    'serialNumber',
    'positionId',
    'name',
    'makeName',
    'modelName',
    'status',
    'parentPartNumber',
    'parentSerialNumber',
    'manufacturingDate',
    'installDate',
    'installCycles',
    'installHours',
    'csn',
    'tsn',
    'csi',
    'tsi',
    'cso',
    'tso',
    'dueDate',
    'limitCycles',
    'limitHours',
    'ata',
    'replaceComponentSerial',
    'active'
  ];

  components: any[] = [];

  actions: CrudActionsConfig = {
    add: true,
    edit: true,
    delete: true,
    export: true
  };

  fields: CrudFieldConfig[] = [
    {
      key: 'positionId',
      label: 'Position',
      type: 'select',
      visible: true,
      options: [],
      placeholder: 'Select position'
    },
    {
      key: 'partNumber',
      label: 'Part Number',
      type: 'text',
      visible: true,
      placeholder: 'Part number'
    },
    {
      key: 'serialNumber',
      label: 'Serial Number',
      type: 'text',
      visible: true,
      required: true,
      placeholder: 'Serial number',
      requiredMessage: 'Serial number is required.'
    },
    {
      key: 'name',
      label: 'Name',
      type: 'text',
      visible: true,
      placeholder: 'Component name'
    },
    {
      key: 'makeName',
      label: 'Make Name',
      type: 'text',
      visible: true,
      placeholder: 'Make name'
    },
    {
      key: 'modelName',
      label: 'Model Name',
      type: 'text',
      visible: true,
      placeholder: 'Model name'
    },
    {
      key: 'parentPartNumber',
      label: 'Parent Part Number',
      type: 'text',
      visible: true,
      placeholder: 'Parent part number'
    },
    {
      key: 'parentSerialNumber',
      label: 'Parent Serial Number',
      type: 'text',
      visible: true,
      placeholder: 'Parent serial number'
    },
    {
      key: 'manufacturingDate',
      label: 'Manufacturing Date',
      type: 'date',
      visible: true,
      placeholder: 'DD-MM-YYYY'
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
      pattern: '^\\d{1,6}:[0-6]\\d$',
      patternMessage: 'Use HH:MM format (12345:59).',
      generalErrorMessage: 'Invalid hours value.'
    },
    {
      key: 'csn',
      label: 'CSN',
      type: 'number',
      visible: true,
      min: 0,
      placeholder: 'CSN'
    },
    {
      key: 'tsn',
      label: 'TSN',
      type: 'text',
      visible: true,
      placeholder: 'HH:MM format',
      defaultValue: '00:00',
      pattern: '^\\d{1,6}:[0-6]\\d$',
      patternMessage: 'Use HH:MM format (12345:59).',
      generalErrorMessage: 'Invalid hours value.'
    },
    {
      key: 'csi',
      label: 'CSI',
      type: 'number',
      visible: true,
      min: 0,
      placeholder: 'CSI'
    },
    {
      key: 'tsi',
      label: 'TSI',
      type: 'text',
      visible: true,
      placeholder: 'HH:MM format',
      defaultValue: '00:00',
      pattern: '^\\d{1,6}:[0-6]\\d$',
      patternMessage: 'Use HH:MM format (12345:59).',
      generalErrorMessage: 'Invalid hours value.'
    },
    {
      key: 'cso',
      label: 'CSO',
      type: 'number',
      visible: true,
      min: 0,
      placeholder: 'CSO'
    },
    {
      key: 'tso',
      label: 'TSO',
      type: 'text',
      visible: true,
      placeholder: 'HH:MM format',
      defaultValue: '00:00',
      pattern: '^\\d{1,6}:[0-6]\\d$',
      patternMessage: 'Use HH:MM format (12345:59).',
      generalErrorMessage: 'Invalid hours value.'
    },
    {
      key: 'limitCycles',
      label: 'Limit Cycles',
      type: 'number',
      visible: true,
      min: 0,
      placeholder: 'Limit cycles'
    },
    {
      key: 'limitHours',
      label: 'Limit Hours',
      type: 'text',
      visible: true,
      placeholder: 'HH:MM format',
      defaultValue: '00:00',
      pattern: '^\\d{1,6}:[0-6]\\d$',
      patternMessage: 'Use HH:MM format (12345:59).',
      generalErrorMessage: 'Invalid hours value.'
    },
    {
      key: 'limitDate',
      label: 'Limit Date',
      type: 'date',
      visible: true,
      placeholder: 'DD-MM-YYYY'
    },
    {
      key: 'status',
      label: 'Status',
      type: 'select',
      visible: true,
      required: true,
      options: [
        { label: 'Overhauled', value: 'OVERH' },
        { label: 'Repaired', value: 'REPA' },
        { label: 'Tested', value: 'TEST' },
        { label: 'New', value: 'NEW' }
      ],
      placeholder: 'Select status',
      requiredMessage: 'Status is required.'
    },
    {
      key: 'ata',
      label: 'ATA',
      type: 'text',
      visible: true,
      placeholder: 'ATA'
    },
    {
      key: 'replaceComponentSerial',
      label: 'Replace Serial',
      type: 'text',
      visible: true,
      readOnly: true,
      placeholder: 'Replace component serial'
    },
    {
      key: 'active',
      label: 'Active',
      type: 'boolean',
      visible: true,
      defaultValue: true
    }
  ];

  constructor(private http: HttpClient, private authService: AuthService) { }

  ngOnInit() {
    this.loadOptions();
    this.loadComponents();
  }

  loadComponents() {
    const userId = this.authService.getUserId();
    if (!userId) {
      this.components = [];
      return;
    }
    this.http.get<ComponentResponse[]>(`${environment.apiUrl}/components/user/${userId}`).subscribe(res => {
      this.components = res;
    });
  }

  onAdd(row: any) {
    const userId = this.authService.getUserId();
    if (!userId) {
      return;
    }
    const payload = this.toRequest(row);
    this.http.post<ComponentResponse>(`${environment.apiUrl}/components/user/${userId}`, payload).subscribe({
      next: () => this.loadComponents()
    });
  }

  onEdit(row: any) {
    const userId = this.authService.getUserId();
    if (!userId || !row?.componentId) {
      return;
    }
    const payload = this.toRequest(row);
    this.http.put<ComponentResponse>(`${environment.apiUrl}/components/user/${userId}/${row.componentId}`, payload).subscribe({
      next: () => this.loadComponents()
    });
  }

  onDelete(row: any) {
    const userId = this.authService.getUserId();
    if (!userId || !row?.componentId) {
      return;
    }
    this.http.delete(`${environment.apiUrl}/components/user/${userId}/${row.componentId}`).subscribe({
      next: () => this.loadComponents()
    });
  }

  onDeleteMany(rows: any[]) {
    const userId = this.authService.getUserId();
    if (!userId || !rows || rows.length === 0) {
      return;
    }
    const deletions = rows
      .map(row => row?.componentId)
      .filter((componentId: number | undefined) => !!componentId)
      .map((componentId: number) =>
        this.http.delete(`${environment.apiUrl}/components/user/${userId}/${componentId}`)
      );
    if (deletions.length === 0) {
      return;
    }
    forkJoin(deletions).subscribe({
      next: () => this.loadComponents()
    });
  }

  private loadOptions() {
    const selectedAircraftId = this.authService.getSelectedAircraftId();
    const query = selectedAircraftId ? `?aircraftId=${selectedAircraftId}` : '';
    const positionRequest = this.http.get<PositionOptionResponse[]>(`${environment.apiUrl}/positions/options${query}`);
    positionRequest.subscribe((positions) => {
      const positionOptions = positions.map(position => ({
        label: position.name || String(position.id),
        value: position.id
      }));
      const positionField = this.fields.find(field => field.key === 'positionId');
      if (positionField) {
        positionField.options = positionOptions;
      }
    });
  }

  private toRequest(row: any): ComponentRequest {
    return {
      positionId: row.positionId ?? null,
      aircraftId: this.authService.getSelectedAircraftId(),
      partNumber: row.partNumber || null,
      serialNumber: row.serialNumber,
      makeName: row.makeName || null,
      modelName: row.modelName || null,
      parentPartNumber: row.parentPartNumber || null,
      parentSerialNumber: row.parentSerialNumber || null,
      manufacturingDate: row.manufacturingDate || null,
      name: row.name || null,
      csn: this.toNumberOrNull(row.csn),
      tsn: row.tsn || null,
      csi: this.toNumberOrNull(row.csi),
      tsi: row.tsi || null,
      cso: this.toNumberOrNull(row.cso),
      tso: row.tso || null,
      installCycles: this.toNumberOrNull(row.installCycles),
      installDate: row.installDate || null,
      installHours: row.installHours || null,
      active: row.active ?? true,
      status: row.status || null,
      limitCycles: this.toNumberOrNull(row.limitCycles),
      limitDate: row.limitDate || null,
      limitHours: row.limitHours || null,
      ata: row.ata || null,
      replaceComponentSerial: row.replaceComponentSerial || null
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
