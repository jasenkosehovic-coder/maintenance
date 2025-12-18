import { CommonModule } from '@angular/common';
import { Component, EventEmitter, Input, Output, AfterViewInit, ViewChildren, QueryList, ElementRef } from '@angular/core';
import { FormsModule, NgForm, NgModel } from '@angular/forms';
import {
  ButtonCloseDirective, ButtonDirective, ModalBodyComponent, ModalComponent,
  ModalFooterComponent, ModalHeaderComponent, ModalTitleDirective, TableDirective, TooltipDirective
} from '@coreui/angular';
import { brandSet, cilCalendar, cilDescription, cilFilterX, cilLibraryAdd, cilPen, cilSpreadsheet, cilTrash } from '@coreui/icons';
import { IconDirective, IconSetService } from '@coreui/icons-angular';
import { CrudActionsConfig, CrudFieldConfig, CrudFieldOption, CrudFieldType } from './crud-field-config';
import jsPDF from 'jspdf';
import autoTable from 'jspdf-autotable';


@Component({
  selector: 'crud-table',
  standalone: true,
  imports: [
    CommonModule,
    TableDirective,
    FormsModule,
    IconDirective,
    ModalFooterComponent,
    ButtonDirective,
    ModalComponent,
    ModalHeaderComponent,
    ModalTitleDirective,
    ButtonCloseDirective,
    ModalBodyComponent,
    TooltipDirective              // ✅ za tooltip na error
  ],
  templateUrl: './crud-table.component.html',
  styleUrl: './crud-table.component.scss',
  providers: [IconSetService]
})
export class CrudTableComponent implements AfterViewInit {

  @ViewChildren('crudFieldInput', { read: ElementRef })
  fieldInputs!: QueryList<ElementRef<HTMLElement>>;

  @Input() headers: string[] = [];
  @Input() data: any[] = [];
  @Input() fields: CrudFieldConfig[] = [];
  @Input() filterableColumns: string[] = [];
  @Input() actions: CrudActionsConfig = {
    add: true,
    edit: true,
    delete: true,
    export: true
  };
  @Input() exportName: string = 'Table Export';

  /** spinner & disable dugmadi tokom request-a */
  @Input() saving = false;             // ✅ parent može postaviti dok radi API

  /** CRUD eventovi (za buduće API pozive / optimistic update) */
  @Output() selectionChange = new EventEmitter<any[]>();
  @Output() add = new EventEmitter<any>();
  @Output() edit = new EventEmitter<any>();
  @Output() delete = new EventEmitter<any>();
  @Output() deleteMany = new EventEmitter<any[]>();

  pageSize = 5;
  currentPage = 1;
  pageSizeOptions = [5, 10, 20, 50, 100];

  sortedColumn: string | null = null;
  sortDirection: 'asc' | 'desc' | null = null;

  filters: { [key: string]: any } = {};
  selectedSet = new Set<any>();

  deleteModalVisible = false;
  deleteMode: 'single' | 'multiple' = 'single';
  itemToDelete: any = null;
  @Input() idField: string = 'id';

  editModalVisible = false;
  editMode: 'add' | 'edit' | null = null;
  editModel: any = {};
  editingIndex: number | null = null;
  isSubmitting = false; // spinner & disable dugmadi
  // autofocus na prvo polje
  @ViewChildren('crudFieldInput') crudFieldInputs!: QueryList<ElementRef<HTMLElement>>; // ✅
  // mapa: naziv kolone -> { from?: string; to?: string }
  private dateFilters: Record<string, { from?: string; to?: string }> = {};

  constructor(public iconSet: IconSetService) {
    iconSet.icons = { cilLibraryAdd, cilTrash, cilPen, cilCalendar, cilFilterX, cilSpreadsheet, cilDescription, ...brandSet };
  }

  private pad(v: number): string {
    return v < 10 ? '0' + v : '' + v;
  }

