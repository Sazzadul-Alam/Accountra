import {Pipe, PipeTransform} from '@angular/core';

@Pipe({
  name: 'filter_array',
})

export class Filter_arrayPipe implements PipeTransform {

  transform(user: any[], searchTerm: string, searchKey: any[] = []): any[] {
    if (!user || !searchTerm) {
      return user;
    }

    searchTerm = searchTerm.trim()

    return user.filter(u => {
      let searchStatus = false;
      if (searchKey.length <= 0) {
        Object.keys(u).forEach(key => {
          searchStatus = searchStatus || (u && (u[key] + '').toUpperCase().indexOf(searchTerm.toUpperCase()) >= 0) || !searchTerm;
        });
      } else {
        searchKey.forEach(key => {
          searchStatus = searchStatus || (u && u[key] && (u[key] + '').toUpperCase().indexOf(searchTerm.toUpperCase()) >= 0) || !searchTerm;
        });
      }
      return searchStatus;
    });
  }

}
