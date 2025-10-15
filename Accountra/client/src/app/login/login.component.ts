import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators ,FormsModule,ReactiveFormsModule} from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { HttpErrorResponse } from '@angular/common/http';
import { AlertService } from '../services/alert.service';
import { NgClass } from '@angular/common';
import {UserService} from "../services/user.service";

@Component({
  selector: 'app-login',
  standalone:true,
  imports: [
    FormsModule,
    ReactiveFormsModule,
    NgClass,
  ],
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.scss']
})
export class LoginComponent implements OnInit {
  loginForm: FormGroup = this.formBuilder.group({
    username: ["", Validators.required],
    password: ["", Validators.required],
    grant_type: ["password", Validators.required]
  });

  user: any;
  roles: any;
  menuItems: any;
  remember: boolean=false;
  showError: boolean=false;
  isEmpty: boolean=false;
  // ar:ActivatedRouteSnapshot;
  // state:RouterStateSnapshot;
  visibility: boolean  = false
  constructor(
      private formBuilder: FormBuilder,
      private route: ActivatedRoute,
      private router: Router,
      private alert: AlertService,
      private userService: UserService,
      // private alerts: AlertService
  ) {
    if(localStorage.getItem('token')
        && localStorage.getItem('currentRole')
        // && JSON.parse(localStorage.getItem('currentRole'))
    ){
      this.router.navigate(['/'])
    }
  }

  ngOnInit(): void {
    this.visibility=false;
    this.showError = false;
    this.isEmpty = false;
    this.remember = false;
    this.loginForm = this.formBuilder.group({
      username: ["", Validators.required],
      password: ["", Validators.required],
      grant_type: ["password", Validators.required]
    });
  }

  // role
  // setprivilege(role){
  //   let data = JSON.parse(localStorage.getItem('user'));
  //
  //   console.log(role)
  //
  //
  //
  //   if(role.tasks.find(f=>f.operationName=='admin')!=undefined){
  //     data.dashboardPrivilege='admin'
  //
  //   }
  //   else if(role.tasks.find(f=>f.operationName=='trainer')!=undefined){
  //     data.dashboardPrivilege='trainer'
  //   }
  //   else if(role.tasks.find(f=>f.operationName=='trainee')!=undefined){
  //     data.dashboardPrivilege='trainee'
  //   }
  //   else{
  //     data.dashboardPrivilege=''
  //   }
  //
  //   localStorage.setItem('user', JSON.stringify(data));
  //
  // }

  onSubmit() {
    Object.keys(this.loginForm.value).length > 0 && (this.isEmpty=false);

    if (this.loginForm.valid) {
      this.alert.loading()
      this.userService.login(this.loginForm.value).subscribe(
          (data: any) => {

            localStorage.setItem("token", data.access_token);
            localStorage.setItem("refresh_token", data.refresh_token);
            localStorage.setItem("expire_in", data.expires_in);

            this.userService
                .userDetail({
                  loginId: this.loginForm.controls['username'].value,
                  password: this.loginForm.controls['password'].value
                })
                .subscribe((response: any) => {
                  localStorage.setItem('name', response['name']);
                  localStorage.setItem('designation', response['designation']);
                  localStorage.setItem('email', response['email']);
                  localStorage.setItem('role', response['role']['name']);
                  localStorage.setItem('roleId', response['role']['id']);
                  localStorage.setItem('tasks', JSON.stringify(response['role']['tasks']));
                  this.alert.closeAlert()
                  this.router.navigate(['/']);

                });
          },
          (error: HttpErrorResponse) => {
            // console.log(error);
            this.alert.closeAlert();
            if (error.status == 401 || error.status == 400) {
              this.showError = true;
              this.alert.showWrong('Enter Correct Password');
              return;
            }
            // this.alerts.showError("An error occurred!");
          }
      );
    }
    else{
      this.isEmpty=true;
    }
  }
}
