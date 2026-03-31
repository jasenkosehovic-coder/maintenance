import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { HttpClient } from '@angular/common/http';
import { forkJoin } from 'rxjs';
import { CrudTableComponent } from '../../components/tables/crud-table/crud-table.component';
import { CrudActionsConfig, CrudFieldConfig } from '../../components/tables/crud-table/crud-field-config';
import { AuthService } from '../../auth/shared/auth.service';
import { environment } from '../../../environments/environment';

interface InvoiceHeaderResponse {
  invoiceHeaderId: number;
  invoiceNumber: string;
  invoiceDate: string | null;
  supplierName: string;
  description: string | null;
  vatRate: number | null;
  totalAmountWithoutVat: number | null;
  totalAmountWithVat: number | null;
  active: boolean | null;
  sysCreatedBy: string | null;
  sysModifiedBy: string | null;
}

interface InvoiceHeaderRequest {
  invoiceNumber: string;
  invoiceDate: string | null;
  supplierName: string;
  description: string | null;
  vatRate: number | null;
  totalAmountWithoutVat: number | null;
  totalAmountWithVat: number | null;
  active: boolean | null;
}

@Component({
  selector: 'app-ulazne-fakture',
  standalone: true,
  imports: [CrudTableComponent],
  templateUrl: './ulazne-fakture.component.html',
  styleUrl: './ulazne-fakture.component.scss'
})
export class UlazneFaktureComponent implements OnInit {

  invoices: any[] = [];

  headers = [
    'invoiceNumber',
    'invoiceDate',
    'supplierName',
    'description',
    'vatRate',
    'totalAmountWithoutVat',
    'totalAmountWithVat',
    'active'
  ];

  filter = [
    'invoiceNumber',
    'invoiceDate',
    'supplierName',
    'description',
    'active'
  ];

  actions: CrudActionsConfig = {
    add: true,
    edit: true,
    delete: true,
    export: true,
    navigate: true,
    navigateLabel: 'Stavke fakture'
  };

  fields: CrudFieldConfig[] = [
    {
      key: 'invoiceNumber',
      label: 'Broj fakture',
      type: 'text',
      visible: true,
      required: true,
      placeholder: 'npr. F-2024-001',
      requiredMessage: 'Broj fakture je obavezan.'
    },
    {
      key: 'invoiceDate',
      label: 'Datum fakture',
      type: 'date',
      visible: true,
      required: true,
      placeholder: 'DD-MM-YYYY',
      requiredMessage: 'Datum fakture je obavezan.'
    },
    {
      key: 'supplierName',
      label: 'Dobavljač',
      type: 'text',
      visible: true,
      required: true,
      placeholder: 'Naziv dobavljača',
      requiredMessage: 'Naziv dobavljača je obavezan.'
    },
    {
      key: 'description',
      label: 'Opis',
      type: 'text',
      visible: true,
      placeholder: 'Opis fakture (opcionalno)'
    },
    {
      key: 'vatRate',
      label: 'Stopa PDV (%)',
      type: 'number',
      visible: true,
      defaultValue: 17,
      min: 0,
      max: 100,
      placeholder: '17'
    },
    {
      key: 'totalAmountWithoutVat',
      label: 'Iznos bez PDV',
      type: 'number',
      visible: true,
      defaultValue: 0,
      min: 0,
      placeholder: '0.00'
    },
    {
      key: 'totalAmountWithVat',
      label: 'Iznos sa PDV',
      type: 'number',
      visible: true,
      defaultValue: 0,
      min: 0,
      placeholder: '0.00'
    },
    {
      key: 'active',
      label: 'Aktivna',
      type: 'boolean',
      visible: false,
      defaultValue: true
    }
  ];

  constructor(
    private http: HttpClient,
    private authService: AuthService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.loadInvoices();
  }

  loadInvoices(): void {
    const userId = this.authService.getUserId();
    if (!userId) {
      this.invoices = [];
      return;
    }
    this.http.get<InvoiceHeaderResponse[]>(`${environment.apiUrl}/invoices/user/${userId}`).subscribe(res => {
      this.invoices = res;
    });
  }

  onAdd(row: any): void {
    const userId = this.authService.getUserId();
    if (!userId) return;
    const payload = this.toRequest(row);
    this.http.post<InvoiceHeaderResponse>(`${environment.apiUrl}/invoices/user/${userId}`, payload).subscribe({
      next: () => this.loadInvoices()
    });
  }

  onEdit(row: any): void {
    const userId = this.authService.getUserId();
    if (!userId || !row?.invoiceHeaderId) return;
    const payload = this.toRequest(row);
    this.http.put<InvoiceHeaderResponse>(
      `${environment.apiUrl}/invoices/user/${userId}/${row.invoiceHeaderId}`, payload
    ).subscribe({ next: () => this.loadInvoices() });
  }

  onDelete(row: any): void {
    const userId = this.authService.getUserId();
    if (!userId || !row?.invoiceHeaderId) return;
    this.http.delete(`${environment.apiUrl}/invoices/user/${userId}/${row.invoiceHeaderId}`).subscribe({
      next: () => this.loadInvoices()
    });
  }

  onDeleteMany(rows: any[]): void {
    const userId = this.authService.getUserId();
    if (!userId || !rows?.length) return;
    const deletions = rows
      .map(row => row?.invoiceHeaderId)
      .filter((id: number | undefined) => !!id)
      .map((id: number) =>
        this.http.delete(`${environment.apiUrl}/invoices/user/${userId}/${id}`)
      );
    if (!deletions.length) return;
    forkJoin(deletions).subscribe({ next: () => this.loadInvoices() });
  }

  onNavigate(row: any): void {
    if (row?.invoiceHeaderId) {
      this.router.navigate(['/pages/ulazne-fakture', row.invoiceHeaderId, 'stavke']);
    }
  }

  private toRequest(row: any): InvoiceHeaderRequest {
    return {
      invoiceNumber: row.invoiceNumber || '',
      invoiceDate: row.invoiceDate || null,
      supplierName: row.supplierName || '',
      description: row.description || null,
      vatRate: this.toNumberOrNull(row.vatRate) ?? 17,
      totalAmountWithoutVat: this.toNumberOrNull(row.totalAmountWithoutVat) ?? 0,
      totalAmountWithVat: this.toNumberOrNull(row.totalAmountWithVat) ?? 0,
      active: row.active ?? true
    };
  }

  private toNumberOrNull(value: any): number | null {
    if (value === null || value === undefined || value === '') return null;
    const num = Number(value);
    return Number.isNaN(num) ? null : num;
  }
}
