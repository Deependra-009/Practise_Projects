import { Component, OnInit } from '@angular/core';
import { AvlMutualFund } from 'src/app/model/availablemutualfund';
import { AvlStock } from 'src/app/model/availablestock';
import { MutualFund } from 'src/app/model/mutualfund';
import { StockDetail } from 'src/app/model/stockdetail';
import { LoginService } from 'src/app/services/login.service';
import { MutualfundserviceService } from 'src/app/services/mutualfundservice.service';
import { StockserviceService } from 'src/app/services/stockservice.service';

@Component({
  selector: 'app-allassetprice',
  templateUrl: './allassetprice.component.html',
  styleUrls: ['./allassetprice.component.css'],
})
export class AllassetpriceComponent implements OnInit {
  token: string | null = '';
  allMutualFund: MutualFund[] = [];
  allStock: StockDetail[] = [];
  constructor(
    private loginService: LoginService,
    private mfservice: MutualfundserviceService,
    private sdService: StockserviceService
  ) {}

  ngOnInit(): void {
    this.getAllMutualFundDetails();
    this.getAllStockDetail();
  }

  getAllMutualFundDetails() {
    this.token = this.loginService.getToken();
    if (this.token != null) {
      this.mfservice.getAllMutualFund().subscribe({
        next: (data: MutualFund[]): void => {
          console.log(data);
          this.allMutualFund = data;
        },
        error: (error: any) => {
          console.log(error);
        },
      });
    }
  }

  getAllStockDetail() {
    this.token = this.loginService.getToken();
    if (this.token != null) {
      this.sdService.getAllStockDetails().subscribe({
        next: (data: StockDetail[]) => {
          console.log(data);
          this.allStock = data;
        },
        error: (error: any) => {
          console.log(error);
        },
      });
    }
  }
}
