import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class FinancialAnalyticsService5_2 {
    private List<Customer5_2> customers;
    private List<Account5_2> accounts;
    private List<Transaction5_2> transactions;
    private List<Investment5_2> investments;
    private List<Stock5_2> stocks;
    private List<Portfolio5_2> portfolios;

    public FinancialAnalyticsService5_2(List<Customer5_2> customers,
                                        List<Account5_2> accounts,
                                        List<Transaction5_2> transactions,
                                        List<Investment5_2> investments,
                                        List<Stock5_2> stocks,
                                        List<Portfolio5_2> portfolios) {
        this.customers = customers;
        this.accounts = accounts;
        this.transactions = transactions;
        this.investments = investments;
        this.stocks = stocks;
        this.portfolios = portfolios;
    }

    public void task1() {
        System.out.println("■ Задание 1 ■");
        Map<Long, Long> activeCount = accounts.stream()
                .filter(a -> "Active".equals(a.getStatus()))
                .collect(Collectors.groupingBy(Account5_2::getCustomerId, Collectors.counting()));
        Map<Long, BigDecimal> totalBalance = accounts.stream()
                .filter(a -> "Active".equals(a.getStatus()))
                .collect(Collectors.groupingBy(Account5_2::getCustomerId,
                        Collectors.reducing(BigDecimal.ZERO, Account5_2::getBalance, BigDecimal::add)));
        for (Customer5_2 c : customers) {
            System.out.println(c.getFirstName() + " " + c.getLastName()
                    + " | активных счетов: " + activeCount.getOrDefault(c.getCustomerId(), 0L)
                    + " | общий баланс: " + totalBalance.getOrDefault(c.getCustomerId(), BigDecimal.ZERO));
        }
    }

    public void task2() {
        System.out.println("■ Задание 2 ■");
        Map<String, Long> countByType = transactions.stream()
                .collect(Collectors.groupingBy(Transaction5_2::getTransactionType, Collectors.counting()));
        Map<String, BigDecimal> sumByType = transactions.stream()
                .collect(Collectors.groupingBy(Transaction5_2::getTransactionType,
                        Collectors.reducing(BigDecimal.ZERO, Transaction5_2::getAmount, BigDecimal::add)));
        for (String type : countByType.keySet()) {
            System.out.println("Тип: " + type
                    + " | количество: " + countByType.get(type)
                    + " | сумма: " + sumByType.getOrDefault(type, BigDecimal.ZERO));
        }
    }

    public void task3() {
        System.out.println("■ Задание 3 ■");
        LocalDateTime monthAgo = LocalDateTime.now().minusMonths(1);
        Set<Long> accountIds = transactions.stream()
                .filter(t -> t.getTransactionDate().isAfter(monthAgo))
                .map(Transaction5_2::getAccountId)
                .collect(Collectors.toSet());
        for (Customer5_2 c : customers) {
            double avg = accounts.stream()
                    .filter(a -> a.getCustomerId().equals(c.getCustomerId()))
                    .filter(a -> accountIds.contains(a.getAccountId()))
                    .mapToDouble(a -> a.getBalance().doubleValue())
                    .average()
                    .orElse(0.0);
            System.out.printf("Клиент: %s %s | средний баланс за месяц: %.2f%n",
                    c.getFirstName(), c.getLastName(), avg);
        }
    }

    public void task4() {
        System.out.println("■ Задание 4 ■");
        Map<String, BigDecimal> sumByType = investments.stream()
                .collect(Collectors.groupingBy(Investment5_2::getInvestmentType,
                        Collectors.reducing(BigDecimal.ZERO, Investment5_2::getInvestmentAmount, BigDecimal::add)));
        Map<String, Set<Long>> customersByType = investments.stream()
                .collect(Collectors.groupingBy(Investment5_2::getInvestmentType,
                        Collectors.mapping(Investment5_2::getCustomerId, Collectors.toSet())));
        for (String type : sumByType.keySet()) {
            System.out.println("Тип инвестиции: " + type
                    + " | сумма: " + sumByType.get(type)
                    + " | клиентов: " + customersByType.get(type).size());
        }
    }

    public void task5() {
        System.out.println("■ Задание 5 ■");
        LocalDateTime quarterAgo = LocalDateTime.now().minusMonths(3);
        portfolios.stream()
                .filter(p -> p.getLastUpdated().isAfter(quarterAgo))
                .forEach(p -> {
                    BigDecimal current = p.getStocks().stream()
                            .map(s -> s.getMarketPrice().multiply(BigDecimal.valueOf(s.getQuantity())))
                            .reduce(BigDecimal.ZERO, BigDecimal::add);
                    BigDecimal profit = current.subtract(p.getTotalValue());
                    System.out.println("Портфель " + p.getPortfolioId()
                            + " | доход/убыток: " + profit);
                });
    }

    public void task6() {
        System.out.println("■ Задание 6 ■");
        for (Customer5_2 c : customers) {
            BigDecimal profit = portfolios.stream()
                    .filter(p -> p.getCustomerId().equals(c.getCustomerId()))
                    .map(p -> p.getStocks().stream()
                            .map(s -> s.getMarketPrice().multiply(BigDecimal.valueOf(s.getQuantity())))
                            .reduce(BigDecimal.ZERO, BigDecimal::add)
                            .subtract(p.getTotalValue()))
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            System.out.println("Клиент: " + c.getFirstName() + " " + c.getLastName()
                    + " | прибыль/убыток: " + profit);
        }
    }

    public void task7() {
        System.out.println("■ Задание 7 ■");
        Map<String, Double> avgProfit = investments.stream()
                .collect(Collectors.groupingBy(Investment5_2::getInvestmentType,
                        Collectors.averagingDouble(i -> i.getCurrentValue()
                                .subtract(i.getInvestmentAmount()).doubleValue())));
        avgProfit.forEach((type, value) ->
                System.out.printf("Тип инвестиции: %s | средняя доходность: %.2f%n", type, value));
    }

    public void task8() {
        System.out.println("■ Задание 8 ■");
        Stock5_2 maxStock = stocks.stream()
                .max(Comparator.comparing((Stock5_2 s) -> s.getMarketPrice().subtract(s.getPreviousPrice())))
                .orElse(null);
        Stock5_2 minStock = stocks.stream()
                .min(Comparator.comparing((Stock5_2 s) -> s.getMarketPrice().subtract(s.getPreviousPrice())))
                .orElse(null);
        if (maxStock != null && minStock != null) {
            System.out.println("Максимальное изменение: " + maxStock.getStockSymbol()
                    + " " + maxStock.getMarketPrice().subtract(maxStock.getPreviousPrice()));
            System.out.println("Минимальное изменение: " + minStock.getStockSymbol()
                    + " " + minStock.getMarketPrice().subtract(minStock.getPreviousPrice()));
            for (Customer5_2 c : customers) {
                boolean hasMax = portfolios.stream()
                        .filter(p -> p.getCustomerId().equals(c.getCustomerId()))
                        .flatMap(p -> p.getStocks().stream())
                        .anyMatch(s -> s.getStockId().equals(maxStock.getStockId()));
                boolean hasMin = portfolios.stream()
                        .filter(p -> p.getCustomerId().equals(c.getCustomerId()))
                        .flatMap(p -> p.getStocks().stream())
                        .anyMatch(s -> s.getStockId().equals(minStock.getStockId()));
                if (hasMax) {
                    System.out.println("Клиент " + c.getFirstName() + " " + c.getLastName()
                            + " инвестировал в акцию с максимальным изменением: " + maxStock.getStockSymbol());
                }
                if (hasMin) {
                    System.out.println("Клиент " + c.getFirstName() + " " + c.getLastName()
                            + " инвестировал в акцию с минимальным изменением: " + minStock.getStockSymbol());
                }
            }
        }
    }

    public void task9() {
        System.out.println("■ Задание 9 ■");
        Map<Long, Long> accountToCustomer = accounts.stream()
                .collect(Collectors.toMap(Account5_2::getAccountId, Account5_2::getCustomerId));
        LocalDateTime threeMonthsAgo = LocalDateTime.now().minusMonths(3);
        Map<Long, Map<String, Long>> counts = transactions.stream()
                .filter(t -> t.getTransactionDate().isAfter(threeMonthsAgo))
                .filter(t -> "Purchase".equals(t.getTransactionType()) || "Sale".equals(t.getTransactionType()))
                .collect(Collectors.groupingBy(t -> accountToCustomer.get(t.getAccountId()),
                        Collectors.groupingBy(Transaction5_2::getTransactionType, Collectors.counting())));
        for (Customer5_2 c : customers) {
            Map<String, Long> cmap = counts.getOrDefault(c.getCustomerId(), Map.of());
            System.out.println("Клиент: " + c.getFirstName() + " " + c.getLastName()
                    + " | куплено: " + cmap.getOrDefault("Purchase", 0L)
                    + " | продано: " + cmap.getOrDefault("Sale", 0L));
        }
    }

    public void task10() {
        System.out.println("■ Задание 10 ■");
        Map<String, Double> avgByType = accounts.stream()
                .collect(Collectors.groupingBy(Account5_2::getAccountType,
                        Collectors.averagingDouble(a -> a.getBalance().doubleValue())));
        avgByType.forEach((type, value) ->
                System.out.printf("Тип счёта: %s | средний баланс: %.2f%n", type, value));
        String maxType = avgByType.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("");
        String minType = avgByType.entrySet().stream()
                .min(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("");
        System.out.println("Наибольший средний баланс: " + maxType);
        System.out.println("Наименьший средний баланс: " + minType);
    }
}