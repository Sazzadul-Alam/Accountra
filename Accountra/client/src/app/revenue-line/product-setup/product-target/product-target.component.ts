import {Component, Inject, OnInit} from '@angular/core';
import {MAT_DIALOG_DATA, MatDialog, MatDialogRef} from "@angular/material/dialog";
import {AlertService} from "../../../services/alert.service";
import {ProductTargetService} from "../../../services/product-target.service";

interface month {
  item: number;
  viewValue: string;
}
interface year {
  value: number;
  viewValue: string;
}

@Component({
  selector: 'app-product-target',
  templateUrl: './product-target.component.html',
  styleUrls: ['./product-target.component.scss']
})
export class ProductTargetComponent implements OnInit {
  productId:any;
  productTarget: any[] =[];
  months: month[] = [
    {item: 1, viewValue: 'January'},
    {item: 2, viewValue: 'February'},
    {item: 3, viewValue: 'March'},
    {item: 4, viewValue: 'April'},
    {item: 5, viewValue: 'May'},
    {item: 6, viewValue: 'June'},
    {item: 7, viewValue: 'July'},
    {item: 8, viewValue: 'August'},
    {item: 9, viewValue: 'September'},
    {item: 10, viewValue: 'October'},
    {item: 11, viewValue: 'November'},
    {item: 12, viewValue: 'December'},
  ];
  years: year[] = [
    {value: 1, viewValue: '2010'},
    {value: 2, viewValue: '2011'},
    {value: 3, viewValue: '2012'},
    {value: 4, viewValue: '2013'},
    {value: 5, viewValue: '2014'},
    {value: 6, viewValue: '2015'},
    {value: 7, viewValue: '2016'},
    {value: 8, viewValue: '2017'},
    {value: 9, viewValue: '2018'},
    {value: 10, viewValue: '2019'},
    {value: 11, viewValue: '2020'},
    {value: 12, viewValue: '2021'},
    {value: 13, viewValue: '2022'},
    {value: 14, viewValue: '2023'},
    {value: 15, viewValue: '2024'},
  ];
  constructor(
      private alert: AlertService,
      private dialog:MatDialog,
      private productTargetService:ProductTargetService,
      @Inject(MAT_DIALOG_DATA) private data: { id: number; source: string;  },
      private dialogRef: MatDialogRef<ProductTargetComponent>
  ) {

    if (data && data.id) {
      this.productId = data.id;

    }
  }

  ngOnInit(): void {
    this.productTargetService.getTargetData(this.productId).subscribe(
        (result: any) => {
          this.productTarget = result;

          this.alert.closeAlert();
        },
        (error: any) => {
          this.alert.showError(error);
        }
    );

  }
  isMonthDisabled(yearValue: number, monthValue: number): boolean {
    return this.productTarget.some(product =>
        product.target_year === yearValue && product.target_month === monthValue
    );
  }

  close() {
    this.dialogRef.close();
  }



  saveTerget() {
    if (this.productTarget.length === 0) {
      this.alert.showError('Please add Product Target details before saving.');
      return;
    }
    const targetToSave = this.productTarget.map(product => ({
      id:product.id,
      product_id: this.productId,
      target_month: product.target_month,
      target_year: product.target_year,
      target_amount: product.target_amount,

    }));


    this.productTargetService.saveProductTarget(targetToSave).subscribe(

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