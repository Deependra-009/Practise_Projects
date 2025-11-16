//response schema for rest api
export class StockDetail {
  constructor(
    public stockId: number,
    public stockName: string,
    public stockValue: number,
    public stockImg: string
  ) {}
}
