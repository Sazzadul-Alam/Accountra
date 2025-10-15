import {Component, EventEmitter, Input, Output, TemplateRef} from '@angular/core';
import {TableDetails} from "../../types/TableDetails";
import {MatDialog} from "@angular/material/dialog";
import {TransactionComponent} from "./transaction/transaction.component";
import {AlertService} from "../../services/alert.service";
import {DebitTransactionComponent} from "./debit-transaction/debit-transaction.component";
import {take} from "rxjs";
import {CommonService} from "../../services/common.service";
import {TransactionsService} from "../../services/transactions.service";

@Component({
  selector: 'app-statement',
  templateUrl: './statement.component.html',
  styleUrls: ['./statement.component.scss', '../../commons/table/table.component.scss']
})
export class StatementComponent {

  tableDetails: TableDetails[] = [
    {name: 'id', value: 'id', isShown: false},
    {name: 'Tran Date', value: 'tran_date', isShown: true},
    {name: 'Tran Type', value: 'tran_type', isShown: true},
    {name: 'Reference No', value: 'reference_no', isShown: true},
    {name: 'Value Date', value: 'value_date', isShown: true},
    {name: 'Debit', value: 'debit', isShown: true, isClickable: true},
    {name: 'Credit', value: 'credit', isShown: true, isClickable: true}
  ]



  list: any[] = [];
  source: string = 'statement';
  // tableDetails: TableDetails[] = [];
  allowEdit:boolean = true;
  onClick: EventEmitter<{ source:string, id:any }> = new EventEmitter<{ source:string, id:any }>();
  banks: {id:number, name:string}[] = [];
  constructor(private dialog: MatDialog,
              private alert: AlertService,
              private commonService: CommonService,
              private transactionsService:TransactionsService
  ) {
  }

  searchParam: string = '';
  offset:number = 0;
  totalData:number = 0;
  filters: any[] = [{}];

  openModal(event: { source: string; id: any }) {

    if (event.source === 'debit') {
      this.dialog.open(DebitTransactionComponent, {
        data: {
          id: event.id,
          source: event.source
        }
      });
    } else if (event.source === 'credit') {
      this.dialog.open(TransactionComponent, {
        data: {
          id: event.id,
          source: event.source
        }
      });
    }
  }

  needToRefresh:boolean = false;
  details: any = {};

  ngOnInit(): void {
    this.alert.loading();
    this.transactionsService.getConfigurations().subscribe(
        (result: any) => {
          this.banks = result['bankConfigurations'] || [];

          this.alert.closeAlert();
        },
        (error: any) => {
          this.alert.showError(error);
        }
    );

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
    if (!this.currentBank.id) {
      this.alert.bankNotSelected('Please select a bank before uploading Excel.');
      return;
    }

    const input = event.target as HTMLInputElement;
    if (input.files && input.files.length > 0) {
      let file = input.files[0];
      this.alert.loading();
      this.commonService.uploadExcel(this.source, file, this.currentBank.id).subscribe(
          () => {
            fileInput.value = '';
            this.alert.closeAlert();
            this.alert.toast('success', 'File uploaded');
            this.getList();
          },
          (error: any) => {
            fileInput.value = '';
            this.alert.showError(error);
          }
      );
    }
  }



  downloadTemplate() {
    let fileName = '';
    switch (this.source){

      case 'statement': fileName = 'Bank Statement.xlsx'; break;
    }
    this.commonService.downloadExcelTemplate(fileName);
  }

  isClicked = false;

  toggleClicked() {
    this.isClicked = !this.isClicked;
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
    } else {
      payload.filters = [];
    }
    if(this.currentBank.id){
      payload.filters.push({ prefix:payload.filters.length ? 'AND' : 'WHERE', key:'bank_id', compare:'=', dataType:'integer', value:this.currentBank.id })

    }
    return payload;
  }


  currentBank: { id?:number, name?:string } = {};
  clickPerformed(source: string, data: any) {
    this.openModal({source:source, id:data.id})


  }

  onBankSelect(bank: { id: number; name: string }) {
    if(this.currentBank.id == bank.id){
      this.currentBank = {}
    } else {
      this.currentBank = bank;
    }
    this.getList(true)

  }
}
