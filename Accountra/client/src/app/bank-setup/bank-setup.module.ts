import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { AccountsComponent } from './accounts/accounts.component';
import {RouterModule} from "@angular/router";
import {MaterialModule} from "../modules/material.module";
import {DashboardModule} from "../dashboard/dashboard.module";
import { StatementComponent } from './statement/statement.component';
import {HeaderComponent} from "../commons/header/header.component";
import {TableComponent} from "../commons/table/table.component";
import { PercentageComponent } from './statement/transaction/percentage/percentage.component';
import {FormsModule} from "@angular/forms";
import { DebitTransactionComponent } from './statement/debit-transaction/debit-transaction.component';
import {FilterComponent} from "../commons/filter/filter.component";



@NgModule({
  declarations: [
    AccountsComponent,
    StatementComponent,
    PercentageComponent,
    DebitTransactionComponent
  ],
    imports: [
        CommonModule,
        RouterModule.forChild([
            {path: 'bank-accounts', component: AccountsComponent},
            {path: 'bank-statement', component: StatementComponent}
        ]),
        MaterialModule,
        TableComponent,
        HeaderComponent,
        FormsModule,
        FilterComponent,
    ]
})
export class BankSetupModule { }
