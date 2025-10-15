import { Injectable } from '@angular/core';
import {HttpClient} from "@angular/common/http";
import {environment} from "../../environments/environment";

@Injectable({
  providedIn: 'root'
})
export class CommonService {

    endpoint = `${environment.baseUrl}/common`

    constructor(private api:HttpClient) { }

    getList(source: string, payload: any) {
      return this.api.post(`${this.endpoint}/${source}/list`, payload)
    }

    findById(source: string, id: any){
        return this.api.post(`${this.endpoint}/${source}/get`, id)
    }

    uploadExcel(source: string, file: File, id: any = null) {
        const formData = new FormData();
        formData.append('file', file);
        id && formData.append('id', id)
        return this.api.post(`${this.endpoint}/${source}/upload-excel`, formData, { responseType:'text' })

    }

    downloadTable(source: string, payload: any) {
        return this.api.post(`${this.endpoint}/${source}/download-table`, payload, {
            responseType: 'blob'
        })

    }

    downloadExcelTemplate(templateFile: string) {
        this.api.get(`../../../assets/excel/${templateFile}`, { responseType:"arraybuffer"} ).subscribe((data)=>{
            const blob = new Blob([data], { type: 'application/octet-stream' });
            const link = document.createElement('a');
            link.href = window.URL.createObjectURL(blob);
            link.download = templateFile;
            link.click();
        })

    }
    update(source: string, payload: any) {
        return this.api.post(`${this.endpoint}/${source}/update`, payload);
    }
}
