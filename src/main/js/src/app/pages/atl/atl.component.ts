import { Component, Inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Router } from '@angular/router';
import { ContainerComponent } from '@coreui/angular';
import { SimpleTableComponent } from '../../components/tables/simple-table/simple-table.component';
import { CrudTableComponent } from '../../components/tables/crud-table/crud-table.component';
import { CrudActionsConfig, CrudFieldConfig } from '../../components/tables/crud-table/crud-field-config';
import { AtlPrefillService } from '../../components/atl/atl-prefill.service';

@Component({
  selector: 'app-atl',
  standalone: true,
  imports: [ContainerComponent, SimpleTableComponent, CrudTableComponent],
  templateUrl: './atl.component.html',
})
export class AtlComponent {
  headers = ['id', 'type', 'ATL number', 'date', 'atlDocument', 'note'];
  atlHeaderLabels: Record<string, string> = {
    id: 'id',
    type: 'Type',
    'ATL number': 'ATL number',
    date: 'Date',
    atlDocument: 'Document',
    note: 'Note'
  };
  atlRows: any[] = [];
  atlDetailsRows: any[] = [];
  selectedAtlRow: any | null = null;
  detailsHeaders = [
    'flightNumber',
    'flightType',
    'departure',
    'arrival',
    'takeOff',
    'land',
    'flightTime',
    'addFuelKg',
    'fuelTakeOff',
    'fuelLand',
    'loadCargoKg',
    'loadPassengers',
    'includeCrew',
    'includeOilService',
    'includeDeIcing',
    'includeDefect',
    'includeMel',
    'includeCdl',
    'includeSrm',
    'includeAmm'
  ];
  detailsRows: any[] = [];
  detailsFilter = [...this.detailsHeaders];
  detailsActions: CrudActionsConfig = {
    add: true,
    edit: true,
    delete: true,
    export: true
  };
  detailsFields: CrudFieldConfig[] = [
    {
      key: 'id',
      label: 'id',
      type: 'number',
      visible: false,
      required: true,
      readOnly: true,
      generalErrorMessage: 'Invalid ID value.'
    },
    {
      key: 'flightNumber',
      label: 'Flight Number',
      type: 'text',
      visible: true,
      required: true,
      placeholder: 'Flight number',
      requiredMessage: 'Flight number is required.',
      validationMessage: 'Please provide flight number.',
      generalErrorMessage: 'Invalid flight number.'
    },
    {
      key: 'flightType',
      label: 'Flight Type',
      type: 'text',
      visible: true,
      required: true,
      placeholder: 'Type of flight',
      requiredMessage: 'Type of flight is required.',
      validationMessage: 'Please provide type of flight.',
      generalErrorMessage: 'Invalid flight type.'
    },
    {
      key: 'departure',
      label: 'Departure',
      type: 'text',
      visible: true,
      required: true,
      placeholder: 'Airport code',
      requiredMessage: 'Departure is required.',
      validationMessage: 'Please provide departure code.',
      generalErrorMessage: 'Invalid departure.'
    },
    {
      key: 'arrival',
      label: 'Arrival',
      type: 'text',
      visible: true,
      required: true,
      placeholder: 'Airport code',
      requiredMessage: 'Arrival is required.',
      validationMessage: 'Please provide arrival code.',
      generalErrorMessage: 'Invalid arrival.'
    },
    {
      key: 'takeOff',
      label: 'Take Off',
      type: 'time',
      visible: true,
      required: true,
      placeholder: 'HH:MM',
      requiredMessage: 'Take off time is required.',
      validationMessage: 'Please provide take off time.',
      generalErrorMessage: 'Invalid take off time.'
    },
    {
      key: 'land',
      label: 'Land',
      type: 'time',
      visible: true,
      required: true,
      placeholder: 'HH:MM',
      requiredMessage: 'Land time is required.',
      validationMessage: 'Please provide land time.',
      generalErrorMessage: 'Invalid land time.'
    },
    {
      key: 'flightTime',
      label: 'Flight Time',
      type: 'time',
      visible: true,
      required: true,
      placeholder: 'HH:MM',
      requiredMessage: 'Flight time is required.',
      validationMessage: 'Please provide flight time.',
      generalErrorMessage: 'Invalid flight time.'
    },
    {
      key: 'addFuelKg',
      label: 'Add Fuel',
      type: 'number',
      visible: true,
      required: false,
      min: 0,
      placeholder: 'Add fuel (kg)',
      generalErrorMessage: 'Invalid add fuel value.'
    },
    {
      key: 'fuelTakeOff',
      label: 'Fuel Take Off',
      type: 'number',
      visible: true,
      required: true,
      min: 0,
      placeholder: 'Fuel take off (kg)',
      requiredMessage: 'Fuel take off is required.',
      validationMessage: 'Please provide fuel take off.',
      generalErrorMessage: 'Invalid fuel take off.'
    },
    {
      key: 'fuelLand',
      label: 'Fuel Land',
      type: 'number',
      visible: true,
      required: true,
      min: 0,
      placeholder: 'Fuel land (kg)',
      requiredMessage: 'Fuel land is required.',
      validationMessage: 'Please provide fuel land.',
      generalErrorMessage: 'Invalid fuel land.'
    },
    {
      key: 'loadCargoKg',
      label: 'Cargo',
      type: 'number',
      visible: true,
      required: false,
      min: 0,
      placeholder: 'Load cargo (kg)',
      generalErrorMessage: 'Invalid load cargo value.'
    },
    {
      key: 'loadPassengers',
      label: 'Passen',
      type: 'number',
      visible: true,
      required: false,
      min: 0,
      placeholder: 'Passengers',
      generalErrorMessage: 'Invalid passengers value.'
    },
    {
      key: 'includeCrew',
      label: 'Crew',
      type: 'boolean',
      visible: true,
      required: false
    },
    {
      key: 'includeOilService',
      label: 'Oil',
      type: 'boolean',
      visible: true,
      required: false
    },
    {
      key: 'includeDeIcing',
      label: 'De-Icing',
      type: 'boolean',
      visible: true,
      required: false
    },
    {
      key: 'includeDefect',
      label: 'Defect',
      type: 'boolean',
      visible: true,
      required: false
    },
    {
      key: 'includeMel',
      label: 'MEL',
      type: 'boolean',
      visible: true,
      required: false
    },
    {
      key: 'includeCdl',
      label: 'CDL',
      type: 'boolean',
      visible: true,
      required: false
    },
    {
      key: 'includeSrm',
      label: 'SRM',
      type: 'boolean',
      visible: true,
      required: false
    },
    {
      key: 'includeAmm',
      label: 'AMM',
      type: 'boolean',
      visible: true,
      required: false
    }
  ];

