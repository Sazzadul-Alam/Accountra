import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import {RouterModule} from "@angular/router";
import { HeadSetupComponent } from './head-setup/head-setup.component';
import { ResourceSetupComponent } from './resource-setup/resource-setup.component';
import {HeaderComponent} from "../commons/header/header.component";
import {TableComponent} from "../commons/table/table.component";
import {FormsModule} from "@angular/forms";
import {MatButtonModule} from "@angular/material/button";
import {MatDialogModule} from "@angular/material/dialog";
import {MatFormFieldModule} from "@angular/material/form-field";
import {MatIconModule} from "@angular/material/icon";
import {MatInputModule} from "@angular/material/input";


@NgModule({
  declarations: [

    HeadSetupComponent,
     ResourceSetupComponent,
  ],
    imports: [
        CommonModule,
        RouterModule.forChild([
            {path: 'head-setup', component: HeadSetupComponent},
            {path: 'resource-setup', component: ResourceSetupComponent}
        ]),
        TableComponent,
        HeaderComponent,
        FormsModule,
        MatButtonModule,
        MatDialogModule,
        MatFormFieldModule,
        MatIconModule,
        MatInputModule,
    ]
})
export class CostCenterModule { }
