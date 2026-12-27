import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transaction5_2 {
    private Long transactionId;
    private Long accountId;
    private String transactionType;
    private BigDecimal amount;
    private LocalDateTime transactionDate;
    private String status;

    public Transaction5_2(Long transactionId, Long accountId, String transactionType,
                          BigDecimal amount, LocalDateTime transactionDate, String status) {
        this.transactionId = transactionId;
        this.accountId = accountId;
        this.transactionType = transactionType;
        this.amount = amount;
        this.transactionDate = transactionDate;
        this.status = status;
    }

    public Long getTransactionId() { return transactionId; }
    public Long getAccountId() { return accountId; }
    public String getTransactionType() { return transactionType; }
    public BigDecimal getAmount() { return amount; }
    public LocalDateTime getTransactionDate() { return transactionDate; }
    public String getStatus() { return status; }
}