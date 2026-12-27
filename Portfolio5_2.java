import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class Portfolio5_2 {
    private Long portfolioId;
    private Long customerId;
    private List<Stock5_2> stocks;
    private BigDecimal totalValue;
    private LocalDateTime lastUpdated;

    public Portfolio5_2(Long portfolioId, Long customerId, List<Stock5_2> stocks,
                        BigDecimal totalValue, LocalDateTime lastUpdated) {
        this.portfolioId = portfolioId;
        this.customerId = customerId;
        this.stocks = stocks;
        this.totalValue = totalValue;
        this.lastUpdated = lastUpdated;
    }

    public Long getPortfolioId() { return portfolioId; }
    public Long getCustomerId() { return customerId; }
    public List<Stock5_2> getStocks() { return stocks; }
    public BigDecimal getTotalValue() { return totalValue; }
    public LocalDateTime getLastUpdated() { return lastUpdated; }
}