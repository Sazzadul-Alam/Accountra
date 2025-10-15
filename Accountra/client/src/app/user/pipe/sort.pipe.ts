import {Pipe, PipeTransform} from '@angular/core';
import {orderBy, sortBy} from "lodash";

@Pipe({
  name: 'sort'
})

export class SortPipe implements PipeTransform {

  transform(user: any[], order = '', column: string = ''): any[] {
    if (!user || order === '' || !order) { return user; } // no array
    if (!column || column === '') { return sortBy(user); } // sort 1d array
    if (user.length <= 1) { return user; } // array with only one item
    return orderBy(user, [column], [order as 'asc' | 'desc']);
  }



}
