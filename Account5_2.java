import java.math.BigDecimal;

public class Account5_2 {
    private Long accountId;
    private Long customerId;
    private String accountType;
    private BigDecimal balance;
    private String currency;
    private String status;

    public Account5_2(Long accountId, Long customerId, String accountType,
                      BigDecimal balance, String currency, String status) {
        this.accountId = accountId;
        this.customerId = customerId;
        this.accountType = accountType;
        this.balance = balance;
        this.currency = currency;
        this.status = status;
    }

    public Long getAccountId() { return accountId; }
    public Long getCustomerId() { return customerId; }
    public String getAccountType() { return accountType; }
    public BigDecimal getBalance() { return balance; }
    public String getCurrency() { return currency; }
    public String getStatus() { return status; }
}