import java.math.BigDecimal;

public class Stock5_2 {
    private Long stockId;
    private String stockSymbol;
    private String companyName;
    private BigDecimal marketPrice;
    private BigDecimal previousPrice;
    private Integer quantity;

    public Stock5_2(Long stockId, String stockSymbol, String companyName,
                    BigDecimal marketPrice, BigDecimal previousPrice, Integer quantity) {
        this.stockId = stockId;
        this.stockSymbol = stockSymbol;
        this.companyName = companyName;
        this.marketPrice = marketPrice;
        this.previousPrice = previousPrice;
        this.quantity = quantity;
    }

    public Long getStockId() { return stockId; }
    public String getStockSymbol() { return stockSymbol; }
    public String getCompanyName() { return companyName; }
    public BigDecimal getMarketPrice() { return marketPrice; }
    public BigDecimal getPreviousPrice() { return previousPrice; }
    public Integer getQuantity() { return quantity; }
}