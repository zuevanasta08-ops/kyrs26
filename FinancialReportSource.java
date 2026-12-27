import java.util.Objects;

public class FinancialReportSource extends DataSource {

    private String reportType;

    public FinancialReportSource(String sourceId, String sourceName,
                                 String updateFrequency, String reportType) {
        super(sourceId, sourceName, updateFrequency);
        this.reportType = reportType;
    }

    public String getReportType() { return reportType; }
    public void setReportType(String reportType) { this.reportType = reportType; }

    @Override
    public void fetchData() {
        System.out.println("Источник финансовых отчётов \"" + getSourceName()
                + "\" получает бухгалтерские отчёты компаний.");
        System.out.println("Тип отчёта: " + reportType);
    }

    @Override
    public String getInfo() {
        return super.getInfo() + "; Тип отчёта: " + reportType;
    }

    @Override
    public FinancialReportSource clone() {
        return (FinancialReportSource) super.clone();
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        FinancialReportSource that = (FinancialReportSource) obj;
        return Objects.equals(reportType, that.reportType);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), reportType);
    }

    @Override
    public boolean matches(String keyword) {
        return super.matches(keyword) || reportType.contains(keyword);
    }

    @Override
    public String generateReport() {
        return "Отчётный источник: " + getInfo();
    }
}