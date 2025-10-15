import { Injectable } from '@angular/core';
import { HttpClient } from "@angular/common/http";
import { environment } from "../../environments/environment";
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class TransactionsService {

  private endpoint = `${environment.baseUrl}/transactions`;

  constructor(private api: HttpClient) { }

  getConfigurations(): Observable<any> {
    return this.api.get(`${this.endpoint}/configurations`);
  }

  saveTransactions(transactionDetails: any[]): Observable<any> {
    return this.api.post(`${this.endpoint}/debit/statementId/save`, transactionDetails);
  }
  savePercentage(percentageDetails: any[]): Observable<any> {
    return this.api.post(`${this.endpoint}/percentage/sbu_id/save`, percentageDetails);
  }
  getCredit(statementId: number): Observable<any> {
    return this.api.get(`${this.endpoint}/getCredit/${statementId}`);
  }
  getCreditData(statementId: number): Observable<any>{
    return this.api.get(`${this.endpoint}/getCreditData/${statementId}`);
  }
  getPercentageData(sbuId: number): Observable<any>{
    return this.api.get(`${this.endpoint}/getPercentageData/${sbuId}`);
  }

}