  private getExportDateTimeString(): string {
    const now = new Date();
    const yyyy = now.getFullYear();
    const mm = this.pad(now.getMonth() + 1);
    const dd = this.pad(now.getDate());
    const hh = this.pad(now.getHours());
    const mi = this.pad(now.getMinutes());
    const ss = this.pad(now.getSeconds());
    return `${yyyy}-${mm}-${dd} ${hh}:${mi}:${ss}`;
  }

  ngAfterViewInit(): void {
    // fokus nakon što se modal pojavi
    this.focusFirstField();
  }

  // --------------------- PIPELINE: filter → sort → paginate ---------------------

  get totalPages(): number {
    return Math.max(1, Math.ceil(this.filteredData.length / this.pageSize));
  }

  get sortedData(): any[] {
    if (!this.sortedColumn || !this.sortDirection) {
      return this.filteredData;
    }

    const dir = this.sortDirection === 'asc' ? 1 : -1;
    const col = this.sortedColumn;

    return [...this.filteredData].sort((a, b) => {
      const va = a[col];
      const vb = b[col];

      if (va == null && vb == null) return 0;
      if (va == null) return -1 * dir;
      if (vb == null) return 1 * dir;

      if (typeof va === 'number' && typeof vb === 'number') {
        return (va - vb) * dir;
      }

      return String(va).localeCompare(String(vb)) * dir;
    });
  }

  get pagedData(): any[] {
    const start = (this.currentPage - 1) * this.pageSize;
    return this.sortedData.slice(start, start + this.pageSize);
  }

  // --------------------- SORT ---------------------

  onHeaderClick(headerKey: string): void {
    if (this.sortedColumn === headerKey) {
      if (this.sortDirection === 'asc') {
        this.sortDirection = 'desc';
      } else if (this.sortDirection === 'desc') {
        this.sortDirection = null;
        this.sortedColumn = null;
      } else {
        this.sortDirection = 'asc';
      }
    } else {
      this.sortedColumn = headerKey;
      this.sortDirection = 'asc';
    }
    this.currentPage = 1;
  }

  // --------------------- FILTER ---------------------

  isFilterable(col: string): boolean {
    return this.filterableColumns.length === 0 || this.filterableColumns.includes(col);
  }

  onFilterChange(): void {
    this.currentPage = 1;
  }

  // --------------------- PAGINATION ---------------------

  goToPage(page: number): void {
    if (page < 1 || page > this.totalPages) return;
    this.currentPage = page;
  }

  prevPage(): void {
    this.goToPage(this.currentPage - 1);
  }

  nextPage(): void {
    this.goToPage(this.currentPage + 1);
  }

  onPageSizeChange(value: string): void {
    this.pageSize = Number(value) || 5;
    this.currentPage = 1;
  }

  trackByRowIndex(index: number): number {
    return index;
  }

  // --------------------- SELECTION ---------------------

  get isAllSelected(): boolean {
    if (!this.pagedData.length) return false;
    return this.pagedData.every(row => this.selectedSet.has(row));
  }

  isSelected(row: any): boolean {
    return this.selectedSet.has(row);
  }

  toggleAll(event: Event): void {
    const checked = (event.target as HTMLInputElement).checked;
    if (checked) {
      this.pagedData.forEach(row => this.selectedSet.add(row));
    } else {
      this.pagedData.forEach(row => this.selectedSet.delete(row));
    }
    this.emitSelectionChange();
  }

  toggleRow(row: any, event: Event): void {
    const checked = (event.target as HTMLInputElement).checked;
    if (checked) {
      this.selectedSet.add(row);
    } else {
      this.selectedSet.delete(row);
    }
    this.emitSelectionChange();
  }

  private emitSelectionChange(): void {
    this.selectionChange.emit(Array.from(this.selectedSet));
  }

  get hasSelected(): boolean {
    return this.selectedSet.size > 0;
  }

  // --------------------- DELETE MODAL ---------------------

