import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { AtlOptionsResponse, AtlPayload } from './atl.model';
import { environment } from '../../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class AtlService {

  constructor(private http: HttpClient) { }

  loadOptions(): Observable<AtlOptionsResponse> {
    return this.http.get<AtlOptionsResponse>('assets/data/atl-data.json');
  }

  loadAtlOptions(code: string): Observable<AtlOptionsResponse> {
    return this.http.get<AtlOptionsResponse>(`${environment.apiUrl}/atl/${code}`);
  }

  saveAtl(payload: AtlPayload): Observable<unknown> {
    return this.http.post(`${environment.apiUrl}/atl`, payload);
  }
}
