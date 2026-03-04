package lab4;

import java.util.List;

public class NumericStats<T extends Number> {

    private final List<T> values;

    public NumericStats(List<T> values) {
        this.values = values;
    }

    public double calculateSum() {
        double total = 0;
        for (T v : values) {
            total += v.doubleValue();
        }
        return total;
    }

    public double calculateAverage() {
        return calculateSum() / values.size();
    }

    public T getMax() {
        T max = values.get(0);
        for (T v : values) {
            if (v.doubleValue() > max.doubleValue()) {
                max = v;
            }
        }
        return max;
    }
}