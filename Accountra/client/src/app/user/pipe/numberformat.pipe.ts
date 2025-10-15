import {Pipe, PipeTransform} from '@angular/core';

@Pipe({
  name: 'numberformat'
})
export class NumberformatPipe implements PipeTransform {

  transform(value: any, ...args: any[]): any {
    if(value==='NaN' || value===NaN ) return '0.00';
    else if(value==='' || value===null || value==='null') return '-';
    else return value;
  }

}
