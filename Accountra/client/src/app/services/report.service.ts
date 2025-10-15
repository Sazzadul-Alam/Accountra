import { Injectable } from '@angular/core';
import {environment} from "../../environments/environment";
import {HttpClient} from "@angular/common/http";
import {Observable} from "rxjs";

@Injectable({
  providedIn: 'root'
})
export class ReportService {
  private endpoint = `${environment.baseUrl}/report`;
  constructor(private api: HttpClient) { }

  getSbuNames(): Observable<any> {
    return this.api.get(`${this.endpoint}/getReport`);
  }
  getConfigurations(): Observable<any> {
    return this.api.get(`${this.endpoint}/configurations`);
  }
  downloadTable(source: string, payload: any) {
    return this.api.post(`${this.endpoint}/${source}/download-table`, payload, {
      responseType: 'blob'
    })
  }
  getConfig(source: string): Observable<{ id: number, name: string }[]> {
    return this.api.get<{ id: number, name: string }[]>(`${this.endpoint}/config?source=${source}`);
  }

}
