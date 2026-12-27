import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class SourceCatalog5_1 {

    private final List<DataSource> list = new ArrayList<>();
    private final Set<DataSource> set = new LinkedHashSet<>();
    private final Map<String, DataSource> map = new HashMap<>();

    public void add(DataSource source) {
        list.add(source);
        boolean addedToSet = set.add(source);
        map.put(source.getSourceId(), source);
        System.out.println("Добавлен: " + source.getSourceId()
                + " | List: да"
                + " | Set: " + (addedToSet ? "да" : "нет (дубликат)")
                + " | Map: да");
    }

    public void printAll() {
        System.out.println("■ Все объекты из List ■");
        for (DataSource source : list) {
            System.out.println(source.getInfo());
        }
    }

    public List<DataSource> searchByKeyword(String keyword) {
        List<DataSource> result = new ArrayList<>();
        for (DataSource source : list) {
            if (source.matches(keyword)) {
                result.add(source);
            }
        }
        return result;
    }

    public void printSearchResult(String keyword) {
        System.out.println("■ Поиск по слову: " + keyword + " ■");
        List<DataSource> found = searchByKeyword(keyword);
        if (found.isEmpty()) {
            System.out.println("Ничего не найдено");
        } else {
            for (DataSource source : found) {
                System.out.println(source.getInfo());
            }
        }
    }

    public void sortByName() {
        list.sort(Comparator.comparing(DataSource::getSourceName));
        System.out.println("■ Сортировка List по названию ■");
        for (DataSource source : list) {
            System.out.println(source.getSourceName() + " | " + source.getSourceId());
        }
    }

    private int frequencyToDays(String frequency) {
        if ("ежедневно".equals(frequency)) return 1;
        if ("ежемесячно".equals(frequency)) return 30;
        if ("ежеквартально".equals(frequency)) return 90;
        return 365;
    }

    public double calculateAverageUpdateDays() {
        if (list.isEmpty()) return 0.0;
        int sum = 0;
        for (DataSource source : list) {
            sum += frequencyToDays(source.getUpdateFrequency());
        }
        return (double) sum / list.size();
    }

    public void printStatistics() {
        System.out.println("■ Статистика ■");
        System.out.println("Всего в List: " + list.size());
        System.out.println("Всего в Set (уникальных): " + set.size());
        System.out.println("Всего в Map (уникальных ключей): " + map.size());
        System.out.printf("Средний период обновления (дней): %.2f%n",
                calculateAverageUpdateDays());

        int marketCount = 0;
        int reportCount = 0;
        int indicatorCount = 0;
        for (DataSource source : list) {
            if (source instanceof MarketDataSource) marketCount++;
            else if (source instanceof FinancialReportSource) reportCount++;
            else if (source instanceof EconomicIndicatorSource) indicatorCount++;
        }
        System.out.println("MarketDataSource: " + marketCount);
        System.out.println("FinancialReportSource: " + reportCount);
        System.out.println("EconomicIndicatorSource: " + indicatorCount);
    }

    public void printSetAndMap() {
        System.out.println("■ Содержимое Set (уникальные элементы) ■");
        for (DataSource source : set) {
            System.out.println(source.getInfo());
        }
        System.out.println("■ Содержимое Map (ключ -> объект) ■");
        for (Map.Entry<String, DataSource> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue().getSourceName());
        }
        System.out.println("Поиск в Map по ключу M001: " + map.get("M001").getSourceName());
    }

    public void removeByKeyword(String keyword) {
        System.out.println("■ Удаление по условию (содержит '" + keyword + "') ■");
        Iterator<DataSource> listIterator = list.iterator();
        while (listIterator.hasNext()) {
            DataSource source = listIterator.next();
            if (source.matches(keyword)) {
                System.out.println("Удалён из List: " + source.getSourceName());
                listIterator.remove();
            }
        }
        Iterator<DataSource> setIterator = set.iterator();
        while (setIterator.hasNext()) {
            DataSource source = setIterator.next();
            if (source.matches(keyword)) {
                System.out.println("Удалён из Set: " + source.getSourceName());
                setIterator.remove();
            }
        }
        Iterator<Map.Entry<String, DataSource>> mapIterator = map.entrySet().iterator();
        while (mapIterator.hasNext()) {
            Map.Entry<String, DataSource> entry = mapIterator.next();
            if (entry.getValue().matches(keyword)) {
                System.out.println("Удалён из Map: " + entry.getKey());
                mapIterator.remove();
            }
        }
    }
}