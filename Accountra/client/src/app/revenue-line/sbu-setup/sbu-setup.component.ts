import { Component, EventEmitter, Inject, Output, TemplateRef } from '@angular/core';
import { TableDetails } from "../../types/TableDetails";
import { MAT_DIALOG_DATA, MatDialog, MatDialogRef } from "@angular/material/dialog";
import { AlertService } from "../../services/alert.service";
import { CommonService } from "../../services/common.service";
import { take } from "rxjs";

@Component({
  selector: 'app-sbu-setup',
  templateUrl: './sbu-setup.component.html',
  styleUrls: ['./sbu-setup.component.scss']
})
export class SbuSetupComponent {

  headers: TableDetails[] = [
    { name: 'SBU Name', value: 'sbu_name', isShown: true },
    { name: 'SBU Director', value: 'sbu_director', isShown: true },
    { name: 'Category', value: 'category', isShown: true },
  ];
  needToRefresh:boolean = false;
  constructor(
      public dialog: MatDialog,
      public alert: AlertService,
      private commonService: CommonService,
  ) { }

  details: any = {};

  clickPerformed(data: { source: string; id: any }, editModal: TemplateRef<any>) {
    if (data.source == 'edit') {
      this.alert.loading();
      const formData = new FormData();
      formData.append('id', data.id);
      this.commonService.findById('sbu', formData).subscribe((res: any) => {
        this.alert.closeAlert();
        this.details = res;
        this.dialog.open(editModal, { disableClose: true }).afterClosed().pipe(take(1)).subscribe((isSaved: any) => {
          if (isSaved) {
            this.alert.loading();
            this.commonService.update('sbu', this.details).subscribe(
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

  // close() { }
}
