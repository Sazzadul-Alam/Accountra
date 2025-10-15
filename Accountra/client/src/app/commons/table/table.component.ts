import { Component, EventEmitter, Input, OnInit, Output } from '@angular/core';
import {CommonService} from "../../services/common.service";
import {AlertService} from "../../services/alert.service";
import {CommonModule} from "@angular/common";
import {MaterialModule} from "../../modules/material.module";
import {FormsModule} from "@angular/forms";
import {FilterComponent} from "../filter/filter.component";
import {TableDetails} from "../../types/TableDetails";

@Component({
    selector: 'app-table',
    standalone:true,
    imports:[CommonModule, MaterialModule, FormsModule, FilterComponent],
    templateUrl: './table.component.html',
    styleUrls: ['./table.component.scss']
})
export class TableComponent implements OnInit {

    @Input() list: any[] = [];
    @Input() source: string = '';
    @Input() tableDetails: TableDetails[] = [];
    @Input() allowEdit:boolean = true;

    @Output() onClick: EventEmitter<{ source:string, id:any }> = new EventEmitter<{ source:string, id:any }>();

    searchParam: string = '';
    offset:number = 0;
    totalData:number = 0;
    filters: any[] = [{}];

    constructor(private commonService:CommonService, private alert:AlertService) { }

    ngOnInit(): void {

        this.getList();

    }

    getList(refresh:boolean = false){
        if(refresh){
            this.offset = 0;
        }
        this.alert.loading();
        this.commonService.getList(this.source, this.getSearchFilter()).subscribe((res:any)=>{
          this.alert.closeAlert();
          this.list = res.content;
          this.totalData = res.totalData;
        }, (err:any)=>{
          this.alert.showError(err);
        })
    }


    onFileSelected(event: Event, fileInput: HTMLInputElement): void {
        const input = event.target as HTMLInputElement;
        if (input.files && input.files.length > 0) {
          let file = input.files[0];
          this.alert.loading();
          this.commonService.uploadExcel(this.source, file).subscribe(
              () => {
                  fileInput.value = ''
                this.alert.closeAlert();
                this.alert.toast('success', 'File uploaded')
                this.getList();
              }, (error:any) => {
                  fileInput.value = ''
                this.alert.showError(error);
              }
          );
        }
    }


    downloadTemplate() {
        let fileName = '';
        switch (this.source){
            case 'sbu': fileName = 'SBU_Setup_Template.xlsx'; break;
            case 'product': fileName = 'Product_Setup_Template.xlsx'; break;
            case 'organization': fileName = 'organization.xlsx'; break;
            case 'cost-head': fileName = 'Head Setup.xlsx'; break;
            case 'resource': fileName = 'Resource Setup.xlsx'; break;
            case 'bank': fileName = 'Bank Accounts.xlsx'; break;
            case 'statement': fileName = 'Bank Statement.xlsx'; break;
        }
        this.commonService.downloadExcelTemplate(fileName);
    }


    generateExcel(event: any) {
        this.alert.loading();
        this.commonService.downloadTable(this.source, this.getSearchFilter()).subscribe(
            (response: Blob) => {
              this.alert.closeAlert();
              this.alert.toast('success', 'File uploaded')
              const blob = new Blob([response], { type: 'application/octet-stream' });
              const url = window.URL.createObjectURL(blob);
              const a = document.createElement('a');
              a.href = url;
              a.download = `${this.source}.xlsx`;
              a.click();
              window.URL.revokeObjectURL(url);
            }, (error:any) => {
              this.alert.showError(error);
            }
        );
    }

    private getSearchFilter() {

        let payload:any = {};
        this.searchParam.trim() && (payload.searchParam = this.searchParam.trim());
        payload.limit = 1000;
        payload.offset = this.offset;
        if(this.filters.length > 1 || this.filters[0].key && this.filters[0].compare && this.filters[0].value){
            payload.filters = this.filters;
        }
        return payload;
    }

    clickPerformed(source: string, data: any) {
        this.onClick.emit({ source:source, id:data.id })
        
    }


}
