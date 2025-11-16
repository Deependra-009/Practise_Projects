import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { AssetDataResponse } from '../model/assetDataResponse';

@Injectable({
  providedIn: 'root',
})
export class AssetDataService {
  constructor(private http: HttpClient) {}
  getAssetData(name: string) {
    let options = {
      headers: {
        Authorization: 'Bearer ' + 'sk_fec27442c40f108717c41268f046aa0c',
      },
    };
    return this.http.get<AssetDataResponse>(
      `https://company.clearbit.com/v1/domains/find?name=` + name,
      options
    );
  }
}
