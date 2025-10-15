import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import {HTTP_INTERCEPTORS, HttpClientModule} from '@angular/common/http';
import { FormsModule, ReactiveFormsModule } from '@angular/forms'
import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { LoginComponent } from './login/login.component';
import { RouterModule,Routes } from '@angular/router';
import { ConfirmDialogComponent } from './commons/confirm-dialog/confirm-dialog.component';
import {ReqInterceptorService} from "./services/req-interceptor.service";
import { BaseContainerComponent } from './commons/base-container/base-container.component';
import { BrowserAnimationsModule } from '@angular/platform-browser/animations';
import {MaterialModule} from "./modules/material.module";
import { NumberformatPipe } from './user/pipe/numberformat.pipe';
import {LoderComponent} from "./commons/loder/loder.component";




const routes: Routes = [
  { path: '', component: LoginComponent }, // Route to HomeComponent for the root path
];
@NgModule({
  declarations: [
    AppComponent,
    ConfirmDialogComponent,
    NumberformatPipe,
  ],

  providers: [{
    provide: HTTP_INTERCEPTORS,
    useClass: ReqInterceptorService,
    multi: true
  }],
    imports: [
        BrowserModule,
        HttpClientModule,
        FormsModule,
        MaterialModule,
        ReactiveFormsModule,
        AppRoutingModule,
        BrowserAnimationsModule,
        LoderComponent,
    ],
  bootstrap: [AppComponent]
})
export class AppModule { }
