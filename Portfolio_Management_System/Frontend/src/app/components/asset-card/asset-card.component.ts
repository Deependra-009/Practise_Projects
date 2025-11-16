import { Component, Input, OnInit } from '@angular/core';
import { AvlStock } from 'src/app/model/availablestock';
import { AssetDataResponse } from '../../model/assetDataResponse';
import { StockDetail } from '../../model/stockdetail';
import { AssetDataService } from '../../services/assestDataService.service';

@Component({
  selector: 'app-asset-card',
  templateUrl: './asset-card.component.html',
  styleUrls: ['./asset-card.component.css'],
})
export class AssetCardComponent implements OnInit {
  stocklogo: string = '';
  constructor(private dataService: AssetDataService) {}
  @Input() stockInput: AvlStock = {
    stockId: 0,
    stockName: '',
    currentPrice: 0,
    id: 0,
    stockImg:'',
    portfolioId: 0,
    stockCount: 0,
  };
  @Input() name: string = '';

  ngOnInit(): void {
  }
}
