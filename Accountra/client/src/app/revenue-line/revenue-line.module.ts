import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { SbuSetupComponent } from './sbu-setup/sbu-setup.component';
import {RouterModule} from "@angular/router";
import { ProductSetupComponent } from './product-setup/product-setup.component';
import { OrganizationSetupComponent } from './organization-setup/organization-setup.component';
import {HeaderComponent} from "../commons/header/header.component";
import {TableComponent} from "../commons/table/table.component";
import { ProductTargetComponent } from './product-setup/product-target/product-target.component';
import {MatButtonModule} from "@angular/material/button";
import {MatDialogConfig, MatDialogModule} from "@angular/material/dialog";
import {MatFormFieldModule} from "@angular/material/form-field";
import {MatInputModule} from "@angular/material/input";
import {MatOptionModule} from "@angular/material/core";
import {MatSelectModule} from "@angular/material/select";
import {FormsModule, ReactiveFormsModule} from "@angular/forms";
import {MaterialModule} from "../modules/material.module";




@NgModule({
  declarations: [
    SbuSetupComponent,
    ProductSetupComponent,
    OrganizationSetupComponent,
    ProductTargetComponent,

  ],

    imports: [
        CommonModule,
        RouterModule.forChild([
            {path: 'sbu-setup', component: SbuSetupComponent},
            {path: 'product-setup', component: ProductSetupComponent},
            {path: 'organization-setup', component: OrganizationSetupComponent},

        ]),
        TableComponent,
        HeaderComponent,
        MatButtonModule,
        MatDialogModule,
        MatFormFieldModule,
        MatInputModule,
        MatOptionModule,
        MatSelectModule,
        ReactiveFormsModule,
        FormsModule,
        MaterialModule,
    ]
})
export class RevenueLineModule { }