  openDeleteSingle(item: any): void {
    this.deleteMode = 'single';
    this.itemToDelete = item;
    this.deleteModalVisible = true;
  }

  openDeleteMultiple(): void {
    if (this.selectedSet.size === 0) {
      return;
    }
    this.deleteMode = 'multiple';
    this.deleteModalVisible = true;
  }

  confirmDelete(): void {
    if (this.deleteMode === 'single' && this.itemToDelete) {
      // lokalno brisanje
      this.data = this.data.filter(d => d !== this.itemToDelete);
      this.delete.emit(this.itemToDelete);            // ✅ event za parent
    }

    if (this.deleteMode === 'multiple') {
      const toDelete = Array.from(this.selectedSet);
      this.data = this.data.filter(d => !this.selectedSet.has(d));
      this.deleteMany.emit(toDelete);                 // ✅ event za parent
    }
    this.selectedSet.clear();
    this.deleteModalVisible = false;
    this.itemToDelete = null;
  }

  onModalVisibleChange(event: boolean) {
    this.deleteModalVisible = event;
  }

  // --------------------- ADD / EDIT MODAL ---------------------

  onAddClick(): void {
    this.editMode = 'add';
    this.editModel = {};

    this.fields.forEach(f => {
      if (f.type === 'boolean') this.editModel[f.key] = false;
      else if (f.type === 'date') this.editModel[f.key] = this.toInputDate(null);
      else this.editModel[f.key] = '';
    });

    this.editModalVisible = true;
    this.focusFirstField();
  }

  onEditClick(row: any): void {
    this.editMode = 'edit';
    this.editModel = { ...row };

    // ako je date, konvertuj za input
    this.fields
      .filter(f => f.type === 'date')
      .forEach(f => {
        this.editModel[f.key] = this.toInputDate(this.editModel[f.key]);
      });

    // nađi index
    this.editingIndex = this.data.indexOf(row);
    this.editModalVisible = true;
    this.focusFirstField();
  }

  private focusFirstField(): void {
    setTimeout(() => {
      const first = this.fieldInputs?.first;
      first?.nativeElement?.focus();
    }, 100);
  }


  onEditModalVisibleChange(visible: any): void {
    this.editModalVisible = !!visible;

    if (this.editModalVisible) {
      this.focusFirstField();
    } else {
      this.editMode = null;
      this.editingIndex = null;
    }
  }

  onSaveEdit(form: NgForm): void {
    if (form.invalid) {
      form.control.markAllAsTouched();
      return;
    }

    this.isSubmitting = true;

    // pripremi payload
    const payload = { ...this.editModel };

    this.fields
      .filter(f => f.type === 'date')
      .forEach(f => {
        payload[f.key] = this.fromInputDate(payload[f.key]);
      });

    // ovdje bi inače išao API poziv (optimistic update + EventEmitter)
    if (this.editMode === 'add') {
      this.data = [...this.data, payload];
      this.add.emit(payload);
    } else if (this.editMode === 'edit' && this.editingIndex !== null) {
      const updated = [...this.data];
      updated[this.editingIndex] = payload;
      this.data = updated;
      this.edit.emit(payload);
    }

    this.isSubmitting = false;
    this.editModalVisible = false;
    this.editMode = null;
    this.editingIndex = null;
  }

  // --------------------- VALIDACIJA & PORUKE ---------------------
  private toInputDate(value: string | null | undefined): string | null {
    if (!value) return null;

    // ako dolazi kao DD.MM.YYYY -> konverzija u YYYY-MM-DD
    if (/^\d{2}\.\d{2}\.\d{4}$/.test(value)) {
      const [dd, mm, yyyy] = value.split('.');
      return `${yyyy}-${mm}-${dd}`;
    }

    // ako je ISO (npr. 2025-12-08T12:34:56Z) -> uzmi samo datum
    if (value.includes('T')) {
      return value.substring(0, 10);
    }

    // pod pretpostavkom da je već YYYY-MM-DD
    return value;
  }


