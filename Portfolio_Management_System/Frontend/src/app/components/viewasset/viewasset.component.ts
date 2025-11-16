import { Component, OnInit } from '@angular/core';
import { AssetSaleResponse } from 'src/app/model/assetSaleResponse';
import { AvlMutualFund } from 'src/app/model/availablemutualfund';
import { AvlStock } from 'src/app/model/availablestock';
import { MutualFund } from 'src/app/model/mutualfund';
import { Portfolio } from 'src/app/model/portfolio';
import { StockDetail } from 'src/app/model/stockdetail';
import { CalculatenetworthserviceService } from 'src/app/services/calculatenetworthservice.service';
import { LoginService } from 'src/app/services/login.service';
import { MutualfundserviceService } from 'src/app/services/mutualfundservice.service';
import { StockserviceService } from 'src/app/services/stockservice.service';

@Component({
  selector: 'app-viewasset',
  templateUrl: './viewasset.component.html',
  styleUrls: ['./viewasset.component.css'],
})
export class ViewassetComponent implements OnInit {
  balance: Number = 0;
  token: string | null = '';
  render: boolean = false;
  portfolioResponse: Portfolio = {
    networth: 0,
    stock: [],
    mutualFund: [],
  };

  mutualFundl: AvlMutualFund[] = [];
  stockDetailList1: AvlStock[] = [];

  constructor(
    private calculatedNetService: CalculatenetworthserviceService,
    private loginService: LoginService,
    private mfservice: MutualfundserviceService,
    private sdService: StockserviceService
  ) {}

  ngOnInit(): void {
    this.getNetWorth();
    this.getAsset();
    this.render = true;
  }
  getNetWorth() {
    this.token = this.loginService.getToken();
    if (this.token != null) {
      this.calculatedNetService.getAsset().subscribe({
        next: (data: Portfolio) => {
          console.log(data);
          console.log('data recived');
          this.balance = data.networth;
          this.render = true;
        },
        error: (error: any) => {
          console.log(error);
          console.log('error!!');
        },
      });
    }
  }

  getAsset() {
    this.token = this.loginService.getToken();
    if (this.token != null) {
      this.calculatedNetService.getAsset().subscribe({
        next: (data: Portfolio) => {
          console.log(data);
          this.portfolioResponse = data;
          this.updateStockDetailList();
          this.updateMutualFundList();
        },
        error: (error: any) => {
          console.log(error);
        },
      });
    }
  }

  updateMutualFundList() {
    this.mutualFundl = this.portfolioResponse.mutualFund;
    for (let i = 0; i < this.mutualFundl.length; i++) {
      this.token = this.loginService.getToken();
      if (this.token != null) {
        this.mfservice
          .getCurrentMutualFund(this.mutualFundl[i].mutualId)
          .subscribe({
            next: (data: MutualFund) => {
              console.log(data);
              if (this.mutualFundl[i].mutualId == data.mutualFundId) {
                this.mutualFundl[i].currentPrice = data.mutualFundValue;
                this.mutualFundl[i].mutualFundName = data.mutualFundName;
              }
            },
            error: (error: any) => {
              console.log(error);
            },
          });
      }
    }
  }

  updateStockDetailList() {
    this.stockDetailList1 = this.portfolioResponse.stock;
    for (let i = 0; i < this.stockDetailList1.length; i++) {
      this.token = this.loginService.getToken();
      if (this.token != null) {
        this.sdService
          .getStockDetails(this.stockDetailList1[i].stockId)
          .subscribe({
            next: (data: StockDetail) => {
              console.log(data);
              if (this.stockDetailList1[i].stockId == data.stockId) {
                this.stockDetailList1[i].currentPrice = data.stockValue;
                this.stockDetailList1[i].stockName = data.stockName;
              }
            },
            error: (error: any) => {
              console.log(error);
            },
          });
      }
    }
  }
}
