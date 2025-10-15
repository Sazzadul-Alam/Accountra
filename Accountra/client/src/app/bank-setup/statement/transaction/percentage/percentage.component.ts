import {Component, Inject, OnInit} from '@angular/core';
import {TransactionsService} from "../../../../services/transactions.service";
import {AlertService} from "../../../../services/alert.service";
import {MAT_DIALOG_DATA, MatDialogRef} from "@angular/material/dialog";

@Component({
  selector: 'app-percentage',
  templateUrl: './percentage.component.html',
  styleUrls: ['./percentage.component.scss']
})
export class PercentageComponent implements OnInit {
  sbuList: {id:number, name:string}[] = [];
  percentageDetails: any[] =[];
  sbuId: any;

  constructor(private transactionsService: TransactionsService,
              private alert: AlertService,
              private dialogRef: MatDialogRef<PercentageComponent>,
              @Inject(MAT_DIALOG_DATA) private data: any) { }


  ngOnInit(): void {
    this.sbuId = this.data.sbuId;
    this.alert.loading();
    this.transactionsService.getConfigurations().subscribe(
        (result: any) => {
          this.sbuList = result['sbuConfigurations'] || [];
          this.alert.closeAlert();
        },
        (error: any) => {
          this.alert.showError(error);
        }
    );
    this.transactionsService.getPercentageData(this.sbuId).subscribe(
        (result: any) => {
          this.percentageDetails = result.map((detail:any) => ({
            id:detail.id,
            share_sbu: detail.share_sbu,
            percentage: detail.percentage,
          }));
          console.log(this.percentageDetails)
          this.alert.closeAlert();
        },
        (error: any) => {
          this.alert.showError(error);
        }
    );
  }

  savePercentage() {
    if (this.percentageDetails.length === 0) {
      this.alert.showError('Please add transaction details before saving.');
      return;
    }

    const totalPercentage = this.percentageDetails.reduce((sum, detail) => sum + parseFloat(detail.percentage), 0);

    if (totalPercentage > 100) {
      this.alert.showError('Total percentage exceeds 100%. Please adjust the percentages.');
      return;
    }

    const percentageToSave = this.percentageDetails.map(detail => ({
      id: detail.id,
      sbu_id: this.sbuId,
      share_sbu: detail.share_sbu,
      percentage: detail.percentage,
    }));

    this.transactionsService.savePercentage(percentageToSave).subscribe(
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
    if (this.percentageDetails.length > 0) {
      this.percentageDetails.pop();
    } else {
      this.alert.showError('No transaction details to delete.');
    }
  }
  close() {
    this.dialogRef.close();
  }
  isTotalPercentageExceeds100(): boolean {
    const totalPercentage = this.percentageDetails.reduce((sum, detail) => sum + parseFloat(detail.percentage), 0);
    return totalPercentage > 99;
  }

}