  private fromInputDate(value: string | null | undefined): string | null {
    if (!value) return null;
    // value je već 'YYYY-MM-DD' iz <input type="date">
    return value;
  }


  getErrorMessage(f: CrudFieldConfig): string {
    if (f.validationMessage) return f.validationMessage;

    switch (f.type) {
      case 'email':
        return 'Please enter a valid email address.';
      case 'number':
        return 'Please enter a valid number.';
      case 'date':
        return 'Please enter a valid date.';
      default:
        return 'This field is required.';
    }
  }

  isFieldVisible(f: CrudFieldConfig): boolean {
    return f.visible !== false; // undefined => true
  }

  isFieldInvalid(form: NgForm, f: CrudFieldConfig): boolean {
    const control = form.controls[f.key];
    return !!control && control.invalid && (control.touched || control.dirty);
  }

  getFieldErrorMessage(form: NgForm, f: CrudFieldConfig): string {
    const control = form.controls[f.key];
    if (!control || !control.errors) return '';

    if (control.errors['required']) {
      return f.requiredMessage || 'This field is required';
    }
    if (control.errors['min']) {
      return f.minMessage || 'Value is below minimum';
    }
    if (control.errors['max']) {
      return f.maxMessage || 'Value is above maximum';
    }
    if (control.errors['pattern']) {
      return f.patternMessage || 'Invalid format';
    }

    return f.generalErrorMessage || 'Invalid value';
  }

  onFieldChange(f: CrudFieldConfig, model: NgModel): void {
    const control = model.control;
    const value = control.value;
    let errors: any = { ...(control.errors || {}) };

    // ---------- broj: custom min/max ----------
    if (f.type === 'number') {
      const num =
        value !== null && value !== undefined && value !== ''
          ? Number(value)
          : null;

      delete errors['min'];
      delete errors['max'];

      if (num !== null && !Number.isNaN(num)) {
        if (typeof f.min === 'number' && num < f.min) {
          errors['min'] = { min: f.min, actual: num };
        }
        if (typeof f.max === 'number' && num > f.max) {
          errors['max'] = { max: f.max, actual: num };
        }
      }
    }

    // ---------- datum: custom min/max ----------
    if (f.type === 'date') {
      delete errors['min'];
      delete errors['max'];

      const toDate = (v: string | number | null | undefined): Date | null => {
        if (v === null || v === undefined || v === '') return null;

        const s = String(v).trim();

        // očekujemo 'YYYY-MM-DD' (tvoj standard)
        if (/^\d{4}-\d{2}-\d{2}$/.test(s)) {
          const [yyyy, mm, dd] = s.split('-');
          return new Date(Number(yyyy), Number(mm) - 1, Number(dd));
        }

        // ako dođe ISO 'YYYY-MM-DDTHH:mm:ss'
        if (/^\d{4}-\d{2}-\d{2}T/.test(s)) {
          const iso = s.substring(0, 10);
          const [yyyy, mm, dd] = iso.split('-');
          return new Date(Number(yyyy), Number(mm) - 1, Number(dd));
        }

        // fallback – nepoznat format
        return null;
      };

      const dateValue = toDate(value);

      const minDate = typeof f.min === 'string' ? toDate(f.min) : null;
      const maxDate = typeof f.max === 'string' ? toDate(f.max) : null;

      if (dateValue) {
        if (minDate && dateValue < minDate) {
          errors['min'] = { min: f.min, actual: value };
        }
        if (maxDate && dateValue > maxDate) {
          errors['max'] = { max: f.max, actual: value };
        }
      }
    }

    // ---------- primijeni rezultate ----------
    if (Object.keys(errors).length === 0) {
      control.setErrors(null);
    } else {
      control.setErrors(errors);
    }
  }


