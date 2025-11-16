export class AvlStock {
  constructor(
    public id: number,
    public portfolioId: number,
    public stockId: number,
    public stockName: string,
    public currentPrice: number,
    public stockCount: number,
    public stockImg: string
  ) {}
}
