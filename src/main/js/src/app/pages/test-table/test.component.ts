import { HttpClient } from '@angular/common/http';
import { Component } from '@angular/core';
import { SimpleTableComponent } from '../../components/tables/simple-table/simple-table.component';

@Component({
  selector: 'app-test',
  standalone: true,
  imports: [SimpleTableComponent],
  templateUrl: './test.component.html',
  styleUrl: './test.component.scss',
})
export class TestComponent {

  headers = ["id", "username", "fullName", "company", "email"];
  users: any[] = [];

  constructor(private http: HttpClient) { }

  ngOnInit() {
    this.http.get<any[]>('assets/data/usersList.json').subscribe(res => {
      this.users = res;
    });
  }
}