  getMinAttr(f: CrudFieldConfig): string | null {
    if (f.min == null) {
      return null;
    }

    // za date očekujemo string u formatu 'YYYY-MM-DD' ili nešto što možemo srezati na 10 znakova
    if (f.type === 'date') {
      const v = String(f.min);
      // ako dolazi sa vremenom (ISO), uzmi samo datum
      if (v.length >= 10) {
        return v.substring(0, 10); // yyyy-MM-dd
      }
      return v;
    }

    // za number/email/text => sve je string, HTML min/max svakako su string atributi
    return String(f.min);
  }

  getMaxAttr(f: CrudFieldConfig): string | null {
    if (f.max == null) {
      return null;
    }

    if (f.type === 'date') {
      const v = String(f.max);
      if (v.length >= 10) {
        return v.substring(0, 10); // yyyy-MM-dd
      }
      return v;
    }

    return String(f.max);
  }

  getFieldConfigForColumn(columnKey: string): CrudFieldConfig | undefined {
    return this.fields.find(f => f.key === columnKey);
  }

  getFieldByKey(key: string): CrudFieldConfig | undefined {
    return this.fields.find(f => f.key === key);
  }

  getFieldConfig(col: string): CrudFieldConfig | undefined {
    return this.fields.find(f => f.key === col);
  }

  getFieldType(col: string): CrudFieldType | 'text' {
    return this.getFieldConfig(col)?.type || 'text';
  }

  getFieldOptions(col: string): CrudFieldOption[] {
    return this.getFieldConfig(col)?.options || [];
  }

  onBooleanFilterChange(col: string, value: 'all' | 'true' | 'false'): void {
    if (value === 'all') {
      delete this.filters[col];
    } else {
      this.filters[col] = value;
    }
    this.onFilterChange();
  }

  get filteredData(): any[] {
    let result = [...this.data];

    for (const [col, rawFilter] of Object.entries(this.filters)) {
      const field = this.getFieldConfig(col);
      const type = field?.type || 'text';

      // TEXT / EMAIL – contains
      if (type === 'text' || type === 'email') {
        const term = String(rawFilter ?? '').trim().toLowerCase();
        if (!term) continue;

        result = result.filter(row => {
          const cell = row[col];
          return cell != null && String(cell).toLowerCase().includes(term);
        });
        continue;
      }

      // NUMBER – exact match
      if (type === 'number') {
        if (rawFilter === null || rawFilter === undefined || rawFilter === '') continue;
        const target = Number(rawFilter);
        if (Number.isNaN(target)) continue;

        result = result.filter(row => {
          const cell = row[col];
          if (cell === null || cell === undefined || cell === '') return false;
          const val = Number(cell);
          return !Number.isNaN(val) && val === target;
        });
        continue;
      }

      // BOOLEAN – 'true' / 'false'
      if (type === 'boolean') {
        if (rawFilter === 'true') {
          result = result.filter(row => !!row[col] === true);
        } else if (rawFilter === 'false') {
          result = result.filter(row => !!row[col] === false);
        }
        continue;
      }

      // SELECT – equality
      if (type === 'select') {
        if (rawFilter === null || rawFilter === undefined || rawFilter === '') continue;
        result = result.filter(row => row[col] === rawFilter);
        continue;
      }

      // DATE – od–do, ISO 'yyyy-MM-dd'
      if (type === 'date') {
        const filterObj = rawFilter as { from?: string; to?: string };
        if (!filterObj || (!filterObj.from && !filterObj.to)) continue;

        const from = filterObj.from;
        const to = filterObj.to;

        result = result.filter(row => {
          const val = row[col];
          if (!val) return false;

          // koristimo postojeću helper metodu koja ti normalizira u 'yyyy-MM-dd'
          const rowDate = this.toInputDate(val); // već imaš ovu metodu
          if (!rowDate) return false;

          if (from && rowDate < from) return false;
          if (to && rowDate > to) return false;

          return true;
        });
        continue;
      }

      // DEFAULT – ponašaj se kao text
      const term = String(rawFilter ?? '').trim().toLowerCase();
      if (!term) continue;
      result = result.filter(row => {
        const cell = row[col];
        return cell != null && String(cell).toLowerCase().includes(term);
      });
    }

    // 2. date od–do filteri
    for (const [col, range] of Object.entries(this.dateFilters)) {
      if (!range.from && !range.to) continue;

      result = result.filter(row => {
        const raw = row[col];

        if (!raw) return false;

        // pretpostavljamo da je vrijednost u formatu 'YYYY-MM-DD'
        // ili 'YYYY-MM-DDTHH:mm:ss'
        const val: string = String(raw).substring(0, 10); // uzmi samo datum

        if (range.from && val < range.from) {
          return false;
        }
        if (range.to && val > range.to) {
          return false;
        }
        return true;
      });
    }

    return result;
  }

