import {Component, Inject, OnInit} from '@angular/core';
import { CommonModule } from '@angular/common';
import {MaterialModule} from "../../../modules/material.module";
import {FormsModule} from "@angular/forms";
import {AlertService} from "../../../services/alert.service";
import {TransactionsService} from "../../../services/transactions.service";

import {MAT_DIALOG_DATA, MatDialog, MatDialogRef} from "@angular/material/dialog";
import {PercentageComponent} from "./percentage/percentage.component";

@Component({
  selector: 'app-transaction',
  standalone: true,
  imports: [CommonModule, MaterialModule, FormsModule],
  templateUrl: './transaction.component.html',
  styleUrls: ['./transaction.component.scss']
})
export class TransactionComponent implements OnInit {

  totalAmount: number =0;
  transactionDetails: any[] =[];
  clients: {id:number, name:string}[] = [];
  products: {id:number, name:string}[] = [];
  sbuList: {id:number, name:string}[] = [];
  statementId: any;


    constructor(
        private transactionsService: TransactionsService,
        private alert: AlertService,
        private dialog:MatDialog,
        @Inject(MAT_DIALOG_DATA) private data: { id: number; source: string; credit?: number;  },
        private dialogRef: MatDialogRef<TransactionComponent>
    ) {

        if (data && data.id) {
            this.statementId = data.id;
            this.totalAmount = +data.source;

        }
    }

    ngOnInit(): void {
        this.alert.loading();
        this.transactionsService.getConfigurations().subscribe(
            (result: any) => {
                this.clients = result['organizationConfigurations'] || [];
                this.products = result['productConfigurations'] || [];
                this.sbuList = result['sbuConfigurations'] || [];
                this.alert.closeAlert();
            },
            (error: any) => {
                this.alert.showError(error);
            }
        );
        if (this.data && this.data.credit) {
            this.totalAmount = this.data.credit;
        } else {
            this.getCredit();
        }
        this.transactionsService.getCreditData(this.statementId).subscribe(
            (result: any) => {
                this.transactionDetails = result.map((item:any) => ({
                    id:item.id,
                    clientId: item.organization_id,
                    product_id: item.product_id,
                    sbu_id: item.sbu_id,
                    invoiceAmount: item.invoice_amount,
                    vatReceived: item.vat_received,
                    vatDeducted: item.vat_deducted,
                    bankCharge: item.bank_bkash_charge,
                    netReceived: item.net_received
                }));
                this.alert.closeAlert();
            },
            (error: any) => {
                this.alert.showError(error);
            }
        );
    }


  saveTransactions() {
    if (this.transactionDetails.length === 0) {
      this.alert.showError('Please add transaction details before saving.');
      return;
    }
      const transactionsToSave = this.transactionDetails.map(detail => ({
          id:detail.id,
          statement_id: this.statementId,
          organization_id: detail.clientId,
          sbu_id: detail.sbu_id,
          product_id: detail.product_id,
          invoice_amount: detail.invoiceAmount,
          vat_received: detail.vatReceived,
          vat_deducted: detail.vatDeducted,
          bank_bkash_charge: detail.bankCharge,
          net_received: this.calculateNetReceived(detail)
      }));


    this.transactionsService.saveTransactions(transactionsToSave).subscribe(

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

    Delete() {
        if (this.transactionDetails.length > 0) {
            this.transactionDetails.pop();
        } else {
            this.alert.showError('No transaction details to delete.');
        }
    }

    close() {
        this.dialogRef.close();
    }
    calculateNetReceived(detail: any): number {
        const netReceived = (parseFloat(detail.invoiceAmount) || 0) +
            (parseFloat(detail.vatReceived) || 0) +
            (parseFloat(detail.vatDeducted) || 0) +
            (parseFloat(detail.bankCharge) || 0);

        return Math.min(netReceived, this.totalAmount);

    }

    private getCredit() {
        this.transactionsService.getCredit(this.statementId).subscribe(
            (result: any) => {
                this.totalAmount = result.credit;
                console.log(this.totalAmount)
            },
            (error: any) => {
                console.error('Error getting credit:', error);
                this.alert.showError('Error getting credit. Please try again later.');
            }
        )
    }


    percentageModal(sbuId: number) {
        const dialogRef = this.dialog.open(PercentageComponent, {
            data: {
                sbuId: sbuId
            }
        });

        dialogRef.componentInstance.sbuId = sbuId;
    }


}
