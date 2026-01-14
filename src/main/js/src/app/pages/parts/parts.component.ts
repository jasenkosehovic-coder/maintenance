import { Component } from '@angular/core';
import { CrudTableComponent } from '../../components/tables/crud-table/crud-table.component';
import { CrudActionsConfig, CrudFieldConfig } from '../../components/tables/crud-table/crud-field-config';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../../environments/environment';
import { AuthService } from '../../auth/shared/auth.service';
import { forkJoin } from 'rxjs';

interface PartResponse {
  partId: number;
  name: string;
  description?: string | null;
  makeName?: string | null;
  modelName?: string | null;
  aircraftId?: number | null;
  sysCreatedDate?: string | null;
  active?: boolean | null;
}

interface PartRequest {
  name: string;
  description: string | null;
  makeName: string | null;
  modelName: string | null;
  aircraftId: number | null;
  active: boolean | null;
}

@Component({
  selector: 'app-parts',
  standalone: true,
  imports: [
    CrudTableComponent
  ],
  templateUrl: './parts.component.html',
  styleUrl: './parts.component.scss',
})
export class PartsComponent {
  headers = [
    'name',
    'description',
    'makeName',
    'modelName',
    'active'
  ];

  filter = [
    'name',
    'description',
    'makeName',
    'modelName',
    'active'
  ];

  parts: any[] = [];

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
      placeholder: 'Part name',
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
      key: 'active',
      label: 'Active',
      type: 'boolean',
      visible: true,
      defaultValue: true
    }
  ];

  constructor(private http: HttpClient, private authService: AuthService) { }

  ngOnInit() {
    this.loadParts();
  }

  loadParts() {
    const selectedAircraftId = this.authService.getSelectedAircraftId();
    const query = selectedAircraftId ? `?aircraftId=${selectedAircraftId}` : '';
    this.http.get<PartResponse[]>(`${environment.apiUrl}/parts${query}`).subscribe(res => {
      this.parts = res;
    });
  }

  onAdd(row: any) {
    const payload = this.toRequest(row);
    this.http.post<PartResponse>(`${environment.apiUrl}/parts`, payload).subscribe({
      next: () => this.loadParts()
    });
  }

  onEdit(row: any) {
    if (!row?.partId) {
      return;
    }
    const payload = this.toRequest(row);
    this.http.put<PartResponse>(`${environment.apiUrl}/parts/${row.partId}`, payload).subscribe({
      next: () => this.loadParts()
    });
  }

  onDelete(row: any) {
    if (!row?.partId) {
      return;
    }
    this.http.delete(`${environment.apiUrl}/parts/${row.partId}`).subscribe({
      next: () => this.loadParts()
    });
  }

  onDeleteMany(rows: any[]) {
    if (!rows || rows.length === 0) {
      return;
    }
    const deletions = rows
      .map(row => row?.partId)
      .filter((partId: number | undefined) => !!partId)
      .map((partId: number) =>
        this.http.delete(`${environment.apiUrl}/parts/${partId}`)
      );
    if (deletions.length === 0) {
      return;
    }
    forkJoin(deletions).subscribe({
      next: () => this.loadParts()
    });
  }

  private toRequest(row: any): PartRequest {
    const selectedAircraftId = this.authService.getSelectedAircraftId();
    return {
      name: row.name,
      description: row.description || null,
      makeName: row.makeName || null,
      modelName: row.modelName || null,
      aircraftId: row.aircraftId ?? selectedAircraftId ?? null,
      active: row.active ?? true
    };
  }
}
