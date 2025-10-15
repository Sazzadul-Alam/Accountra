import {ChangeDetectorRef, Component, OnInit} from '@angular/core';
import {Router} from '@angular/router';
import {BehaviorSubject} from 'rxjs';
import {AlertService} from "../../services/alert.service";
import {Filter_arrayPipe} from "../pipe/search.pipe";
import {SortPipe} from "../pipe/sort.pipe";
import {NumberformatPipe} from "../pipe/numberformat.pipe";
import {HttpErrorResponse} from '@angular/common/http';
import {UserService} from "../../services/user.service";
declare var $: any;
@Component({
  selector: 'app-user-list',
  templateUrl: './user-list.component.html',
  styleUrls: ['./user-list.component.scss'],

  providers: [Filter_arrayPipe, SortPipe, NumberformatPipe]
})
export class UserListComponent implements OnInit {
  navi$:any;
  user: any[] = [];
  userDuplicate: any[] = [];
  tableData: any[] = [];
  allHeaders: any = {
    userName: 'User Name',
    email: 'Email Address',
    lanId: 'Lan ID',
    status: 'Status',
    empId: 'ID',
    createdBy: 'Created By',
    dateCreated: 'Date created',
    updatedOn: 'Updated On',
    lastLoggedIn: 'Last Logged In',
  };
  headers: any = {
    userName: 'User Name',
    email: 'Email Address',
    lanId: 'Lan ID',
    status: 'Status',
    empId: 'ID',
    createdBy: 'Created By'
  };

  headerKeys: any[] = [];
  headerValues: any[] = [];
  currentUser: any;
  empId: any;
  orderBY: any = {};
  cp: BehaviorSubject<any> = new BehaviorSubject<any>(null);

  searchKey: any;
  selectedColumn: any = [];
  changePagination: BehaviorSubject<any> = new BehaviorSubject({});
  reason: any;
  operationName: any = {};

  constructor(
      private alerts: AlertService,
      private userService: UserService,
      private sk: Filter_arrayPipe,
      private sp: SortPipe,
      private cd: ChangeDetectorRef,
      private router: Router
  ) {
  }


  showData($event:any) {
    // console.log('data', $event)
    this.userDuplicate = $event;
    this.cd.detectChanges();
  }

  ngOnInit() {
    let roleIndex:any = localStorage.getItem('roleIndex');
    let currentRole = localStorage.getItem('currentRole');
    let roles = currentRole ? JSON.parse(currentRole) : null;


    roles[roleIndex].tasks.forEach((item:any)=>{

      item.operationName && (this.operationName[item.operationName] = true);
    })


    this.alerts.loading();

    this.selectedColumn = Array(16)
        .fill(false)
        .map((v, i) => {
          return i <= 5;
        });

    Object.keys(this.allHeaders).forEach(key => {
      this.orderBY[key] = 'asc';
    });

    this.headerKeys = Object.keys(this.allHeaders);
    this.headerValues = Object.values(this.allHeaders);


    this.userService.getUsers('active').subscribe((res1: any[]) => {

      this.userService.getUsers('inactive').subscribe((res2: any[]) =>{
        this.user = res1.concat(res2);
        this.userDuplicate =  res1.concat(res2);
        this.alerts.closeAlert();
        // console.log(this.user);

      },error => {
        this.alerts.showError(error);
      });
    },error => {
      this.alerts.showError(error);
    });

  }


  ngAfterViewInit() {
    //
  }

  ngOnDestroy(): void {
    $('.modal').modal('hide');
    this.navi$ && this.navi$.unsubscribe()
  }

  getHeaderLength() {
    return this.user.length;
  }

  setUser(user:any) {
    // console.log(user);
    this.currentUser = user;
    this.empId = user.empId;
  }

  deleteRow(id:any) {
    for (let i = 0; i < this.userDuplicate.length; ++i) {
      if (this.userDuplicate[i].id === id) {
        this.userDuplicate.splice(i, 1);
      }
    }
  }

  deactivateUser() {
    $('#deactivate').modal('toggle');
    this.alerts.loading();
    this.currentUser.status = 'INACTIVE';
    // console.log(this.currentUser);
    this.currentUser.reason = this.reason;
    this.userService.updateUserStatus(this.currentUser).subscribe(
        (data: any) => {
          // console.log(data);
          this.deleteRow(this.currentUser.id);
          this.alerts.closeAlert();
          this.alerts.toast('success', 'User deactivated successfully.');
        },
        (error: HttpErrorResponse) => {
          this.alerts.showError(error);
        }
    );

  }

  changeOrder(key:any) {
    this.orderBY[key] = this.orderBY[key] === 'asc' ? 'desc' : 'asc';
    this.userDuplicate = this.sp.transform(this.userDuplicate.length > 0 ? this.userDuplicate : this.user, this.orderBY[key], key);
    // this.cp.next(this.userDuplicate);
  }

  check($event:any) {
    this.userDuplicate = this.sk.transform(this.user, $event);
  }

  launchCPmodal() {
    $("#CP-modal").modal("show");
  }

  onChangeColumns(i: number) {
    this.selectedColumn[i] = !this.selectedColumn[i];
    if (this.selectedColumn[i]) {
      const h = this.allHeaders[Object.keys(this.allHeaders)[i]];
      this.headers[Object.keys(this.allHeaders)[i]] = h;
    } else {
      delete this.headers[Object.keys(this.allHeaders)[i]];
    }
  }

  getSelectedColumnLength() {
    return this.selectedColumn.filter((s: boolean) => s).length >= 6;

  }

  getAllHeaderKey() {
    return Object.keys(this.allHeaders);
  }

  getHeaderKey() {
    return Object.keys(this.headers);
  }


}