  constructor(
    private http: HttpClient,
    private router: Router,
    @Inject(AtlPrefillService) private atlPrefillService: AtlPrefillService
  ) { }

  ngOnInit() {
    this.http.get<any[]>('assets/data/atlList.json').subscribe(res => {
      this.atlRows = res;
    });
    this.http.get<any[]>('assets/data/atlDetailsList.json').subscribe(res => {
      this.atlDetailsRows = res;
    });
  }

  onAtlRowClick(row: any): void {
    this.selectedAtlRow = row;
    const atlNumber = row?.['ATL number'];
    if (!atlNumber) {
      this.detailsRows = [];
      return;
    }
    this.detailsRows = this.atlDetailsRows.filter(detail => detail.atlNumber === atlNumber);
  }

  onDetailsAdd(): void {
    if (!this.selectedAtlRow) {
      return;
    }

    const type = String(this.selectedAtlRow.type || '').toLowerCase();
    this.atlPrefillService.setPrefill({
      atlNumber: this.selectedAtlRow['ATL number'],
      flightDate: this.selectedAtlRow.date,
      note: this.selectedAtlRow.note,
      maintenanceEntry: type === 'mnt',
      lockFields: true
    });
    this.router.navigate(['/pages/add-atl']);
  }

  onDetailsEdit(row: any): void {
    if (!row?.id) {
      return;
    }

    this.http.get<any[]>('assets/data/atlDetails.json').subscribe(res => {
      const payload = res.find(item => item.id === row.id);
      if (!payload) {
        return;
      }
      const type = String(this.selectedAtlRow?.type || '').toLowerCase();
      this.atlPrefillService.setPrefill({
        payload,
        maintenanceEntry: type === 'mnt',
        lockFields: true
      });
      this.router.navigate(['/pages/add-atl']);
    });
  }
}
