import { Component, EventEmitter, Input, Output } from '@angular/core';
import { CommonModule } from '@angular/common';
import { TableDirective } from '@coreui/angular';
import { FormsModule } from '@angular/forms';
import jsPDF from 'jspdf';
import autoTable from 'jspdf-autotable';
import { brandSet, cilDescription, cilSpreadsheet } from '@coreui/icons';
import { IconDirective, IconSetService } from '@coreui/icons-angular';
import { DateFormatterService } from '../../../shared/date-formatter.service';

@Component({
  selector: 'simple-table',
  standalone: true,
  imports: [CommonModule, TableDirective, FormsModule, IconDirective],
  templateUrl: './simple-table.component.html',
  styleUrls: ['./simple-table.component.scss'],
  providers: [IconSetService]
})
export class SimpleTableComponent {

  @Input() headers: string[] = [];
  @Input() data: any[] = [];
  @Input() exportName: string = 'Table Export';
  @Input() enableExports: boolean = true;
  @Input() headerLabels: Record<string, string> = {};
  @Input() linkColumns: string[] = [];
  @Input() dateColumns: string[] = []; // columns to format as dates
  @Output() rowClick = new EventEmitter<any>();
  pageSize = 5;
  currentPage = 1;
  pageSizeOptions = [5, 10, 20, 50, 100];
  selectedRow: any | null = null;

  sortedColumn: string | null = null;
  sortDirection: 'asc' | 'desc' | null = null;

  constructor(public iconSet: IconSetService, private dateFormatter: DateFormatterService) {
    iconSet.icons = { cilSpreadsheet, cilDescription, ...brandSet };
  }

  get totalPages(): number {
    return Math.max(1, Math.ceil(this.data.length / this.pageSize));
  }

  get sortedData(): any[] {
    if (!this.sortedColumn || !this.sortDirection) {
      return this.data;
    }

    const dir = this.sortDirection === 'asc' ? 1 : -1;
    const col = this.sortedColumn;

    return [...this.data].sort((a, b) => {
      const va = a[col];
      const vb = b[col];

      if (va == null && vb == null) return 0;
      if (va == null) return -1 * dir;
      if (vb == null) return 1 * dir;

      // number comparison if both are numbers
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

  onHeaderClick(headerKey: string): void {
    if (this.sortedColumn === headerKey) {
      // toggle asc -> desc -> reset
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

  trackByRowIndex(index: number): number {
    return index;
  }

  onRowClick(row: any): void {
    this.selectedRow = row;
    this.rowClick.emit(row);
  }

  isSelectedRow(row: any): boolean {
    return this.selectedRow === row;
  }

  getHeaderLabel(key: string): string {
    return this.headerLabels[key] ?? key;
  }

  isLinkColumn(key: string): boolean {
    return this.linkColumns.includes(key);
  }

  isDateColumn(key: string): boolean {
    return this.dateColumns.includes(key);
  }

  formatCellDisplay(key: string, value: any): string {
    if (this.isDateColumn(key)) {
      return this.dateFormatter.formatToDdMmYyyy(value);
    }
    return value;
  }

  onPageSizeChange(value: string): void {
    this.pageSize = Number(value) || 5;
    this.currentPage = 1;
  }

  get paginationPages(): number[] {
    const total = this.totalPages;
    const current = this.currentPage;

    const maxVisible = 10; // max visible pages in pagination

    if (total <= maxVisible) {
      return Array.from({ length: total }, (_, i) => i + 1);
    }

    const pages: number[] = [];

    pages.push(1); // allways first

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

    pages.push(total); // allways last

    return pages;
  }

  hasLeftDots(): boolean {
    return this.paginationPages[1] > 2;
  }

  hasRightDots(): boolean {
    const pages = this.paginationPages;
    return pages[pages.length - 2] < this.totalPages - 1;
  }


  exportPdf(): void {
    // use all data, not only paged
    const rows = this.data;

    if (!rows || rows.length === 0) {
      return;
    }

    const doc = new jsPDF('l', 'mm', 'a4'); // landscape A4

    // 1) header
    const exportDateTime = this.getExportDateTimeString();
    const companyName = sessionStorage.getItem('company') || 'Company';
    const title = this.exportName || 'Table Export';

    doc.setFontSize(12);
    doc.text(`Export: ${title}`, 14, 14);
    if (companyName) {
      doc.text(`Company: ${companyName}`, 14, 21);
    }
    doc.text(`Date: ${exportDateTime}`, 14, 28);

    // 2) prepare columns (exclude id)
    const exportHeaders = this.headers.filter(h => h !== 'id');
    const columns = [
      { header: '#', dataKey: '__idx' },
      ...exportHeaders.map(h => ({ header: this.getHeaderLabel(h), dataKey: h }))
    ];

    // 3) pripare body with row indices
    const body = rows.map((row, index) => {
      return {
        __idx: index + 1,
        ...row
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


  exportFilteredToCsv(): void {
    // 1. use filtered data, not only paged
    const rows = this.data;

    if (!rows || rows.length === 0) {
      console.warn('No filtered data to export.');
      return;
    }

    // 2. Headeri
    const exportHeaders = this.headers;

    // 3. Header row
    const headerLabels = this.headers;

    const csvRows: string[] = [];

    // add header row
    csvRows.push(
      headerLabels
        .map(v => `"${(v ?? '').toString().replace(/"/g, '""')}"`)
        .join(',')
    );

    // 4. data rows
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

  private formatCellValue(key: string, row: any): string {
    const value = row[key];

    return value != null ? String(value) : '';
  }

}
