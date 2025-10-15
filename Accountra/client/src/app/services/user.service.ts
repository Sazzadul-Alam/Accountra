import {Injectable} from '@angular/core';
import {HttpClient, HttpParams} from '@angular/common/http';
import {User} from 'src/app/login/User';
import ApiEndpoint from './ApiEndpoint';

@Injectable({
  providedIn: "root"
})
export class UserService {

  currentId: any;

  constructor(private httpClient: HttpClient) {
  }


  updateUserStatus(user:any) {

    return this.httpClient.post(
        `${ApiEndpoint.baseURL}/user/update/status?userId=${user.id}&status=${user.status}&reason=${user.reason}`,
        {}
    );
  }

  approveUser(id:any, status:any, reason:any) {
    return this.httpClient.post(
        `${ApiEndpoint.baseURL}/user/status?tempId=${id}&status=${status}&reason=${reason}`,
        {}
    );
  }

  getUsers(status:any) {
    return this.httpClient.get<User[]>(`${ApiEndpoint.baseURL}/user/list`, {
      params: {status}
    });
  }
  getRoles(status:any) {
    return this.httpClient.get(`${ApiEndpoint.baseURL}/role/active`);
  }

  approvalPendingList() {
    return this.httpClient.get(`${ApiEndpoint.baseURL}/user/newUser`);
  }


  login(user:any) {

    console.log("================================");
    const headers = {'Authorization': `Basic ${btoa("client:secret")}`,'Content-type': 'application/x-www-form-urlencoded'}
    let param = new HttpParams().set('username', user.username).set('password', user.password).set('grant_type', user.grant_type);
    return this.httpClient.post(`${ApiEndpoint.OAUTH_TOKEN}`,param,{headers});
  }


  userDetail(user:any) {
    return this.httpClient.get(`${ApiEndpoint.baseURL}/user/info`);
  }

  getUserById(userId: number) {
    return this.httpClient.get(
        `${ApiEndpoint.baseURL}/user/findById/${userId}`
    );
  }

  updateUser(user: any) {
    return this.httpClient.post(`${ApiEndpoint.baseURL}/user/update`, user);
  }

  addUser(user: User) {
    return this.httpClient.post(`${ApiEndpoint.baseURL}/user/add`, user);
  }

  getUserRegion(id:any) {
    return this.httpClient.get(`${ApiEndpoint.baseURL}/region/user/${id}`);
  }

  checkUniqueLoginId(id:any) {
    return this.httpClient.get(`${ApiEndpoint.baseURL}/user/checkExistOrNot?userLogId=${id}`)
  }

  checkUniqueEmpId(id:any) {
    return this.httpClient.get(`${ApiEndpoint.baseURL}/user/checkExistOrNot/empId?userEmpId=${id}`)
  }

  saveUserImage(image:any) {
    return this.httpClient.get(
        `${ApiEndpoint.baseURL}/file/uploadUserProfile`,
        image
    );
  }

  resetPassword(currentPassword:any, newPassword:any, confirmPassword:any) {
    return this.httpClient.post(`${ApiEndpoint.baseURL}/user/changePassword`,
        {
          currentPassword: currentPassword,
          newPassword: newPassword,
          confirmPassword: confirmPassword
        })
  }

  imageUpload(loginid:any, tempid:any, file:any) {
    return this.httpClient.post(`${ApiEndpoint.baseURL}/file/upload?id=${loginid}&tempId=${tempid}`, file)
  }

  getUserImage(path:string){
    return this.httpClient.get(`${ApiEndpoint.baseURL}/file/download?filePath=${path}`,{ responseType: 'blob' })
  }

  recoverPassword(body:any) {
    return this.httpClient.post(`${ApiEndpoint.baseURL}/user/forgetPassword`, body)
  }

  userEditedinfo(id:any) {
    return this.httpClient.get(`${ApiEndpoint.baseURL}/user/editHistory?tempId=${id}`,)
  }

  getCaoList(list: any[]) {
    if (list.length) {
      return this.httpClient.get(`${ApiEndpoint.baseURL}/user/listOfCao?regionId=${list}`)
    }
    return this.httpClient.get(`${ApiEndpoint.baseURL}/user/listOfCao`)
  }

  validatePassword(password:any) {
    const params = new FormData()
    params.append("password",password)
    return this.httpClient.post(`${ApiEndpoint.baseURL}/user/validatePassword`,params)
  }

  revokeToke(){
    return this.httpClient.get(`${ApiEndpoint.oauthBaseURL}/logout/revoke-token`)
  }

}
