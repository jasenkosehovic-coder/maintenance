import { Component } from '@angular/core';
import { CrudTableComponent } from '../../components/tables/crud-table/crud-table.component';
import { HttpClient } from '@angular/common/http';
import { CrudActionsConfig, CrudFieldConfig } from '../../components/tables/crud-table/crud-field-config';

@Component({
  selector: 'app-test-crud-table',
  standalone: true,
  imports: [CrudTableComponent],
  templateUrl: './test-crud-table.component.html',
  styleUrl: './test-crud-table.component.scss',
})
export class TestCrudTableComponent {

  headers = ['id', 'username', 'fullName', 'age', 'company', 'email', 'active', 'role', 'created'];
  filter = ['username', 'fullName', 'age', 'company', 'email', 'active', 'role', 'created'];
  users: any[] = [];
  actions: CrudActionsConfig = {
    add: true,
    edit: true,
    delete: true,
    export: true
  };
  columns: CrudFieldConfig[] = [
    {
      key: 'id',
      label: 'ID',
      type: 'number',
      visible: false,              // ID se NE prikazuje u modalu
      readOnly: true,
      generalErrorMessage: 'Invalid ID value.'
    },
    {
      key: 'username',
      label: 'Username',
      type: 'text',
      visible: true,
      required: true,
      readOnly: true,              // ne može se mijenjati
      placeholder: 'Login username',
      requiredMessage: 'Username is required.',
      validationMessage: 'Please provide a username.',
      generalErrorMessage: 'Invalid username.'
    },
    {
      key: 'fullName',
      label: 'Full name',
      type: 'text',
      visible: true,
      required: true,
      placeholder: 'Full name',
      requiredMessage: 'Full name is required.',
      validationMessage: 'Please provide full name.',
      generalErrorMessage: 'Invalid full name.'
    },
    {
      key: 'age',
      label: 'Age',
      type: 'number',
      visible: true,
      required: true,
      min: 18,
      max: 99,
      placeholder: 'Age (18–99)',
      requiredMessage: 'Age is required.',
      minMessage: 'Age must be at least 18.',
      maxMessage: 'Age must be at most 99.',
      validationMessage: 'Please enter a valid age between 18 and 99.',
      generalErrorMessage: 'Invalid age.'
    },
    {
      key: 'company',
      label: 'Company',
      type: 'text',
      visible: true,
      required: true,
      placeholder: 'Company name',
      requiredMessage: 'Company is required.',
      validationMessage: 'Please provide company name.',
      generalErrorMessage: 'Invalid company.'
    },
    {
      key: 'email',
      label: 'E-mail',
      type: 'email',
      visible: true,
      required: false, // nije obavezno
      placeholder: 'Optional email',
      // klasični jednostavni email regex
      pattern: '^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$',
      patternMessage: 'Please enter a valid email address (example@domain.com).',
      validationMessage: 'Invalid email format.',
      generalErrorMessage: 'Invalid e-mail.'
    },
    {
      key: 'active',
      label: 'Active',
      type: 'boolean',
      visible: true,
      required: true,
      placeholder: 'Select status',
      requiredMessage: 'Please select active status.',
      validationMessage: 'Active status is required.',
      generalErrorMessage: 'Invalid active status.'
    },
    {
      key: 'role',
      label: 'Role',
      type: 'select',
      visible: true,
      required: true,
      options: [
        { label: 'Admin', value: 'admin' },
        { label: 'User', value: 'user' },
        { label: 'Camo', value: 'camo' }
      ],
      placeholder: 'Select role',
      requiredMessage: 'Please select role.',
      validationMessage: 'Role is required.',
      generalErrorMessage: 'Invalid role.'
    },
    {
      key: 'created',
      label: 'Created',
      type: 'date',
      visible: true,
      required: true,
      // samo tekstualni hint, realnu vrijednost možeš u TS staviti na new Date()
      placeholder: 'Current date/time (default now)',
      requiredMessage: 'Created date is required.',
      validationMessage: 'Please provide created date.',
      generalErrorMessage: 'Invalid created date.',
      min: '2025-01-01',
      max: '2025-12-31',
      minMessage: 'Date cannot be before 2025-01-01',
      maxMessage: 'Date cannot be after 2025-12-31'
    }
  ];


  constructor(private http: HttpClient) { }

  ngOnInit() {
    this.http.get<any[]>('assets/data/usersList.json').subscribe(res => {
      this.users = res;
    });
  }

  onEdit(row: any) {
    console.log('EDIT', row);
    // otvori modal, formu itd.
  }

  onDelete(row: any) {
    console.log('DELETE ROW', row);
    const prevUsers = [...this.users]; // backup

    // 1. Optimistički update UI-ja
    this.users = this.users.filter(u => u.id !== row.id);

    /*/ 2. API poziv
    this.userService.delete(row.id).subscribe({
      next: () => {
        // sve OK, ne radimo ništa
      },
      error: err => {
        console.error('Delete failed', err);
        // 3. rollback ako ne uspije
        this.users = prevUsers;
      }
    });*/
  }

  onDeleteMany(selected: any[]) {
    console.log('DELETE selected', selected);
    // confirm + API delete
  }

  onSelectionChange(selected: any[]) {
    console.log('SELECTED ROWS', selected);
  }

  onAdd() {
    console.log('ADD ROW');
    // confirm + API delete
  }
}
