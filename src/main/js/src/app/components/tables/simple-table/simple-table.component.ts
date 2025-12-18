import { Component, Input } from '@angular/core';
import { CommonModule } from '@angular/common';
import { TableDirective } from '@coreui/angular';
import { FormsModule } from '@angular/forms';
import jsPDF from 'jspdf';
import autoTable from 'jspdf-autotable';
import { brandSet, cilDescription, cilSpreadsheet } from '@coreui/icons';
import { IconDirective, IconSetService } from '@coreui/icons-angular';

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
  pageSize = 5;
  currentPage = 1;
  pageSizeOptions = [5, 10, 20, 50, 100];

  sortedColumn: string | null = null;
  sortDirection: 'asc' | 'desc' | null = null;

  constructor(public iconSet: IconSetService) {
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

      // brojčano vs tekstualno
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

  onPageSizeChange(value: string): void {
    this.pageSize = Number(value) || 5;
    this.currentPage = 1;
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


  exportPdf(): void {
    // koristi trenutno FILTRIRANE podatke (bez paginacije, sve stranice)
    const rows = this.data;   // ako želiš i sort, možeš this.sortedData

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
    // 1. Uzmemo trenutno filtrirane podatke (svi redovi koji prolaze filter)
    const rows = this.data;

    if (!rows || rows.length === 0) {
      // nema ništa za eksportovati, možeš tu baciti toastr ili alert
      console.warn('No filtered data to export.');
      return;
    }

    // 2. Headeri (ključevi) → ako želiš da ne exporta npr. 'id', možeš to filtrirati
    const exportHeaders = this.headers;

    // 3. Header row (labeli)
    const headerLabels = this.headers;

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

  private formatCellValue(key: string, row: any): string {
    const value = row[key];

    return value != null ? String(value) : '';
  }

}
