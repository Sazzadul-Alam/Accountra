import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import {MatProgressSpinnerModule} from "@angular/material/progress-spinner";

@Component({
  selector: 'app-loder',
  standalone: true,
  imports: [CommonModule, MatProgressSpinnerModule],
  templateUrl: './loder.component.html',
  styleUrls: ['./loder.component.scss']
})
export class LoderComponent implements OnInit {

  constructor() { }

  ngOnInit(): void {
  }

}
