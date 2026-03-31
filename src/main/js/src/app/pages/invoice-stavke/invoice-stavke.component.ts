import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { HttpClient } from '@angular/common/http';
import { CommonModule } from '@angular/common';
import { forkJoin } from 'rxjs';
import { CrudTableComponent } from '../../components/tables/crud-table/crud-table.component';
import { CrudActionsConfig, CrudFieldConfig } from '../../components/tables/crud-table/crud-field-config';
import { environment } from '../../../environments/environment';
import { ButtonDirective } from '@coreui/angular';
import { IconDirective, IconSetService } from '@coreui/icons-angular';
import { cilArrowLeft } from '@coreui/icons';

interface InvoiceItemResponse {
  invoiceItemId: number;
  invoiceHeaderId: number;
  articleCode: string | null;
  articleName: string;
  quantity: number;
  purchasePrice: number;
  marginPercent: number | null;
  priceWithoutVat: number | null;
  vatRate: number | null;
  mpcPrice: number | null;
  totalAmount: number | null;
  active: boolean | null;
}

interface InvoiceItemRequest {
  articleCode: string | null;
  articleName: string;
  quantity: number;
  purchasePrice: number;
  marginPercent: number | null;
  vatRate: number | null;
  active: boolean | null;
}

@Component({
  selector: 'app-invoice-stavke',
  standalone: true,
  imports: [
    CommonModule,
    CrudTableComponent,
    ButtonDirective,
    IconDirective
  ],
  providers: [IconSetService],
  templateUrl: './invoice-stavke.component.html',
  styleUrl: './invoice-stavke.component.scss'
})
export class InvoiceStavkeComponent implements OnInit {

  invoiceHeaderId: number | null = null;
  items: any[] = [];

  headers = [
    'articleCode',
    'articleName',
    'quantity',
    'purchasePrice',
    'marginPercent',
    'priceWithoutVat',
    'vatRate',
    'mpcPrice',
    'totalAmount',
    'active'
  ];

  filter = [
    'articleCode',
    'articleName',
    'active'
  ];

  actions: CrudActionsConfig = {
    add: true,
    edit: true,
    delete: true,
    export: true
  };

  fields: CrudFieldConfig[] = [
    {
      key: 'articleCode',
      label: 'Šifra artikla',
      type: 'text',
      visible: true,
      placeholder: 'Šifra artikla (opcionalno)'
    },
    {
      key: 'articleName',
      label: 'Naziv artikla',
      type: 'text',
      visible: true,
      required: true,
      placeholder: 'Naziv artikla',
      requiredMessage: 'Naziv artikla je obavezan.'
    },
    {
      key: 'quantity',
      label: 'Količina',
      type: 'number',
      visible: true,
      required: true,
      defaultValue: 1,
      min: 0.0001,
      placeholder: '1',
      requiredMessage: 'Količina je obavezna.'
    },
    {
      key: 'purchasePrice',
      label: 'Nabavna cijena (NC)',
      type: 'number',
      visible: true,
      required: true,
      defaultValue: 0,
      min: 0,
      placeholder: '0.00',
      requiredMessage: 'Nabavna cijena je obavezna.'
    },
    {
      key: 'marginPercent',
      label: 'Marža (%)',
      type: 'number',
      visible: true,
      defaultValue: 0,
      min: 0,
      placeholder: '0.00'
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
      key: 'priceWithoutVat',
      label: 'Cijena bez PDV',
      type: 'number',
      visible: true,
      readOnly: true,
      placeholder: 'Automatski'
    },
    {
      key: 'mpcPrice',
      label: 'MPC (sa PDV)',
      type: 'number',
      visible: true,
      readOnly: true,
      placeholder: 'Automatski'
    },
    {
      key: 'totalAmount',
      label: 'Ukupno',
      type: 'number',
      visible: true,
      readOnly: true,
      placeholder: 'Automatski'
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
    private route: ActivatedRoute,
    private router: Router,
    private http: HttpClient,
    private iconSet: IconSetService
  ) {
    iconSet.icons = { cilArrowLeft };
  }

  ngOnInit(): void {
    const id = this.route.snapshot.paramMap.get('invoiceHeaderId');
    if (id) {
      this.invoiceHeaderId = Number(id);
      this.loadItems();
    }
  }

  loadItems(): void {
    if (!this.invoiceHeaderId) return;
    this.http.get<InvoiceItemResponse[]>(`${environment.apiUrl}/invoices/${this.invoiceHeaderId}/items`).subscribe(res => {
      this.items = res;
    });
  }

  onAdd(row: any): void {
    if (!this.invoiceHeaderId) return;
    const payload = this.toRequest(row);
    this.http.post<InvoiceItemResponse>(
      `${environment.apiUrl}/invoices/${this.invoiceHeaderId}/items`, payload
    ).subscribe({ next: () => this.loadItems() });
  }

  onEdit(row: any): void {
    if (!this.invoiceHeaderId || !row?.invoiceItemId) return;
    const payload = this.toRequest(row);
    this.http.put<InvoiceItemResponse>(
      `${environment.apiUrl}/invoices/${this.invoiceHeaderId}/items/${row.invoiceItemId}`, payload
    ).subscribe({ next: () => this.loadItems() });
  }

  onDelete(row: any): void {
    if (!this.invoiceHeaderId || !row?.invoiceItemId) return;
    this.http.delete(
      `${environment.apiUrl}/invoices/${this.invoiceHeaderId}/items/${row.invoiceItemId}`
    ).subscribe({ next: () => this.loadItems() });
  }

  onDeleteMany(rows: any[]): void {
    if (!this.invoiceHeaderId || !rows?.length) return;
    const deletions = rows
      .map(row => row?.invoiceItemId)
      .filter((id: number | undefined) => !!id)
      .map((id: number) =>
        this.http.delete(`${environment.apiUrl}/invoices/${this.invoiceHeaderId}/items/${id}`)
      );
    if (!deletions.length) return;
    forkJoin(deletions).subscribe({ next: () => this.loadItems() });
  }

  goBack(): void {
    this.router.navigate(['/pages/ulazne-fakture']);
  }

  private toRequest(row: any): InvoiceItemRequest {
    return {
      articleCode: row.articleCode || null,
      articleName: row.articleName || '',
      quantity: this.toNumberOrNull(row.quantity) ?? 1,
      purchasePrice: this.toNumberOrNull(row.purchasePrice) ?? 0,
      marginPercent: this.toNumberOrNull(row.marginPercent) ?? 0,
      vatRate: this.toNumberOrNull(row.vatRate) ?? 17,
      active: row.active ?? true
    };
  }

  private toNumberOrNull(value: any): number | null {
    if (value === null || value === undefined || value === '') return null;
    const num = Number(value);
    return Number.isNaN(num) ? null : num;
  }
}
