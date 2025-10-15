import {Component, TemplateRef} from '@angular/core';
import {TableDetails} from "../../types/TableDetails";
import {MatDialog} from "@angular/material/dialog";
import {AlertService} from "../../services/alert.service";
import {CommonService} from "../../services/common.service";
import {take} from "rxjs";

@Component({
  selector: 'app-accounts',
  templateUrl: './accounts.component.html',
  styleUrls: ['./accounts.component.scss']
})
export class AccountsComponent  {
  headers:TableDetails[] = [
    { name:'A/C Name', value:'AC_Name', isShown:true },
    { name:'A/C No.', value:'AC_No', isShown:true },
    { name:'Bank Name', value:'bank_name', isShown:true },
    { name:'Branch Name', value:'branch_name', isShown:true },
    { name:'Routing No.', value:'routing_No', isShown:true },
    { name:'Swift Code', value:'swift_code', isShown:true }
  ]

  constructor(private dialog: MatDialog, private alert: AlertService,private commonService: CommonService) {
  }
  needToRefresh:boolean = false;
  details: any = {};

  clickPerformed(data: { source: string; id: any }, editModal: TemplateRef<any>) {
    if (data.source == 'edit') {
      this.alert.loading();
      const formData = new FormData();
      formData.append('id', data.id);
      this.commonService.findById('bank', formData).subscribe((res: any) => {
        this.alert.closeAlert();
        this.details = res;
        this.dialog.open(editModal, { disableClose: true }).afterClosed().pipe(take(1)).subscribe((isSaved: any) => {
          if (isSaved) {
            this.alert.loading();
            this.commonService.update('bank', this.details).subscribe(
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
