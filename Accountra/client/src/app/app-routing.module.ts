import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { LoginComponent } from './login/login.component';
import { BaseContainerComponent } from './commons/base-container/base-container.component';
import { AuthGurdService } from './services/auth-gurd.service';
import {CostCenterModule} from "./cost-center/cost-center.module";
import {BankSetupModule} from "./bank-setup/bank-setup.module";
import {ReportModule} from "./report/report.module";

const routes: Routes = [
  // { path: '', redirectTo: '/app', pathMatch: 'full' },
  { path: 'login', component: LoginComponent },
  {
    path: '',
    canActivate: [AuthGurdService],
    component: BaseContainerComponent,
    children:[
      { path:'', loadChildren: () =>
            import('./dashboard/dashboard.module').then((m) => m.DashboardModule), },

      { path:'revenue-line', loadChildren: () =>
            import('./revenue-line/revenue-line.module').then((m) => m.RevenueLineModule), },
      { path:'user', loadChildren: () =>
            import('./user/user/user.module').then((m) => m.UserModule), },
      { path:'cost-center', loadChildren: () =>
            import('./cost-center/cost-center.module').then((m) => m.CostCenterModule), },
      { path:'bank-setup', loadChildren: () =>
            import('./bank-setup/bank-setup.module').then((m) => m.BankSetupModule), },
      { path:'report', loadChildren: () =>
            import('./report/report.module').then((m) => m.ReportModule), }
    ]

  },
  { path: '**', redirectTo: '/app' },
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule],
})
export class AppRoutingModule {}
