import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { LoginService } from './login.service';
import { MF_URL } from './../app.constants';
import { AvlMutualFund } from '../model/availablemutualfund';
import { MutualFund } from '../model/mutualfund';

@Injectable({
  providedIn: 'root',
})
export class MutualfundserviceService {
  constructor(private http: HttpClient, private loginService: LoginService) {}

  getAllMutualFund() {
    let token = this.loginService.getToken();
    let options = {
      headers: { Authorization: 'Bearer ' + token },
    };
    return this.http.get<MutualFund[]>(
      `${MF_URL}/dailymutualfund/getAllMutualFunds`,
      options
    );
  }

  getCurrentMutualFund(mutualFundId: Number) {
    let token = this.loginService.getToken();
    let options = {
      headers: { Authorization: 'Bearer ' + token },
    };
    return this.http.get<MutualFund>(
      `${MF_URL}/dailymutualfund/getParticularMutualFundDetail/${mutualFundId}`,
      options
    );
  }
}
