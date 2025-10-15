import { Component, OnInit } from '@angular/core';
import {RouterOutlet} from "@angular/router";
import {DashboardModule} from "../../dashboard/dashboard.module";
import {AsyncPipe, NgIf} from "@angular/common";
import {AlertService} from "../../services/alert.service";
import {MaterialModule} from "../../modules/material.module";
import {AppModule} from "../../app.module";
import {LoderComponent} from "../loder/loder.component";



@Component({
  selector: 'app-base-container',
  standalone: true,
  templateUrl: './base-container.component.html',
  imports: [
    RouterOutlet,
    DashboardModule,
    NgIf,
    AsyncPipe,
    MaterialModule,
    LoderComponent,
  ],
  styleUrls: ['./base-container.component.scss']
})
export class BaseContainerComponent implements OnInit {


  constructor(private alert:AlertService) { }

  ngOnInit(): void {

  }


}
