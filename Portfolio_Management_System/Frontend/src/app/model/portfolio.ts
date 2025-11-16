import { AvlMutualFund } from './availablemutualfund';
import { AvlStock } from './availablestock';
import { MutualFund } from './mutualfund';
import { StockDetail } from './stockdetail';

//response schema for rest api
export class Portfolio {
  constructor(
    public networth: Number,
    public stock: AvlStock[],
    public mutualFund: AvlMutualFund[]
  ) {}
}
