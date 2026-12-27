import java.util.Objects;

public class EconomicIndicatorSource extends DataSource {

    private String indicatorType;

    public EconomicIndicatorSource(String sourceId, String sourceName,
                                   String updateFrequency, String indicatorType) {
        super(sourceId, sourceName, updateFrequency);
        this.indicatorType = indicatorType;
    }

    public String getIndicatorType() { return indicatorType; }
    public void setIndicatorType(String indicatorType) { this.indicatorType = indicatorType; }

    @Override
    public void fetchData() {
        System.out.println("Источник экономических индикаторов \"" + getSourceName()
                + "\" получает макроэкономические данные.");
        System.out.println("Тип индикатора: " + indicatorType);
    }

    @Override
    public String getInfo() {
        return super.getInfo() + "; Тип индикатора: " + indicatorType;
    }

    @Override
    public EconomicIndicatorSource clone() {
        return (EconomicIndicatorSource) super.clone();
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        EconomicIndicatorSource that = (EconomicIndicatorSource) obj;
        return Objects.equals(indicatorType, that.indicatorType);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), indicatorType);
    }

    @Override
    public boolean matches(String keyword) {
        return super.matches(keyword) || indicatorType.contains(keyword);
    }

    @Override
    public String generateReport() {
        return "Экономический источник: " + getInfo();
    }
}