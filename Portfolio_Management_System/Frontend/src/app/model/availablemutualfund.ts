export class AvlMutualFund {
  constructor(
    public id: number,
    public portfolioId: number,
    public mutualId: number,
    public mutualFundName: string,
    public mutualFundUnits: number,
    public currentPrice: number,
    public mfImg: string
  ) {}
}
