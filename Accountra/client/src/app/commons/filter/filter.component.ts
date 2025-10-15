import { Component, EventEmitter, Input, Output } from '@angular/core';
import {CommonModule} from '@angular/common';
import {MaterialModule} from "../../modules/material.module";
import {TableDetails} from "../../types/TableDetails";
import {FormsModule} from "@angular/forms";



@Component({
  selector: 'app-filter',
  standalone:true,
  imports: [CommonModule, MaterialModule, FormsModule],
  templateUrl: './filter.component.html',
  styleUrls: ['./filter.component.scss']
})
export class FilterComponent {

  @Input() totalData: number = 0;
  @Input() tableDetails: TableDetails[] = [];
  @Input() filters: { prefix?:string, key?:string, compare?:string, dataType?:string, value?:any }[] = [] ;

  @Output() reload = new EventEmitter<{ prefix?:string, key?:string, compare?:string, dataType?:string, value?:any }[]>();
  relationType: 'AND' | 'OR' = 'AND';
  appliedFilters: number = 0;

  constructor() {
  }

  submit() {
    let filters:any[] = [];
    this.filters.forEach((filter, i) => {
      if(filter.key && filter.compare && filter.value){
        filter.prefix = i == 0 ? 'WHERE' : this.relationType;
        filter.dataType = 'string'
        filters.push(filter);
      }
    });
    this.filters = filters;
    if(this.filters.length == 0){
      this.filters = [{}]
      this.appliedFilters = 0;
    } else {
      this.appliedFilters = this.filters.length;
    }
    this.reload.emit(this.filters);
  }

  clearFilter() {
    this.filters = [{}]
    this.appliedFilters = 0;
    this.reload.emit(this.filters);

  }
}