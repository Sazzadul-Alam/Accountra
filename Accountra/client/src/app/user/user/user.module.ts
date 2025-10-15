import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import {RouterModule} from "@angular/router";
import {MaterialModule} from "../../modules/material.module";
import {DashboardModule} from "../../dashboard/dashboard.module";
import {UserListComponent} from "../user-list/user-list.component";
import {FormsModule} from "@angular/forms";



@NgModule({
  declarations: [
    UserListComponent
  ],
  imports: [
    CommonModule,
    RouterModule.forChild([
      {path: 'list', component: UserListComponent}
    ]),
    MaterialModule,
    DashboardModule,
    FormsModule,
  ]
})
export class UserModule { }
