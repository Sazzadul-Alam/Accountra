import {Component, OnInit, OnDestroy, HostListener} from '@angular/core';
import { Location } from '@angular/common';
import { DomSanitizer } from '@angular/platform-browser';
import { Router } from '@angular/router';
import { FormBuilder } from '@angular/forms';
import { AlertService } from '../../services/alert.service';
import {UserService} from "../../services/user.service";

declare var $: any;
interface Role {
  roleName: string;
  tasks: any[]; // Replace `any` with the appropriate task type
}
@Component({
  selector: 'app-sidebar',
  templateUrl: './sidebar.component.html',
  styleUrls: ['./sidebar.component.scss']
})
export class SidebarComponent implements OnInit, OnDestroy {
  options: any[] = [];

  user: any = {};
  roles: Role[] = []; // Use the defined Role interface
  tasks: any[] = [];
  superTasks: any[] = [];
  active: any[] = [];
  path: any;
  isSidebarCollapsed = false;
  userImage: any;

  body: any = document.getElementById('tag');

  constructor(
      private location: Location,
      private us: UserService,
      public sanitizer: DomSanitizer,
      private router: Router,
      private alerts: AlertService,
      private formBuilder: FormBuilder
  ) {}

  ngOnInit() {

    this.body = document.getElementById('tag');
    this.path = this.location.path();
    try{
      this.user = {
        userName: localStorage.getItem('name'),
        email: localStorage.getItem('email'),
        designation: localStorage.getItem('designation'),
        role: localStorage.getItem('role')
      }
      localStorage.getItem('tasks') && (this.superTasks = JSON.parse(localStorage.getItem('tasks')!));
    } catch (e){
      console.error(e)
      localStorage.clear();
      this.router.navigate(['/login'])
    }
    // const roleIndexString = localStorage.getItem('roleIndex');
    // const roleIndex = roleIndexString ? parseInt(roleIndexString, 10) : null;
    // this.path = this.location.path();
    //
    // const userJSON = localStorage.getItem('user');
    // if (userJSON) {
    //   this.user = JSON.parse(userJSON);
    //
    //   if (this.user.image && this.user.image.imagePath) {
    //     this.us.getUserImage(this.user.image.imagePath).subscribe((data: any) => {
    //       this.createImageFromBlob(data);
    //     });
    //   }
    //
    //   console.log(this.user)
    //   this.roles = (this.user && this.user.roles) || [];
    //   if (this.roles && this.roles.length > 0) {
    //     this.options = this.roles.map((role: Role, i: number) => {
    //       if (roleIndex !== null && i === roleIndex) {
    //         return {
    //           value: i,
    //           text: role.roleName,
    //           selected: true
    //         };
    //       } else {
    //         return {
    //           value: i,
    //           text: role.roleName
    //         };
    //       }
    //     });
    //     console.log(this.options)
    //
    //     const selectedRoleIndex = roleIndex !== null && roleIndex < this.roles.length ? roleIndex : 0;
    //     this.changeRole((this.roles[selectedRoleIndex] && this.roles[selectedRoleIndex].tasks) || []);
    //   }
    // } else {
    //   // Handle the case where 'user' is not present in localStorage
    // }
  }



  toggleSidebar() {
    this.isSidebarCollapsed = !this.isSidebarCollapsed;
  }

  getSidebarState() {
    return this.isSidebarCollapsed ? 'sidebar-collapse' : 'sidebar-open';
  }
  ngOnDestroy(): void {
    localStorage.setItem('selected_cats', JSON.stringify(this.active));
  }

  @HostListener('window:beforeunload', ['$event'])
  cleanIt($event: Event) {
    localStorage.removeItem('selected_cats');
  }


  toggleMenu(e: { stopPropagation: () => void; target: { parentNode: { className: string | string[]; classList: { add: (arg0: string) => any; remove: (arg0: string) => any; }; }; }; }) {
    e.stopPropagation();

    !e.target.parentNode.className.includes('menu-open')
        ? e.target.parentNode.classList.add('menu-open')
        : e.target.parentNode.classList.remove('menu-open');
  }

  findSuperTask(id: any) {
    for (let i = 0; i < this.superTasks.length; i++) {
      if (this.superTasks[i].id == id) {
        // console.log('Matched', this.superTasks[i].id, id);
        return true;
      }
    }
    return false;
  }


  createImageFromBlob(image: Blob) {
    let reader = new FileReader();
    reader.addEventListener('load', () => {
      this.userImage = reader.result;
    }, false);

    if (image) {
      reader.readAsDataURL(image);
    }

  }
  logout() {
    this.us.revokeToke().subscribe();
    localStorage.clear();
    this.active = [];
    this.router.navigate(['/login']);
  }



  changeRole(tasks: any[]) {
    console.log(tasks)
    this.tasks = tasks;
    this.superTasks = [];

    if (this.tasks && this.tasks.length > 0) {
      const uniqueSuperTasks = new Set<any>(this.tasks.map(task => task.superTask));
      this.superTasks = Array.from(uniqueSuperTasks).map(superTask => {
        console.log(superTask)
        return {
          id: superTask && superTask.id,
          name: superTask && superTask.taskName,
          subTasks: this.tasks
              .filter(task => task.superTask && task.superTask.id === superTask.id && task.isSubTask && task.isMenuItem)
              .map(subTask => ({ id: subTask.id, name: subTask.taskName, url: subTask.url }))

        };
      });
      console.log(this.superTasks)
    }
  }


  resetPassword() {

  }

    openModal(logout: string) {
        
    }
}
