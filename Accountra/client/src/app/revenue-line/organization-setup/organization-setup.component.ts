import {Component, TemplateRef} from '@angular/core';
import {TableDetails} from "../../types/TableDetails";
import {take} from "rxjs";
import {MatDialog} from "@angular/material/dialog";
import {AlertService} from "../../services/alert.service";
import {CommonService} from "../../services/common.service";

@Component({
  selector: 'app-organization-setup',
  templateUrl: './organization-setup.component.html',
  styleUrls: ['./organization-setup.component.scss']
})
export class OrganizationSetupComponent {

  headers:TableDetails[] = [
    { name:'Organization Name ', value:'organization_name', isShown:true },
    { name:'Short Name', value:'short_name', isShown:true },
    { name:'Product Category', value:'product_category', isShown:true }
  ]

  constructor(private dialog: MatDialog, private alert: AlertService,private commonService: CommonService,) {
  }
  needToRefresh:boolean = false;
  details: any = {};

  clickPerformed(data: { source: string; id: any }, editModal: TemplateRef<any>) {
    if (data.source == 'edit') {
      this.alert.loading();
      const formData = new FormData();
      formData.append('id', data.id);
      this.commonService.findById('organization', formData).subscribe((res: any) => {
        this.alert.closeAlert();
        this.details = res;
        this.dialog.open(editModal, { disableClose: true }).afterClosed().pipe(take(1)).subscribe((isSaved: any) => {
          if (isSaved) {
            this.alert.loading();
            this.commonService.update('organization', this.details).subscribe(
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
