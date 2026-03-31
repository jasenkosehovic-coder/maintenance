import { CommonModule } from '@angular/common';
import { Component, EventEmitter, Input, Output, AfterViewInit, ViewChildren, QueryList, ElementRef } from '@angular/core';
import { FormsModule, NgForm, NgModel } from '@angular/forms';
import {
  ButtonCloseDirective, ButtonDirective, ModalBodyComponent, ModalComponent,
  ModalFooterComponent, ModalHeaderComponent, ModalTitleDirective, TableDirective, TooltipDirective
} from '@coreui/angular';
import { brandSet, cilCalendar, cilDescription, cilFilterX, cilLibraryAdd, cilList, cilPen, cilSpreadsheet, cilTrash } from '@coreui/icons';
import { IconDirective, IconSetService } from '@coreui/icons-angular';
import { CrudActionsConfig, CrudFieldConfig, CrudFieldOption, CrudFieldType } from './crud-field-config';
import jsPDF from 'jspdf';
import autoTable from 'jspdf-autotable';
import { NgSelectModule } from '@ng-select/ng-select';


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
    TooltipDirective,
    NgSelectModule
  ],
  templateUrl: './crud-table.component.html',
  styleUrls: ['./crud-table.component.scss'],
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
  @Input() externalAdd = false;
  @Input() externalEdit = false;
  @Input() externalSave = false;
  @Input() externalDelete = false;
  @Input() rowStyleClass: ((row: any) => any) | null = null;

  /** spinner & disable request-a */
  @Input() saving = false;

  /** CRUD eventovi (za buduće API pozive / optimistic update) */
  @Output() selectionChange = new EventEmitter<any[]>();
  @Output() add = new EventEmitter<any>();
  @Output() addClick = new EventEmitter<void>();
  @Output() editClick = new EventEmitter<any>();
  @Output() edit = new EventEmitter<any>();
  @Output() delete = new EventEmitter<any>();
  @Output() deleteMany = new EventEmitter<any[]>();
  @Output() navigate = new EventEmitter<any>();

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
  isSubmitting = false; // spinner & disable

  @ViewChildren('crudFieldInput') crudFieldInputs!: QueryList<ElementRef<HTMLElement>>;
  private dateFilters: Record<string, { from?: string; to?: string }> = {};

  constructor(public iconSet: IconSetService) {
    iconSet.icons = { cilLibraryAdd, cilTrash, cilPen, cilCalendar, cilFilterX, cilSpreadsheet, cilDescription, cilList, ...brandSet };
  }

  private normalizeToArray(value: any): any[] {
    if (Array.isArray(value)) return value;
    if (value === null || value === undefined || value === '') return [];
    if (typeof value === 'string') {
      return value
        .split(',')
        .map(v => v.trim())
        .filter(v => v.length > 0);
    }
    return [value];
  }

  private formatMultiSelectValue(field: CrudFieldConfig | undefined, value: any): string {
    const values = this.normalizeToArray(value);
    if (values.length === 0) return '';
    const options = field?.options || [];
    const labels = values.map(v => {
      const opt = options.find(o => o.value === v);
      return opt ? opt.label : String(v);
    });
    return labels.join(', ');
  }

  private pad(v: number): string {
    return v < 10 ? '0' + v : '' + v;
  }

  private toInputTime(value: string | null | undefined): string | null {
    if (!value) return null;

    const s = String(value).trim();

    if (/^\d{2}:\d{2}$/.test(s)) {
      return s;
    }

    // HH:mm:ss -> HH:mm
    if (/^\d{2}:\d{2}:\d{2}$/.test(s)) {
      return s.substring(0, 5);
    }

    // ISO string -> extract HH:mm
    const tIdx = s.indexOf('T');
    if (tIdx >= 0 && s.length >= tIdx + 6) {
      const maybe = s.substring(tIdx + 1, tIdx + 6);
      if (/^\d{2}:\d{2}$/.test(maybe)) {
        return maybe;
      }
    }

    // H:mm -> pad hour
    if (/^\d{1,2}:\d{2}$/.test(s)) {
      const [hh, mi] = s.split(':');
      const hhn = Number(hh);
      if (!Number.isNaN(hhn)) {
        return `${this.pad(hhn)}:${mi}`;
      }
    }

    return null;
  }

  private fromInputTime(value: string | null | undefined): string | null {
    if (!value) return null;
    return this.toInputTime(value);
  }

  private parseTimeToMinutes(value: string | null | undefined): number | null {
    if (!value) return null;

    const s = String(value).trim();
    const hhmm = this.toInputTime(s);
    if (!hhmm) return null;

    const m = /^([01]\d|2[0-3]):([0-5]\d)$/.exec(hhmm);
    if (!m) return null;

    const hh = Number(m[1]);
    const mi = Number(m[2]);
    return hh * 60 + mi;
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
    // fokus modal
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

  onRowClick(row: any, event: Event): void {
    const target = event.target as HTMLElement;
    if (target.closest('button') || target.closest('input') || target.closest('a') || target.closest('svg')) {
      return;
    }
    if (this.selectedSet.has(row)) {
      this.selectedSet.delete(row);
    } else {
      this.selectedSet.add(row);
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
      if (!this.externalDelete) {
        // local deletion
        this.data = this.data.filter(d => d !== this.itemToDelete);
      }
      this.delete.emit(this.itemToDelete);
    }

    if (this.deleteMode === 'multiple') {
      const toDelete = Array.from(this.selectedSet);
      if (!this.externalDelete) {
        this.data = this.data.filter(d => !this.selectedSet.has(d));
      }
      this.deleteMany.emit(toDelete);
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
    if (this.externalAdd) {
      this.addClick.emit();
      return;
    }
    this.editMode = 'add';
    this.editModel = {};

    this.fields.forEach(f => {
      const hasDefault = f.defaultValue !== undefined;
      if (hasDefault) {
        if (f.type === 'date') this.editModel[f.key] = this.toInputDate(f.defaultValue);
        else if (f.type === 'time') this.editModel[f.key] = this.toInputTime(f.defaultValue) || '';
        else if (f.type === 'multiselect') this.editModel[f.key] = this.normalizeToArray(f.defaultValue);
        else this.editModel[f.key] = f.defaultValue;
        return;
      }

      if (f.type === 'boolean') this.editModel[f.key] = false;
      else if (f.type === 'date') this.editModel[f.key] = this.toInputDate(null);
      else if (f.type === 'time') this.editModel[f.key] = this.toInputTime(null) || '';
      else if (f.type === 'multiselect') this.editModel[f.key] = [];
      else this.editModel[f.key] = '';
    });

    this.editModalVisible = true;
    this.focusFirstField();
  }

  onEditClick(row: any): void {
    if (this.externalEdit) {
      this.editClick.emit(row);
      return;
    }
    this.editMode = 'edit';
    this.editModel = { ...row };

    this.fields
      .filter(f => f.type === 'date')
      .forEach(f => {
        this.editModel[f.key] = this.toInputDate(this.editModel[f.key]);
      });

    this.fields
      .filter(f => f.type === 'time')
      .forEach(f => {
        this.editModel[f.key] = this.toInputTime(this.editModel[f.key]) || '';
      });

    this.fields
      .filter(f => f.type === 'multiselect')
      .forEach(f => {
        this.editModel[f.key] = this.normalizeToArray(this.editModel[f.key]);
      });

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

    // pripare payload
    const payload = { ...this.editModel };

    this.fields
      .filter(f => f.type === 'date')
      .forEach(f => {
        payload[f.key] = this.fromInputDate(payload[f.key]);
      });

    this.fields
      .filter(f => f.type === 'time')
      .forEach(f => {
        payload[f.key] = this.fromInputTime(payload[f.key]);
      });

    // APT call (optimistic update + EventEmitter)
    if (this.editMode === 'add') {
      if (!this.externalSave) {
        this.data = [...this.data, payload];
      }
      this.add.emit(payload);
    } else if (this.editMode === 'edit' && this.editingIndex !== null) {
      if (!this.externalSave) {
        const updated = [...this.data];
        updated[this.editingIndex] = payload;
        this.data = updated;
      }
      this.edit.emit(payload);
    }

    this.isSubmitting = false;
    this.editModalVisible = false;
    this.editMode = null;
    this.editingIndex = null;
  }

  // --------------------- VALIDATION AND MESSAGES ---------------------
  private toInputDate(value: string | null | undefined): string | null {
    if (!value) return null;

    if (Array.isArray(value) && value.length >= 3) {
      const yyyy = Number(value[0]);
      const mm = Number(value[1]);
      const dd = Number(value[2]);
      if (!Number.isNaN(yyyy) && !Number.isNaN(mm) && !Number.isNaN(dd)) {
        return `${yyyy}-${this.pad(mm)}-${this.pad(dd)}`;
      }
    }

    // DD.MM.YYYY -> konverzija u YYYY-MM-DD
    if (/^\d{2}\.\d{2}\.\d{4}$/.test(value)) {
      const [dd, mm, yyyy] = value.split('.');
      return `${yyyy}-${mm}-${dd}`;
    }

    // ISO (2025-12-08T12:34:56Z) -> datum
    if (value.includes('T')) {
      return value.substring(0, 10);
    }
    return value;
  }


  private fromInputDate(value: string | null | undefined): string | null {
    if (!value) return null;
    return value;
  }

  /**
   * Format date value for display in table cells (dd-mm-yyyy format)
   */
  private formatDateForDisplay(value: any): string {
    if (!value) return '';

    try {
      // Handle array format [yyyy, mm, dd]
      if (Array.isArray(value) && value.length >= 3) {
        const yyyy = Number(value[0]);
        const mm = Number(value[1]);
        const dd = Number(value[2]);
        if (!Number.isNaN(yyyy) && !Number.isNaN(mm) && !Number.isNaN(dd)) {
          return `${this.pad(dd)}-${this.pad(mm)}-${yyyy}`;
        }
      }

      // Handle DD.MM.YYYY format
      if (/^\d{2}\.\d{2}\.\d{4}$/.test(value)) {
        return value.replace(/\./g, '-');
      }

      // Handle YYYY-MM-DD format (from input or ISO)
      if (/^\d{4}-\d{2}-\d{2}/.test(value)) {
        const [yyyy, mm, dd] = value.substring(0, 10).split('-');
        return `${dd}-${mm}-${yyyy}`;
      }

      // Handle ISO timestamp (2025-12-08T12:34:56Z)
      if (value.includes('T')) {
        const [yyyy, mm, dd] = value.substring(0, 10).split('-');
        return `${dd}-${mm}-${yyyy}`;
      }

      return String(value);
    } catch {
      return String(value);
    }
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
      case 'time':
        return 'Please enter a valid time (hh:mm).';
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

    // ---------- custom min/max ----------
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

    // ---------- date: custom min/max ----------
    if (f.type === 'date') {
      delete errors['min'];
      delete errors['max'];

      const toDate = (v: string | number | null | undefined): Date | null => {
        if (v === null || v === undefined || v === '') return null;

        const s = String(v).trim();

        if (/^\d{4}-\d{2}-\d{2}$/.test(s)) {
          const [yyyy, mm, dd] = s.split('-');
          return new Date(Number(yyyy), Number(mm) - 1, Number(dd));
        }
        if (/^\d{4}-\d{2}-\d{2}T/.test(s)) {
          const iso = s.substring(0, 10);
          const [yyyy, mm, dd] = iso.split('-');
          return new Date(Number(yyyy), Number(mm) - 1, Number(dd));
        }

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

    // ---------- time: HH:mm custom validation + min/max ----------
    if (f.type === 'time') {
      delete errors['min'];
      delete errors['max'];
      delete errors['pattern'];

      const v = value !== null && value !== undefined ? String(value).trim() : '';
      if (v) {
        const normalized = this.toInputTime(v);
        if (!normalized || !/^([01]\d|2[0-3]):([0-5]\d)$/.test(normalized)) {
          errors['pattern'] = true;
        } else {
          const minutes = this.parseTimeToMinutes(normalized);
          const minMinutes = typeof f.min === 'string' ? this.parseTimeToMinutes(String(f.min)) : null;
          const maxMinutes = typeof f.max === 'string' ? this.parseTimeToMinutes(String(f.max)) : null;

          if (minutes !== null) {
            if (minMinutes !== null && minutes < minMinutes) {
              errors['min'] = { min: f.min, actual: value };
            }
            if (maxMinutes !== null && minutes > maxMinutes) {
              errors['max'] = { max: f.max, actual: value };
            }
          }
        }
      }
    }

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

    if (f.type === 'date') {
      const v = String(f.min);
      if (v.length >= 10) {
        return v.substring(0, 10); // yyyy-MM-dd
      }
      return v;
    }

    if (f.type === 'time') {
      const v = String(f.min);
      return this.toInputTime(v) || v.substring(0, 5);
    }

    // for number/email/text => string, HTML min/max string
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

    if (f.type === 'time') {
      const v = String(f.max);
      return this.toInputTime(v) || v.substring(0, 5);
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

  getFilterPlaceholder(col: string): string {
    const field = this.getFieldConfig(col);
    const base = field?.placeholder || this.getHeaderLabel(col) || col;
    return `Filter ${base}`;
  }

  onBooleanFilterChange(col: string, value: 'all' | 'true' | 'false'): void {
    if (value === 'all') {
      delete this.filters[col];
    } else {
      this.filters[col] = value;
    }
    this.onFilterChange();
  }

  onSelectFilterChange(col: string, value: any): void {
    if (value === null || value === undefined || value === '') {
      delete this.filters[col];
    } else {
      this.filters[col] = value;
    }
    this.onFilterChange();
  }

  onMultiSelectFilterChange(col: string, value: any): void {
    const values = this.normalizeToArray(value);
    if (values.length === 0) {
      delete this.filters[col];
    } else {
      this.filters[col] = values;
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
      // TIME -> contains (HH:mm)
      if (type === 'time') {
        const term = String(rawFilter ?? '').trim().toLowerCase();
        if (!term) continue;

        const normalizedTerm = (this.toInputTime(term) || term).toLowerCase();

        result = result.filter(row => {
          const cell = row[col];
          const normalizedCell = (this.toInputTime(cell) || (cell != null ? String(cell) : '')).toLowerCase();
          return normalizedCell.includes(normalizedTerm);
        });
        continue;
      }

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

      if (type === 'multiselect') {
        const filterValues = this.normalizeToArray(rawFilter);
        if (filterValues.length === 0) continue;

        result = result.filter(row => {
          const rowValues = this.normalizeToArray(row[col]);
          return filterValues.some(v => rowValues.includes(v));
        });
        continue;
      }

      if (type === 'date') {
        const filterObj = rawFilter as { from?: string; to?: string };
        if (!filterObj || (!filterObj.from && !filterObj.to)) continue;

        const from = filterObj.from;
        const to = filterObj.to;

        result = result.filter(row => {
          const val = row[col];
          if (!val) return false;

          const rowDate = this.toInputDate(val);
          if (!rowDate) return false;

          if (from && rowDate < from) return false;
          if (to && rowDate > to) return false;

          return true;
        });
        continue;
      }

      const term = String(rawFilter ?? '').trim().toLowerCase();
      if (!term) continue;
      result = result.filter(row => {
        const cell = row[col];
        return cell != null && String(cell).toLowerCase().includes(term);
      });
    }

    // 2. date frop–to filteri
    for (const [col, range] of Object.entries(this.dateFilters)) {
      if (!range.from && !range.to) continue;

      result = result.filter(row => {
        const raw = row[col];

        if (!raw) return false;

        const normalized = this.toInputDate(raw);
        if (!normalized) return false;
        const val = normalized.substring(0, 10);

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

  // back date filter object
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

  // open date picker
  openDatePicker(input: HTMLInputElement): void {
    if ((input as any).showPicker) {
      (input as any).showPicker();
    } else {
      input.focus();
      input.click();
    }
  }

  clearAllFilters(): void {
    // reset text/number/email/select
    this.filters = {};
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
      case 'time':
        return 'col-time';
      case 'boolean':
        return 'col-boolean';
      case 'email':
        return 'col-email';
      case 'select':
        return 'col-select';
      case 'multiselect':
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

    const maxVisible = 10;

    if (total <= maxVisible) {
      return Array.from({ length: total }, (_, i) => i + 1);
    }

    const pages: number[] = [];

    pages.push(1);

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

    pages.push(total);

    return pages;
  }

  hasLeftDots(): boolean {
    return this.paginationPages[1] > 2;
  }

  hasRightDots(): boolean {
    const pages = this.paginationPages;
    return pages[pages.length - 2] < this.totalPages - 1;
  }

  getHeaderLabel(key: string): string {
    const field = this.fields.find(f => f.key === key);
    return field?.label || key;
  }

  formatCellValue(key: string, row: any): string {
    const field = this.fields.find(f => f.key === key);
    const value = row[key];

    if (field?.type === 'boolean') {
      return value ? 'Yes' : 'No';
    }

    if (field?.type === 'date') {
      return this.formatDateForDisplay(value);
    }

    if (field?.type === 'time') {
      return this.toInputTime(value) || (value || '');
    }

    if (field?.type === 'multiselect') {
      return this.formatMultiSelectValue(field, value);
    }

    if (field?.type === 'select') {
      const opt = field.options?.find(o => o.value === value);
      return opt ? opt.label : (value != null ? String(value) : '');
    }

    return value != null ? String(value) : '';
  }

  exportFilteredToCsv(): void {
    // 1. filtered data
    const rows = this.filteredData;

    if (!rows || rows.length === 0) {
      console.warn('No filtered data to export.');
      return;
    }

    // 2. Header keys
    const exportHeaders = this.headers;

    // 3. Header row (labels)
    const headerLabels = exportHeaders.map(h => this.getHeaderLabel(h));

    const csvRows: string[] = [];

    // add header row
    csvRows.push(
      headerLabels
        .map(v => `"${(v ?? '').toString().replace(/"/g, '""')}"`)
        .join(',')
    );

    // 4. Data rows
    for (const row of rows) {
      const values = exportHeaders.map(h => {
        const cell = this.formatCellValue(h, row);
        return `"${cell.replace(/"/g, '""')}"`;
      });

      csvRows.push(values.join(','));
    }

    // 5. create blob and trigger download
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
    // filtered data
    const rows = this.filteredData;

    if (!rows || rows.length === 0) {
      return;
    }

    const doc = new jsPDF('l', 'mm', 'a4'); // landscape A4

    // 1) Pripare header
    const exportDateTime = this.getExportDateTimeString();
    const companyName = sessionStorage.getItem('companyName') || '';
    const title = this.exportName || 'Table Export';

    doc.setFontSize(12);
    doc.text(`Export: ${title}`, 14, 14);
    if (companyName) {
      doc.text(`Company: ${companyName}`, 14, 21);
    }
    doc.text(`Date: ${exportDateTime}`, 14, 28);

    // 2) Pripare columns (exclude id)
    const exportHeaders = this.headers.filter(h => h !== 'id');
    const columns = [
      { header: '#', dataKey: '__idx' },
      ...exportHeaders.map(h => ({ header: this.getHeaderLabel(h), dataKey: h }))
    ];

    // 3) Pripare body
    const body = rows.map((row, index) => {
      const filteredRow: Record<string, any> = {};
      exportHeaders.forEach(h => {
        filteredRow[h] = this.formatCellValue(h, row);
      });
      return {
        __idx: index + 1,
        ...filteredRow
      };
    });

    // 4) footer Page X of Y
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
        const pageCurrent = data.pageNumber;

        doc.setFontSize(9);
        const footerText = `Page ${pageCurrent}`;
        const pageWidth = doc.internal.pageSize.getWidth();
        const textWidth = doc.getTextWidth(footerText);
        const x = pageWidth - textWidth - 10;
        const y = doc.internal.pageSize.getHeight() - 5;

        doc.text(footerText, x, y);
      }
    });

    // 5) name file and save
    const safeTitle = (title || 'export').replace(/\s+/g, '_');
    const fileName = `${safeTitle}_${exportDateTime.replace(/[:\s]/g, '-')}.pdf`;

    doc.save(fileName);
  }
}
