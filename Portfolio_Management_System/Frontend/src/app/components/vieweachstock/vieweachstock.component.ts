import { Component, EventEmitter, Input, OnInit, Output } from '@angular/core';
import { AvlStock } from 'src/app/model/availablestock';
import { SaleAsset } from 'src/app/model/saleasset';

@Component({
  selector: 'app-vieweachstock',
  templateUrl: './vieweachstock.component.html',
  styleUrls: ['./vieweachstock.component.css'],
})
export class VieweachstockComponent implements OnInit {
  @Output() addEvent = new EventEmitter();
  @Output() removeEvent = new EventEmitter();
  @Input() stock: AvlStock = {
    id: 0,
    portfolioId: 0,
    stockCount: 10,
    currentPrice: 0,
    stockId: 0,
    stockName: '',
    stockImg: '',
  };
  sales: SaleAsset = { assetName: '', soldUnits: 0, assetId: 0 };
  assetSelected: boolean = false;
  @Input() index: number = 0;

  constructor() {}

  ngOnInit(): void {}

  doOperation() {
    this.assetSelected = !this.assetSelected;
    if (this.assetSelected == true) {
      let units = prompt('Please Enter units to sell');
      if (this.stock.stockCount >= Number(units)) {
        this.sales.assetName = this.stock.stockName;
        this.sales.assetId = this.stock.stockId;
        this.sales.soldUnits = Number(units);
        this.addEvent.emit(this.sales);
      } else {
        alert('You cannot sell more stocks than you own');
      }
    } else {
      this.sales.soldUnits = 0;
      this.removeEvent.emit(this.sales.assetName);
    }
  }
}