  // vrati ili inicijalizuj filter za kolonu
  getDateFilter(col: string): { from?: string; to?: string } {
    if (!this.dateFilters[col]) {
      this.dateFilters[col] = {};
    }
    return this.dateFilters[col];
  }

  onDateFilterChange(col: string, value: string, which: 'from' | 'to'): void {
    const f = this.getDateFilter(col);
    f[which] = value || undefined;
    this.currentPage = 1;
  }

  // otvori native date picker
  openDatePicker(input: HTMLInputElement): void {
    // moderne verzije Chrome/Edge/Opera imaju showPicker()
    if ((input as any).showPicker) {
      (input as any).showPicker();
    } else {
      // fallback: fokus + click
      input.focus();
      input.click();
    }
  }

  clearAllFilters(): void {
    // reset text/number/email/select filtera
    this.filters = {};
    // reset date od–do filtera
    this.dateFilters = {};
    this.currentPage = 1;
  }

  getColClass(header: string): string {
    const type = this.getFieldType(header);
    switch (type) {
      case 'number':
        return 'col-number';
      case 'date':
        return 'col-date';
      case 'boolean':
        return 'col-boolean';
      case 'email':
        return 'col-email';
      case 'select':
        return 'col-select';
      default:
        return 'col-text';
    }
  }

  get showActionsColumn(): boolean {
    return !!(this.actions.add || this.actions.edit || this.actions.delete);
  }

  get paginationPages(): number[] {
    const total = this.totalPages;
    const current = this.currentPage;

    const maxVisible = 10; // koliko brojeva maksimalno prikazujemo

    if (total <= maxVisible) {
      return Array.from({ length: total }, (_, i) => i + 1);
    }

    const pages: number[] = [];

    pages.push(1); // uvijek prva

    let start = Math.max(2, current - 1);
    let end = Math.min(total - 1, current + 1);

    if (current === 1) {
      end = 3; // 1 2 3 … last
    }

    if (current === total) {
      start = total - 2; // first … (n-2, n-1, n)
    }

    for (let i = start; i <= end; i++) {
      pages.push(i);
    }

    pages.push(total); // uvijek zadnja

    return pages;
  }

  hasLeftDots(): boolean {
    return this.paginationPages[1] > 2;
  }

  hasRightDots(): boolean {
    const pages = this.paginationPages;
    return pages[pages.length - 2] < this.totalPages - 1;
  }

  private getHeaderLabel(key: string): string {
    const field = this.fields.find(f => f.key === key);
    return field?.label || key;
  }

  private formatCellValue(key: string, row: any): string {
    const field = this.fields.find(f => f.key === key);
    const value = row[key];

    if (field?.type === 'boolean') {
      return value ? 'Yes' : 'No';
    }

    // ako želiš npr. custom format za date, možeš dodati ovdje
    if (field?.type === 'date') {
      return value || '';
    }

    return value != null ? String(value) : '';
  }

