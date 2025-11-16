import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { LoginService } from './login.service';
import { SD_URL } from './../app.constants';
import { StockDetail } from '../model/stockdetail';
import { AssetDataService } from './assestDataService.service';

@Injectable({
  providedIn: 'root',
})
export class StockserviceService {
  constructor(private http: HttpClient, private loginService: LoginService, private dataService: AssetDataService) {}

  getAllStockDetails() {
    let token = this.loginService.getToken();
    let options = {
      headers: { Authorization: 'Bearer ' + token },
    };
    return this.http.get<StockDetail[]>(
      `${SD_URL}/dailyshareprice/getAllStock`,
      options
    );
  }

  getStockDetails(stockId: Number) {
    let token = this.loginService.getToken();
    let options = {
      headers: { Authorization: 'Bearer ' + token },
    };
    let data = this.dataService.getAssetData
    return this.http.get<StockDetail>(
      `${SD_URL}/dailyshareprice/getParticularStock/${stockId}`,
      options
    );
  }
}
