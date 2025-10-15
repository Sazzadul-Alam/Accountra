import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import {RouterModule} from "@angular/router";
import { GenerateReportComponent } from './generate-report/generate-report.component';
import {HeaderComponent} from "../commons/header/header.component";
import {MatFormFieldModule} from "@angular/material/form-field";
import {MatInputModule} from "@angular/material/input";
import {MatOptionModule} from "@angular/material/core";
import {MatSelectModule} from "@angular/material/select";
import {FormsModule, ReactiveFormsModule} from "@angular/forms";
import {MatButtonModule} from "@angular/material/button";
import {MatDialogModule} from "@angular/material/dialog";
import {MatDatepickerModule} from "@angular/material/datepicker";



@NgModule({
  declarations: [
    GenerateReportComponent
  ],
  imports: [
    CommonModule,
    RouterModule.forChild([
      {path: 'generate-report', component: GenerateReportComponent}
    ]),
    HeaderComponent,
    MatFormFieldModule,
    MatInputModule,
    MatOptionModule,
    MatSelectModule,
    ReactiveFormsModule,
    MatButtonModule,
    MatDialogModule,
    MatDatepickerModule,
    FormsModule
  ]
})
export class ReportModule { }