  exportFilteredToCsv(): void {
    // 1. Uzmemo trenutno filtrirane podatke (svi redovi koji prolaze filter)
    const rows = this.filteredData;

    if (!rows || rows.length === 0) {
      // nema ništa za eksportovati, možeš tu baciti toastr ili alert
      console.warn('No filtered data to export.');
      return;
    }

    // 2. Headeri (ključevi) → ako želiš da ne exporta npr. 'id', možeš to filtrirati
    const exportHeaders = this.headers;

    // 3. Header row (labeli)
    const headerLabels = exportHeaders.map(h => this.getHeaderLabel(h));

    const csvRows: string[] = [];

    // dodaj header red
    csvRows.push(
      headerLabels
        .map(v => `"${(v ?? '').toString().replace(/"/g, '""')}"`)
        .join(',')
    );

    // 4. Data redovi
    for (const row of rows) {
      const values = exportHeaders.map(h => {
        const cell = this.formatCellValue(h, row);
        return `"${cell.replace(/"/g, '""')}"`;
      });

      csvRows.push(values.join(','));
    }

    // 5. Napravi blob i download link
    const csvContent = csvRows.join('\r\n');
    const blob = new Blob([csvContent], { type: 'text/csv;charset=utf-8;' });

    const url = URL.createObjectURL(blob);
    const link = document.createElement('a');
    link.href = url;

    const timeStamp = new Date().toISOString().slice(0, 19).replace(/[:T]/g, '-');
    link.download = `export_${timeStamp}.csv`;

    document.body.appendChild(link);
    link.click();
    document.body.removeChild(link);
    URL.revokeObjectURL(url);
  }

  exportPdf(): void {
    // koristi trenutno FILTRIRANE podatke (bez paginacije, sve stranice)
    const rows = this.filteredData;   // ako želiš i sort, možeš this.sortedData

    if (!rows || rows.length === 0) {
      return;
    }

    const doc = new jsPDF('l', 'mm', 'a4'); // landscape A4

    // 1) Pripremi meta podatke za header
    const exportDateTime = this.getExportDateTimeString();
    const companyName = sessionStorage.getItem('company') || 'Company';
    const title = this.exportName || 'Table Export';

    doc.setFontSize(12);
    doc.text(`Export: ${title}`, 14, 14);
    if (companyName) {
      doc.text(`Company: ${companyName}`, 14, 21);
    }
    doc.text(`Date: ${exportDateTime}`, 14, 28);

    // 2) Pripremi kolone za autoTable
    //   - broj kolona (#)
    //   - NE izbacujemo 'id' – koristimo sve header-e
    const columns = [
      { header: '#', dataKey: '__idx' },
      ...this.headers.map(h => ({ header: h, dataKey: h }))
    ];

    // 3) Pripremi body: svaki red dobija __idx = redni broj
    const body = rows.map((row, index) => {
      return {
        __idx: index + 1,
        ...row
      };
    });

    // 4) Pozovi autoTable sa footerom Page X of Y
    autoTable(doc, {
      columns,
      body,
      startY: 35,
      styles: {
        fontSize: 9,
        cellPadding: 2,
        overflow: 'ellipsize'
      },
      headStyles: {
        fillColor: [52, 73, 94],
        textColor: 255
      },
      didDrawPage: (data) => {
        // page footer: Page X of Y
        const pageCurrent = data.pageNumber;              // ✅

        doc.setFontSize(9);
        const footerText = `Page ${pageCurrent}`;
        const pageWidth = doc.internal.pageSize.getWidth();
        const textWidth = doc.getTextWidth(footerText);
        const x = pageWidth - textWidth - 10;
        const y = doc.internal.pageSize.getHeight() - 5;

        doc.text(footerText, x, y);
      }
    });

    // 5) Naziv fajla
    const safeTitle = (title || 'export').replace(/\s+/g, '_');
    const fileName = `${safeTitle}_${exportDateTime.replace(/[:\s]/g, '-')}.pdf`;

    doc.save(fileName);
  }
}
