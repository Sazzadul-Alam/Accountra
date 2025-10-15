import { NgModule } from '@angular/core';
import { AlertService } from '../services/alert.service';
import { CommonModule } from '@angular/common';
import { DashboardComponent } from './dashboard.component';
import {ActivatedRoute, RouterModule} from "@angular/router";
import { OnInit} from '@angular/core';
import {Router} from '@angular/router';
import {FormBuilder, FormsModule} from "@angular/forms";
import {SidebarComponent} from "../commons/sidebar/sidebar.component";
import {MaterialModule} from "../modules/material.module";
import {FilterComponent} from "../commons/filter/filter.component";
import {Filter_arrayPipe} from "../user/pipe/search.pipe";
import {SortPipe} from "../user/pipe/sort.pipe";
declare var $: any;

@NgModule({
  declarations: [
    DashboardComponent,
    SidebarComponent,
    Filter_arrayPipe,
    SortPipe,
  ],
  exports: [
    SidebarComponent,
  ],
  imports: [
    CommonModule,
    RouterModule.forChild([
      {path: '', component: DashboardComponent}

    ]),
    MaterialModule,
    FormsModule,
    FilterComponent
  ]
})
export class DashboardModule implements OnInit {
  constructor(
      private formBuilder: FormBuilder,
      private route: ActivatedRoute,
      private router: Router,
  ) {}
  ngOnInit() {
    const token = localStorage.getItem('token');

    if (token) {
      const result = JSON.parse(token);

      if (result) {
        localStorage.clear();
        this.router.navigate(['']);
      }
    }
  }

}



