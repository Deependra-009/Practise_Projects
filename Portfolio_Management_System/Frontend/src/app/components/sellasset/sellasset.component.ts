import { Component, OnInit } from '@angular/core';
import { AssetSaleResponse } from 'src/app/model/assetSaleResponse';
import { AvlMutualFund } from 'src/app/model/availablemutualfund';
import { AvlStock } from 'src/app/model/availablestock';
import { MutualFund } from 'src/app/model/mutualfund';
import { Portfolio } from 'src/app/model/portfolio';
import { SaleAsset } from 'src/app/model/saleasset';
import { StockDetail } from 'src/app/model/stockdetail';
import { CalculatenetworthserviceService } from 'src/app/services/calculatenetworthservice.service';
import { LoginService } from 'src/app/services/login.service';
import { MutualfundserviceService } from 'src/app/services/mutualfundservice.service';
import { StockserviceService } from 'src/app/services/stockservice.service';

@Component({
  selector: 'app-sellasset',
  templateUrl: './sellasset.component.html',
  styleUrls: ['./sellasset.component.css'],
})
export class SellassetComponent implements OnInit {
  constructor(
    private calculatedNetService: CalculatenetworthserviceService,
    private loginService: LoginService,
    private mfservice: MutualfundserviceService,
    private sdService: StockserviceService
  ) {}

  sell: boolean = false;
  message: string = '';
  saleAsset: SaleAsset = {
    assetName: '',
    soldUnits: 0,
    assetId: 0,
  };
  panelOpenState = false;
  token: string | null = '';
  mutualFundl: AvlMutualFund[] = [];
  stockDetailList1: AvlStock[] = [];
  assetSaleResponse: string = '';
  portfolioResponse: Portfolio = { networth: 0, stock: [], mutualFund: [] };
  currentMfPrice: AvlMutualFund = {
    id: 0,
    mutualFundName: '',
    portfolioId: 0,
    currentPrice: 0,
    mutualId: 0,
    mutualFundUnits: 0,
    mfImg: '',
  };
  currentStockPrice: AvlStock = {
    stockId: 0,
    stockName: '',
    currentPrice: 0,
    id: 0,
    portfolioId: 0,
    stockCount: 0,
    stockImg: '',
  };

  ngOnInit(): void {
    this.getAsset();
  }

  sellAsset() {
    this.token = this.loginService.getToken();
    if (this.token != null) {
      this.calculatedNetService.sellAsset(this.saleAsset).subscribe({
        next: (data: any) => {
          console.log(data);
          this.assetSaleResponse = data.status;
          this.sell = true;
          this.getAsset();
          this.saleAsset = {
            assetName: '',
            soldUnits: 0,
            assetId: 0,
          };
        },
        error: (error: any) => {
          console.log(error);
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

  add(e: SaleAsset) {
    if (e.soldUnits <= 0) {
      alert("You can't sell 0 units");
    }
    this.saleAsset = e;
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
