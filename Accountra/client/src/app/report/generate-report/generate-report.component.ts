import { Component, OnInit } from '@angular/core';
import { ReportService } from "../../services/report.service";
import { AlertService } from "../../services/alert.service";
import {Observable} from "rxjs";

@Component({
  selector: 'app-generate-report',
  templateUrl: './generate-report.component.html',
  styleUrls: ['./generate-report.component.scss'],
})
export class GenerateReportComponent implements OnInit {
  sbuList: { id: number, name: string }[] = [];
  products: { id: number, name: string }[] = [];
  heads: { id: number, name: string }[] = [];
  selectedItemType: 'revenueReport' | 'expenseReport' | 'VATCollectionReport' | 'TargetReport' | null = null;
  startDate: Date | null;
  endDate: Date | null;
  selectedItem: any;
  source: string = '';

  constructor(private reportService: ReportService, private alert: AlertService) {
    this.startDate = null;
    this.endDate = null;
  }


  ngOnInit(): void {
    this.selectedItemType = null;
    this.reportService.getConfigurations().subscribe(
        (result: any) => {
          this.sbuList = result['sbuConfigurations'] || [];
          this.products = result['productConfigurations'] || [];
          this.heads = result['headConfigurations'] || [];
          this.alert.closeAlert();
        },
        (error: any) => {
          this.alert.showError(error);
        }
    );
  }
  reportTypeToItemTypeMap: { [key: string]: 'product' | 'sbu'|'head' } = {
    'revenueReport': 'product',
    'expenseReport': 'sbu',
    'VATCollectionReport': 'sbu',
    'TargetReport': 'head'
  };


  getItemList(): { id: number, name: string }[] {
    if (this.selectedItemType === null) {
      return [];
      console.log("no data")
    } else {
      const itemType = this.reportTypeToItemTypeMap[this.selectedItemType];
      if (itemType === 'product') {
        return this.products;
      } else if (itemType === 'sbu') {
        return this.sbuList;
      } else if (itemType === 'head') {
        return this.heads;
      } else {
        return [];
      }
    }
  }


  report() {
    if (this.startDate && this.endDate) {
      console.log('Start Date:', this.startDate);
      console.log('End Date:', this.endDate);
    } else {
      console.log('Please select a date range.');
    }
  }

}