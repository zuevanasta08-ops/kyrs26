import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class Main5_2 {
    public static void main(String[] args) {
        Customer5_2 c1 = new Customer5_2(1L, "Иван", "Иванов",
                "ivan@mail.ru", "+79990000001", "Оренбург");
        Customer5_2 c2 = new Customer5_2(2L, "Анна", "Петрова",
                "anna@mail.ru", "+79990000002", "Москва");

        Account5_2 a1 = new Account5_2(101L, 1L, "Текущий",
                BigDecimal.valueOf(10000), "RUB", "Active");
        Account5_2 a2 = new Account5_2(102L, 1L, "Сберегательный",
                BigDecimal.valueOf(5000), "RUB", "Active");
        Account5_2 a3 = new Account5_2(103L, 1L, "Инвестиционный",
                BigDecimal.valueOf(1000), "RUB", "Blocked");
        Account5_2 a4 = new Account5_2(201L, 2L, "Текущий",
                BigDecimal.valueOf(20000), "RUB", "Active");
        Account5_2 a5 = new Account5_2(202L, 2L, "Сберегательный",
                BigDecimal.ZERO, "RUB", "Closed");

        Transaction5_2 t1 = new Transaction5_2(1L, 101L, "Deposit",
                BigDecimal.valueOf(5000), LocalDateTime.now().minusDays(5), "Completed");
        Transaction5_2 t2 = new Transaction5_2(2L, 101L, "Withdrawal",
                BigDecimal.valueOf(1000), LocalDateTime.now().minusDays(4), "Completed");
        Transaction5_2 t3 = new Transaction5_2(3L, 102L, "Transfer",
                BigDecimal.valueOf(2000), LocalDateTime.now().minusMonths(1).minusDays(1), "Completed");
        Transaction5_2 t4 = new Transaction5_2(4L, 201L, "Purchase",
                BigDecimal.valueOf(7000), LocalDateTime.now().minusMonths(2), "Completed");
        Transaction5_2 t5 = new Transaction5_2(5L, 201L, "Sale",
                BigDecimal.valueOf(3000), LocalDateTime.now().minusMonths(2).minusDays(1), "Completed");
        Transaction5_2 t6 = new Transaction5_2(6L, 101L, "Purchase",
                BigDecimal.valueOf(1500), LocalDateTime.now().minusMonths(3).minusDays(1), "Completed");

        Investment5_2 i1 = new Investment5_2(1L, 1L, "Акции",
                BigDecimal.valueOf(10000), BigDecimal.valueOf(12000),
                LocalDateTime.now().minusMonths(4), "Active");
        Investment5_2 i2 = new Investment5_2(2L, 1L, "Облигации",
                BigDecimal.valueOf(5000), BigDecimal.valueOf(5500),
                LocalDateTime.now().minusMonths(2), "Active");
        Investment5_2 i3 = new Investment5_2(3L, 2L, "Акции",
                BigDecimal.valueOf(20000), BigDecimal.valueOf(18000),
                LocalDateTime.now().minusMonths(1), "Active");

        Stock5_2 s1 = new Stock5_2(1L, "AAPL", "Apple",
                BigDecimal.valueOf(150), BigDecimal.valueOf(140), 10);
        Stock5_2 s2 = new Stock5_2(2L, "GOOG", "Google",
                BigDecimal.valueOf(2800), BigDecimal.valueOf(2900), 2);
        Stock5_2 s3 = new Stock5_2(3L, "MSFT", "Microsoft",
                BigDecimal.valueOf(300), BigDecimal.valueOf(300), 5);

        Portfolio5_2 p1 = new Portfolio5_2(1L, 1L, List.of(s1, s2),
                BigDecimal.valueOf(5000), LocalDateTime.now().minusMonths(1));
        Portfolio5_2 p2 = new Portfolio5_2(2L, 2L, List.of(s2, s3),
                BigDecimal.valueOf(6000), LocalDateTime.now().minusMonths(2));

        FinancialAnalyticsService5_2 service = new FinancialAnalyticsService5_2(
                List.of(c1, c2),
                List.of(a1, a2, a3, a4, a5),
                List.of(t1, t2, t3, t4, t5, t6),
                List.of(i1, i2, i3),
                List.of(s1, s2, s3),
                List.of(p1, p2));

        service.task1();
        service.task2();
        service.task3();
        service.task4();
        service.task5();
        service.task6();
        service.task7();
        service.task8();
        service.task9();
        service.task10();
    }
}