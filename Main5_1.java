public class Main5_1 {
    public static void main(String[] args) {
        SourceCatalog5_1 catalog = new SourceCatalog5_1();

        MarketDataSource m1 = new MarketDataSource(
                "M001", "Фондовая биржа", "ежедневно", "фондовый");
        FinancialReportSource f1 = new FinancialReportSource(
                "F002", "Бухгалтерские отчёты", "ежеквартально", "бухгалтерский");
        EconomicIndicatorSource e1 = new EconomicIndicatorSource(
                "E003", "Макроэкономика", "ежемесячно", "ВВП");
        MarketDataSource mDuplicate = new MarketDataSource(
                "M001", "Дубликат биржи", "ежедневно", "фондовый");

        System.out.println("■ Добавление элементов ■");
        catalog.add(m1);
        catalog.add(f1);
        catalog.add(e1);
        catalog.add(mDuplicate);

        catalog.printAll();
        catalog.printSetAndMap();
        catalog.printSearchResult("отчёт");
        catalog.sortByName();
        catalog.printStatistics();
        catalog.removeByKeyword("отчёт");
        catalog.printAll();
        catalog.printStatistics();
    }
}