import {Injectable, NgZone} from '@angular/core';
import {MatSnackBar, MatSnackBarModule} from '@angular/material/snack-bar';
import {BehaviorSubject} from "rxjs";
declare var $: any;

@Injectable({
  providedIn: 'root'
})
export class AlertService {
  private _loading = new BehaviorSubject<boolean>(false);
  public readonly loading$ = this._loading.asObservable();

  constructor(private snackBar: MatSnackBar) {}

  loading() {
    this._loading.next(true);
  }

  closeAlert() {
    this._loading.next(false);
    this.snackBar.dismiss();
  }

  showError(error:any) {
    this.closeAlert();
    this.toast('error', 'An error occurred');
  }
  showWrong(error:any) {
    this.closeAlert();
    this.toast('error', 'Enter Correct Password');
  }
  bankNotSelected(error:any) {
    this.closeAlert();
    this.toast('error', 'Please select a bank');
  }
  showSuccess(error:any) {
    this.closeAlert();
    this.toast('success', 'An Successfully occurred');
  }


  toast(type:'success'|'error'|'info', message:string) {
    this.snackBar.open(message, 'Close', {
      duration: 1000,
      horizontalPosition: 'left',
      verticalPosition: 'bottom'
    });
  }


}
