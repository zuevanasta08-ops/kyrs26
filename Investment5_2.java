import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Investment5_2 {
    private Long investmentId;
    private Long customerId;
    private String investmentType;
    private BigDecimal investmentAmount;
    private BigDecimal currentValue;
    private LocalDateTime investmentDate;
    private String status;

    public Investment5_2(Long investmentId, Long customerId, String investmentType,
                         BigDecimal investmentAmount, BigDecimal currentValue,
                         LocalDateTime investmentDate, String status) {
        this.investmentId = investmentId;
        this.customerId = customerId;
        this.investmentType = investmentType;
        this.investmentAmount = investmentAmount;
        this.currentValue = currentValue;
        this.investmentDate = investmentDate;
        this.status = status;
    }

    public Long getInvestmentId() { return investmentId; }
    public Long getCustomerId() { return customerId; }
    public String getInvestmentType() { return investmentType; }
    public BigDecimal getInvestmentAmount() { return investmentAmount; }
    public BigDecimal getCurrentValue() { return currentValue; }
    public LocalDateTime getInvestmentDate() { return investmentDate; }
    public String getStatus() { return status; }
}