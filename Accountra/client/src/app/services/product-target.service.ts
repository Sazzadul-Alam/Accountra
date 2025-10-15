import { Injectable } from '@angular/core';
import {environment} from "../../environments/environment";
import {HttpClient} from "@angular/common/http";
import {Observable} from "rxjs";

@Injectable({
  providedIn: 'root'
})
export class ProductTargetService {
  private endpoint = `${environment.baseUrl}/monthlyTarget`;

  constructor(private api: HttpClient) { }
  saveProductTarget(productTarget: any[]): Observable<any> {
    return this.api.post(`${this.endpoint}/target/product_id/save`, productTarget);
  }

  getTargetData(productId: number): Observable<any>{
    return this.api.get(`${this.endpoint}/getTargetData/${productId}`);
  }
}
