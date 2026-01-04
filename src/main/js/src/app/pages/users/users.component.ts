import { Component } from '@angular/core';
import { CrudTableComponent } from '../../components/tables/crud-table/crud-table.component';
import { CrudActionsConfig, CrudFieldConfig } from '../../components/tables/crud-table/crud-field-config';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../../environments/environment';

interface CompanyOptionResponse {
  id: number;
  name: string;
}

interface RoleOptionResponse {
  id: number;
  name: string;
}

interface UserResponse {
  userName: string;
  firstName: string;
  lastName: string;
  company: number | null;
  oib: string;
  mail: string;
  roles: number[];
  licenceDate: string | null;
  active: boolean;
}

interface UserRequest {
  userName: string;
  password: string;
  firstName: string;
  lastName: string;
  companyId: number | null;
  oib: string;
  mail: string;
  roleIds: number[];
  licenceDate: string | null;
  active: boolean;
}

@Component({
  selector: 'app-users',
  standalone: true,
  imports: [
    CrudTableComponent
  ],
  templateUrl: './users.component.html',
  styleUrl: './users.component.scss',
})
export class UsersComponent {
  headers = [
    'userName',
    'firstName',
    'lastName',
    'company',
    'oib',
    'mail',
    'roles',
    'licenceDate',
    'active'
  ];

  filter = [
    'userName',
    'firstName',
    'lastName',
    'company',
    'oib',
    'mail',
    'roles',
    'licenceDate',
    'active'
  ];

  users: any[] = [];

  actions: CrudActionsConfig = {
    add: true,
    edit: true,
    delete: true,
    export: true
  };

  fields: CrudFieldConfig[] = [
    {
      key: 'userName',
      label: 'User Name',
      type: 'text',
      visible: true,
      required: true,
      readOnly: true,
      placeholder: 'User name',
      requiredMessage: 'User name is required.'
    },
    {
      key: 'password',
      label: 'Password',
      type: 'text',
      visible: true,
      required: false,
      placeholder: 'Password',
      requiredMessage: 'Password is required.'
    },
    {
      key: 'firstName',
      label: 'First Name',
      type: 'text',
      visible: true,
      required: true,
      placeholder: 'First name',
      requiredMessage: 'First name is required.'
    },
    {
      key: 'lastName',
      label: 'Last Name',
      type: 'text',
      visible: true,
      required: true,
      placeholder: 'Last name',
      requiredMessage: 'Last name is required.'
    },
    {
      key: 'company',
      label: 'Company',
      type: 'select',
      visible: true,
      options: [],
      placeholder: 'Select company'
    },
    {
      key: 'oib',
      label: 'OIB',
      type: 'text',
      visible: true,
      required: true,
      placeholder: 'OIB',
      requiredMessage: 'OIB is required.'
    },
    {
      key: 'mail',
      label: 'Mail',
      type: 'email',
      visible: true,
      required: true,
      placeholder: 'name@company.com',
      requiredMessage: 'Mail is required.'
    },
    {
      key: 'roles',
      label: 'Roles',
      type: 'multiselect',
      visible: true,
      required: true,
      options: [],
      placeholder: 'Select roles',
      requiredMessage: 'Roles are required.'
    },
    {
      key: 'licenceDate',
      label: 'Licence Date',
      type: 'date',
      visible: true,
      placeholder: 'YYYY-MM-DD',
      requiredMessage: 'Licence date is required.',
      min: '2026-01-01',
      max: '2030-12-31',
      minMessage: 'Date cannot be before 2026-01-01',
      maxMessage: 'Date cannot be after 2030-12-31'
    },
    {
      key: 'active',
      label: 'Active',
      type: 'boolean',
      visible: true,
      defaultValue: true
    }
  ];

  constructor(private http: HttpClient) { }

  ngOnInit() {
    this.http.get<CompanyOptionResponse[]>(`${environment.apiUrl}/companies`).subscribe(res => {
      const options = res.map(company => ({
        label: company.name,
        value: company.id
      }));
      const companyField = this.fields.find(field => field.key === 'company');
      if (companyField) {
        companyField.options = options;
      }
    });

    this.http.get<RoleOptionResponse[]>(`${environment.apiUrl}/roles`).subscribe(res => {
      const options = res.map(role => ({
        label: role.name,
        value: role.id
      }));
      const rolesField = this.fields.find(field => field.key === 'roles');
      if (rolesField) {
        rolesField.options = options;
      }
    });

    this.loadUsers();
  }

  loadUsers() {
    this.http.get<UserResponse[]>(`${environment.apiUrl}/users`).subscribe(res => {
      this.users = res.map(user => ({
        ...user,
        password: ''
      }));
    });
  }

  onAdd(row: any) {
    const payload = this.toRequest(row);
    this.http.post<UserResponse>(`${environment.apiUrl}/users`, payload).subscribe({
      next: () => this.loadUsers()
    });
  }

  onEdit(row: any) {
    const payload = this.toRequest(row);
    this.http.put<UserResponse>(`${environment.apiUrl}/users/${row.userName}`, payload).subscribe({
      next: () => this.loadUsers()
    });
  }

  onDelete(row: any) {
    this.http.delete(`${environment.apiUrl}/users/${row.userName}`).subscribe({
      next: () => this.loadUsers()
    });
  }

  onDeleteMany(rows: any[]) {
    if (!rows || rows.length === 0) {
      return;
    }
    const userNames = rows
      .map(row => row.userName)
      .filter((name: string) => !!name);
    if (userNames.length === 0) {
      return;
    }
    this.http.post(`${environment.apiUrl}/users/delete-many`, userNames).subscribe({
      next: () => this.loadUsers()
    });
  }

  private toRequest(row: any): UserRequest {
    return {
      userName: row.userName,
      password: row.password,
      firstName: row.firstName,
      lastName: row.lastName,
      companyId: row.company ?? null,
      oib: row.oib,
      mail: row.mail,
      roleIds: Array.isArray(row.roles) ? row.roles : [],
      licenceDate: row.licenceDate || null,
      active: !!row.active
    };
  }

}
