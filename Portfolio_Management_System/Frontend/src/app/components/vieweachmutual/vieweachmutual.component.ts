import { Component, EventEmitter, Input, OnInit, Output } from '@angular/core';
import { AvlMutualFund } from 'src/app/model/availablemutualfund';
import { MutualFund } from 'src/app/model/mutualfund';
import { SaleAsset } from 'src/app/model/saleasset';

@Component({
  selector: 'app-vieweachmutual',
  templateUrl: './vieweachmutual.component.html',
  styleUrls: ['./vieweachmutual.component.css'],
})
export class VieweachmutualComponent implements OnInit {
  @Output() addEvent = new EventEmitter();
  @Output() removeEvent = new EventEmitter();
  @Input() mutual: AvlMutualFund = {
    mutualId: 0,
    mutualFundName: '',
    mutualFundUnits: 0,
    currentPrice: 0,
    portfolioId: 0,
    id: 0,
    mfImg: '',
  };
  sales: SaleAsset = { assetName: '', soldUnits: 0, assetId: 0 };
  @Input() index: number = 0;
  assetSelected: boolean = false;

  constructor() {}

  ngOnInit(): void {}

  doOperation() {
    this.assetSelected = !this.assetSelected;
    if (this.assetSelected == true) {
      this.sales.assetName = this.mutual.mutualFundName;
      this.addEvent.emit(this.sales);
    } else {
      this.sales.soldUnits = 0;
      this.removeEvent.emit(this.sales.assetName);
    }
  }
}
