import { Component } from '@angular/core';
import { CrudTableComponent } from '../../components/tables/crud-table/crud-table.component';
import { CrudActionsConfig, CrudFieldConfig } from '../../components/tables/crud-table/crud-field-config';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../../environments/environment';
import { AuthService } from '../../auth/shared/auth.service';
import { forkJoin } from 'rxjs';

interface PositionResponse {
  positionId: number;
  name: string;
  description?: string | null;
  ata?: string | null;
  aircraftId?: number | null;
  sysCreatedDate?: string | null;
  active?: boolean | null;
}

interface PositionRequest {
  name: string;
  description: string | null;
  ata: string | null;
  aircraftId: number | null;
  active: boolean | null;
}

@Component({
  selector: 'app-positions',
  standalone: true,
  imports: [
    CrudTableComponent
  ],
  templateUrl: './positions.component.html',
  styleUrl: './positions.component.scss',
})
export class PositionsComponent {
  headers = [
    'name',
    'description',
    'ata',
    'active'
  ];

  filter = [
    'name',
    'description',
    'ata',
    'active'
  ];

  positions: any[] = [];

  actions: CrudActionsConfig = {
    add: true,
    edit: true,
    delete: true,
    export: true
  };

  fields: CrudFieldConfig[] = [
    {
      key: 'name',
      label: 'Name',
      type: 'text',
      visible: true,
      required: true,
      placeholder: 'Position name',
      requiredMessage: 'Name is required.'
    },
    {
      key: 'description',
      label: 'Description',
      type: 'text',
      visible: true,
      placeholder: 'Description'
    },
    {
      key: 'ata',
      label: 'ATA',
      type: 'text',
      visible: true,
      placeholder: 'ATA'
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
    this.loadPositions();
  }

  loadPositions() {
    const selectedAircraftId = this.authService.getSelectedAircraftId();
    const query = selectedAircraftId ? `?aircraftId=${selectedAircraftId}` : '';
    this.http.get<PositionResponse[]>(`${environment.apiUrl}/positions${query}`).subscribe(res => {
      this.positions = res;
    });
  }

  onAdd(row: any) {
    const payload = this.toRequest(row);
    this.http.post<PositionResponse>(`${environment.apiUrl}/positions`, payload).subscribe({
      next: () => this.loadPositions()
    });
  }

  onEdit(row: any) {
    if (!row?.positionId) {
      return;
    }
    const payload = this.toRequest(row);
    this.http.put<PositionResponse>(`${environment.apiUrl}/positions/${row.positionId}`, payload).subscribe({
      next: () => this.loadPositions()
    });
  }

  onDelete(row: any) {
    if (!row?.positionId) {
      return;
    }
    this.http.delete(`${environment.apiUrl}/positions/${row.positionId}`).subscribe({
      next: () => this.loadPositions()
    });
  }

  onDeleteMany(rows: any[]) {
    if (!rows || rows.length === 0) {
      return;
    }
    const deletions = rows
      .map(row => row?.positionId)
      .filter((positionId: number | undefined) => !!positionId)
      .map((positionId: number) =>
        this.http.delete(`${environment.apiUrl}/positions/${positionId}`)
      );
    if (deletions.length === 0) {
      return;
    }
    forkJoin(deletions).subscribe({
      next: () => this.loadPositions()
    });
  }

  private toRequest(row: any): PositionRequest {
    const selectedAircraftId = this.authService.getSelectedAircraftId();
    return {
      name: row.name,
      description: row.description || null,
      ata: row.ata || null,
      aircraftId: row.aircraftId ?? selectedAircraftId ?? null,
      active: row.active ?? true
    };
  }
}
