import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class DateFormatterService {

  /**
   * Formats a date string or Date object to dd-mm-yyyy format
   * @param date - Date string or Date object
   * @returns Formatted date string in dd-mm-yyyy format, or original value if not a date
   */
  formatToDdMmYyyy(date: any): string {
    if (!date) {
      return date;
    }

    try {
      // If it's a string, parse it first
      if (typeof date === 'string') {
        // Handle ISO format (YYYY-MM-DD or ISO timestamp)
        const parsed = new Date(date);
        if (isNaN(parsed.getTime())) {
          return date; // Return original if parsing fails
        }
        return this.formatDate(parsed);
      }

      // If it's a Date object
      if (date instanceof Date) {
        return this.formatDate(date);
      }

      // Return original value if not a date
      return date;
    } catch {
      return date;
    }
  }

  private formatDate(date: Date): string {
    const year = date.getFullYear();
    const month = this.pad(date.getMonth() + 1);
    const day = this.pad(date.getDate());
    return `${day}-${month}-${year}`;
  }

  private pad(num: number): string {
    return String(num).padStart(2, '0');
  }
}
