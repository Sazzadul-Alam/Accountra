import {Component, TemplateRef} from '@angular/core';
import {TableDetails} from "../../types/TableDetails";
import {DebitTransactionComponent} from "../../bank-setup/statement/debit-transaction/debit-transaction.component";
import {ProductTargetComponent} from "./product-target/product-target.component";
import {MatDialog} from "@angular/material/dialog";
import {AlertService} from "../../services/alert.service";
import {take} from "rxjs";
import {CommonService} from "../../services/common.service";

@Component({
  selector: 'app-product-setup',
  templateUrl: './product-setup.component.html',
  styleUrls: ['./product-setup.component.scss']
})
export class ProductSetupComponent {
  headers: TableDetails[] = [
    {name: 'SBU Name', value: 'sub_name', isShown: true},
    {name: 'Project Name', value: 'project_name', isShown: true, isClickable: true},
    {name: 'Short Name', value: 'short_name', isShown: true},
    {name: 'Project Manager', value: 'project_manager', isShown: true},
    {name: 'Category', value: 'category', isShown: true}
  ]
  constructor(private dialog: MatDialog, private alert: AlertService,private commonService: CommonService,) {
  }
  needToRefresh:boolean = false;
  openModal(event: { source: string; id: any }) {
    if (event.source === 'project_name') {
      this.dialog.open(ProductTargetComponent, {
        data: {
          id: event.id,
          source: event.source
        }
      });
    }
  }

  details: any = {};

  clickPerformed(data: { source: string; id: any }, editModal: TemplateRef<any>) {
    if (data.source == 'edit') {
      this.alert.loading();
      const formData = new FormData();
      formData.append('id', data.id);
      this.commonService.findById('product', formData).subscribe((res: any) => {
        this.alert.closeAlert();
        this.details = res;
        this.dialog.open(editModal, { disableClose: true }).afterClosed().pipe(take(1)).subscribe((isSaved: any) => {
          if (isSaved) {
            this.alert.loading();
            this.commonService.update('product', this.details).subscribe(
                (result: any) => {
                  this.alert.closeAlert();
                  this.alert.showSuccess('Record updated successfully.');
                  this.needToRefresh = true;
                  setTimeout(()=>{this.needToRefresh = false}, 3)
                },
                (error: any) => {
                  console.error('Error updating record:', error);
                  this.alert.showError('Error updating record. Please try again later.');
                }
            );
          }
        });
      }, (err: any) => {
        this.alert.showError(err);
      });
    }
  }
}
