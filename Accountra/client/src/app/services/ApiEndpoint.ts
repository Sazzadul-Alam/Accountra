import {environment} from '../../environments/environment';

export default class ApiEndpoint {
  public static baseURL = `${environment.baseUrl}`;
  public static oauthBaseURL = `${environment.authBaseUrl}`;
  public static OAUTH_TOKEN = `${ApiEndpoint.oauthBaseURL}/oauth/token`;

}
