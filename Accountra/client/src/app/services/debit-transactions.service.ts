import { Injectable } from '@angular/core';
import {environment} from "../../environments/environment";
import {HttpClient} from "@angular/common/http";
import {Observable} from "rxjs";

@Injectable({
  providedIn: 'root'
})
export class DebitTransactionsService {
  private endpoint = `${environment.baseUrl}/debitTransactions`;
  constructor(private api: HttpClient) { }
  getDebit(statementId: number): Observable<any> {
    return this.api.get(`${this.endpoint}/getDebit/${statementId}`);
  }
  saveTransactions(transactionDetails: any[]): Observable<any> {
    return this.api.post(`${this.endpoint}/debit/statementId/save`, transactionDetails);
  }
  getDebitData(statementId: number): Observable<any>{
    return this.api.get(`${this.endpoint}/getDebitData/${statementId}`);
  }
}
