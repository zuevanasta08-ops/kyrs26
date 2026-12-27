public class Main {
    public static void main(String[] args) {
        MarketDataSource m = new MarketDataSource(
                "M001", "Фондовая биржа", "ежедневно", "фондовый");
        FinancialReportSource f = new FinancialReportSource(
                "F002", "Бухгалтерские отчёты", "ежеквартально", "бухгалтерский");
        EconomicIndicatorSource e = new EconomicIndicatorSource(
                "E003", "Макроэкономика", "ежемесячно", "ВВП");

        DataSource[] sources = { m, f, e };

        System.out.println("■ getInfo() ■");
        for (DataSource s : sources) {
            System.out.println(s.getInfo());
        }

        System.out.println("\n■ toString() ■");
        for (DataSource s : sources) {
            System.out.println(s.toString());
        }

        System.out.println("\n■ fetchData() ■");
        for (DataSource s : sources) {
            s.fetchData();
        }

        System.out.println("\n■ equals / hashCode ■");
        MarketDataSource m2 = new MarketDataSource(
                "M001", "Другое имя", "другая частота", "фондовый");
        System.out.println("m.equals(m2): " + m.equals(m2));
        System.out.println("m.hashCode() == m2.hashCode(): "
                + (m.hashCode() == m2.hashCode()));
        System.out.println("m.equals(f): " + m.equals(f));

        System.out.println("\n■ clone ■");
        MarketDataSource clone = m.clone();
        System.out.println("Оригинал: " + m.getInfo());
        System.out.println("Клон:     " + clone.getInfo());
        System.out.println("clone != m: " + (clone != m));
        System.out.println("clone.equals(m): " + clone.equals(m));

        System.out.println("\n■ Интерфейс Reportable ■");
        Reportable[] reports = { m, f, e };
        for (Reportable r : reports) {
            System.out.println(r.generateReport());
        }

        System.out.println("\n■ Интерфейс Searchable ■");
        String[] keywords = { "Биржа", "ВВП", "отчёт" };
        for (DataSource s : sources) {
            for (String kw : keywords) {
                if (s.matches(kw)) {
                    System.out.println(s.getSourceName() + " содержит '" + kw + "'");
                }
            }
        }
    }
}