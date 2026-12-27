import java.util.Objects;

public class MarketDataSource extends DataSource {

    private String marketType;

    public MarketDataSource(String sourceId, String sourceName,
                            String updateFrequency, String marketType) {
        super(sourceId, sourceName, updateFrequency);
        this.marketType = marketType;
    }

    public String getMarketType() { return marketType; }
    public void setMarketType(String marketType) { this.marketType = marketType; }

    @Override
    public void fetchData() {
        System.out.println("Источник рыночных данных \"" + getSourceName()
                + "\" получает котировки и индексы.");
        System.out.println("Тип рынка: " + marketType);
    }

    @Override
    public String getInfo() {
        return super.getInfo() + "; Тип рынка: " + marketType;
    }

    @Override
    public MarketDataSource clone() {
        return (MarketDataSource) super.clone();
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        MarketDataSource that = (MarketDataSource) obj;
        return Objects.equals(marketType, that.marketType);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), marketType);
    }

    @Override
    public boolean matches(String keyword) {
        return super.matches(keyword) || marketType.contains(keyword);
    }

    @Override
    public String generateReport() {
        return "Рыночный источник: " + getInfo();
    }
}