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
  group?: string | null;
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
  group: string | null;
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
    'group',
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
    'limitDate',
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
    'group',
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
    'limitDate',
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
      key: 'partNumber',
      label: 'Part Number',
      type: 'text',
      visible: true,
      readOnly: true,
      required: true,
      placeholder: 'Part number'
    },
    {
      key: 'serialNumber',
      label: 'Serial Number',
      type: 'text',
      visible: true,
      readOnly: true,
      required: true,
      placeholder: 'Serial number',
      requiredMessage: 'Serial number is required.'
    },
    {
      key: 'positionId',
      label: 'Position',
      type: 'select',
      visible: true,
      readOnly: true,
      options: [],
      placeholder: 'Select position'
    },
    {
      key: 'name',
      label: 'Name',
      type: 'text',
      visible: true,
      readOnly: true,
      required: true,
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
      key: 'status',
      label: 'Status',
      type: 'select',
      visible: true,
      required: true,
      readOnly: false,
      options: [
        { label: 'Overhauled', value: 'OVERH' },
        { label: 'Repaired', value: 'REPA' },
        { label: 'Tested', value: 'TEST' },
        { label: 'Inspected', value: 'INSP' },
        { label: 'New', value: 'NEW' }
      ],
      placeholder: 'Select status',
      requiredMessage: 'Status is required.'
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
      key: 'group',
      label: 'Group',
      type: 'text',
      visible: true,
      placeholder: 'Group'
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
      visible: false,
      placeholder: 'DD-MM-YYYY'
    },
    {
      key: 'installCycles',
      label: 'Install Cycles',
      type: 'number',
      visible: false,
      min: 0,
      placeholder: 'Install cycles'
    },
    {
      key: 'installHours',
      label: 'Install Hours',
      type: 'text',
      visible: false,
      placeholder: 'HH:MM format',
      pattern: '^\\d{1,6}:[0-6]\\d$',
      patternMessage: 'Use HH:MM format (12345:59).',
      generalErrorMessage: 'Invalid hours value.'
    },
    {
      key: 'csn',
      label: 'CSN',
      type: 'number',
      defaultValue: 0,
      visible: true,
      readOnly: true,
      required: true,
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
      readOnly: true,
      required: true,
      pattern: '^\\d{1,6}:[0-6]\\d$',
      patternMessage: 'Use HH:MM format (12345:59).',
      generalErrorMessage: 'Invalid hours value.'
    },
    {
      key: 'csi',
      label: 'CSI',
      type: 'number',
      visible: false,
      min: 0,
      placeholder: 'CSI'
    },
    {
      key: 'tsi',
      label: 'TSI',
      type: 'text',
      visible: false,
      placeholder: 'HH:MM format',
      pattern: '^\\d{1,6}:[0-6]\\d$',
      patternMessage: 'Use HH:MM format (12345:59).',
      generalErrorMessage: 'Invalid hours value.'
    },
    {
      key: 'cso',
      label: 'CSO',
      type: 'number',
      visible: true,
      readOnly: true,
      min: 0,
      placeholder: 'CSO'
    },
    {
      key: 'tso',
      label: 'TSO',
      type: 'text',
      visible: true,
      readOnly: true,
      placeholder: 'HH:MM format',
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
      pattern: '^\\d{1,6}:[0-6]\\d$',
      patternMessage: 'Use HH:MM format (12345:59).',
      generalErrorMessage: 'Invalid hours value.'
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
      visible: false,
      readOnly: true,
      placeholder: 'Replace component serial'
    },
    {
      key: 'active',
      label: 'Active',
      type: 'boolean',
      visible: false,
      defaultValue: false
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
      group: row.group || null,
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

  isRowHighlighted(row: any): boolean {
    if (!row) return false;
    
    // Check if limit date has passed
    if (row.limitDate) {
      try {
        const limitDate = this.parseDate(row.limitDate);
        const today = new Date();
        today.setHours(0, 0, 0, 0);
        if (today >= limitDate) {
          return true;
        }
      } catch (e) {
        console.error('Error parsing limit date:', e);
      }
    }
    
    // Check if CSN >= limit cycles
    const csn = this.toNumberOrNull(row.csn);
    const limitCycles = this.toNumberOrNull(row.limitCycles);
    if (limitCycles !== null && limitCycles > 0 && csn !== null && csn >= limitCycles) {
      return true;
    }
    
    // Check if TSN >= limit hours
    if (row.tsn && row.limitHours) {
      const tsn = String(row.tsn) || '00:00';
      const limitHours = String(row.limitHours) || '00:00';
      const tsnHH = this.extractHours(tsn);
      const limitHH = this.extractHours(limitHours);
      if (limitHH > 0 && tsnHH >= limitHH) {
        return true;
      }
    }
    
    return false;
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

  private parseDate(dateString: string | Date | any): Date {
    if (!dateString) return new Date();
    
    // If it's already a Date object, return it
    if (dateString instanceof Date) {
      const date = new Date(dateString);
      date.setHours(0, 0, 0, 0);
      return date;
    }
    
    // Convert to string
    const dateStr = String(dateString);
    
    // Handle DD-MM-YYYY format
    const parts = dateStr.split('-');
    if (parts.length === 3) {
      const day = parseInt(parts[0], 10);
      const month = parseInt(parts[1], 10) - 1; // months are 0-indexed
      const year = parseInt(parts[2], 10);
      const date = new Date(year, month, day);
      date.setHours(0, 0, 0, 0);
      return date;
    }
    
    // Fallback to standard parsing
    const date = new Date(dateStr);
    date.setHours(0, 0, 0, 0);
    return date;
  }
}
