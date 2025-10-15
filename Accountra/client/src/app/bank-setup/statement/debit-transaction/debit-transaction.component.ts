import {Component, Inject, OnInit} from '@angular/core';
import {AlertService} from "../../../services/alert.service";
import {MAT_DIALOG_DATA, MatDialog, MatDialogRef} from "@angular/material/dialog";
import {DebitTransactionsService} from "../../../services/debit-transactions.service";
import {ReportService} from "../../../services/report.service";

@Component({
  selector: 'app-debit-transaction',
  templateUrl: './debit-transaction.component.html',
  styleUrls: ['./debit-transaction.component.scss']
})
export class DebitTransactionComponent implements OnInit {
  debitTransactionDetails: any[] =[];
  heads: {id:number, name:string}[] = [];
  products: {id:number, name:string}[] = [];
  sbuList: {id:number, name:string}[] = [];
  statementId: any;
  totalAmount: number =0;
  constructor(private alert: AlertService,
              private reportService:ReportService,
              private debitTransactionsService :DebitTransactionsService,
              private dialog:MatDialog,
              @Inject(MAT_DIALOG_DATA) private data: { id: number; source: string; debit?: number;  },
              private dialogRef: MatDialogRef<DebitTransactionComponent>
  ) {

    if (data && data.id) {
      this.statementId = data.id;
      this.totalAmount = +data.source;

    } }

  ngOnInit(): void {
    this.alert.loading();
    this.reportService.getConfigurations().subscribe(
        (result: any) => {
          this.sbuList = result['sbuConfigurations'] || [];
          this.products = result['productConfigurations'] || [];
          this.heads = result['headConfigurations'] || [];
          this.alert.closeAlert();
        },
        (error: any) => {
          this.alert.showError(error);
        }
    );
    if (this.data && this.data.debit) {
      this.totalAmount = this.data.debit;
    }else {
      this.getDredit();
    }
    this.debitTransactionsService.getDebitData(this.statementId).subscribe(
        (result: any) => {
          this.debitTransactionDetails = result.map((detail:any) => ({
            id:detail.id,
            statement_id: this.statementId,
            sbu_id: detail.sbu_id,
            product_id: detail.sub_sbu,
            expense_type: detail.expense_type,
            head_id: detail.expense_head,
            description: detail.description
          }));
          this.alert.closeAlert();
        },
        (error: any) => {
          this.alert.showError(error);
        }
    );
  }
  close() {
    this.dialogRef.close();
  }
  Delete() {
    if (this.debitTransactionDetails.length > 0) {
      this.debitTransactionDetails.pop();
    } else {
      this.alert.showError('No transaction details to delete.');
    }
  }
  private getDredit() {
    this.debitTransactionsService.getDebit(this.statementId).subscribe(
        (result: any) => {
          this.totalAmount = result.debit;
          console.log(this.totalAmount)
        },
        (error: any) => {
          console.error('Error getting credit:', error);
          this.alert.showError('Error getting credit. Please try again later.');
        }
    )
  }
  saveDebitTransactions() {
    if (this.debitTransactionDetails.length === 0) {
      this.alert.showError('Please add transaction details before saving.');
      return;
    }
    const transactionsToSave = this.debitTransactionDetails.map(detail => ({
      id:detail.id,
      statement_id: this.statementId,
      sbu_id: detail.sbu_id,
      sub_sbu: detail.product_id,
      expense_type: detail.expense_type,
      expense_head: detail.head_id,
      description: detail.description
    }));


    this.debitTransactionsService.saveTransactions(transactionsToSave).subscribe(

        (result: any) => {
          this.dialogRef.close();
          this.alert.showSuccess('Transactions saved successfully.');
        },
        (error: any) => {
          console.error('Error saving transactions:', error);
          this.alert.showError('Error saving transactions. Please try again later.');
        }
    );
  }
}
