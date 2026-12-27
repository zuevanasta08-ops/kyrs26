import java.util.Objects;

public abstract class DataSource implements Cloneable, Searchable, Reportable {

    private String sourceId;
    private String sourceName;
    private String updateFrequency;

    public DataSource(String sourceId, String sourceName, String updateFrequency) {
        this.sourceId = sourceId;
        this.sourceName = sourceName;
        this.updateFrequency = updateFrequency;
    }

    public String getSourceId() { return sourceId; }
    public void setSourceId(String sourceId) { this.sourceId = sourceId; }

    public String getSourceName() { return sourceName; }
    public void setSourceName(String sourceName) { this.sourceName = sourceName; }

    public String getUpdateFrequency() { return updateFrequency; }
    public void setUpdateFrequency(String updateFrequency) { this.updateFrequency = updateFrequency; }

    public abstract void fetchData();

    public String getInfo() {
        return String.format("ID: %s; Название: %s; Частота: %s",
                sourceId, sourceName, updateFrequency);
    }

    public void printInfo() {
        System.out.println(getInfo());
    }

    @Override
    public DataSource clone() {
        try {
            return (DataSource) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        DataSource that = (DataSource) obj;
        return Objects.equals(sourceId, that.sourceId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sourceId);
    }

    @Override
    public String toString() {
        return getInfo();
    }

    @Override
    public String generateReport() {
        return "ОТЧЁТ: " + getInfo();
    }

    @Override
    public boolean matches(String keyword) {
        return sourceName != null && sourceName.contains(keyword);
    }
}