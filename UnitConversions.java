import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class UnitConversions {
    private UnitConversions() {
    }

    public static ConversionFrame.Converter linear(String[] units, double... toBaseFactors) {
        if (units.length != toBaseFactors.length) {
            throw new IllegalArgumentException("Cada unidad debe tener un factor de conversión.");
        }

        Map<String, Double> factors = new HashMap<>();
        for (int index = 0; index < units.length; index++) {
            double factor = toBaseFactors[index];
            if (!Double.isFinite(factor) || factor <= 0) {
                throw new IllegalArgumentException("Los factores deben ser positivos y finitos.");
            }
            factors.put(units[index], factor);
        }

        Map<String, Double> immutableFactors = Collections.unmodifiableMap(new HashMap<>(factors));
        return (value, sourceUnit, targetUnit) -> {
            if (sourceUnit.equals(targetUnit)) {
                return value;
            }
            Double sourceFactor = immutableFactors.get(sourceUnit);
            Double targetFactor = immutableFactors.get(targetUnit);
            if (sourceFactor == null || targetFactor == null) {
                throw new IllegalArgumentException("La unidad seleccionada no es compatible.");
            }
            return value * sourceFactor / targetFactor;
        };
    }

    public static double convertTemperature(double value, String sourceUnit, String targetUnit) {
        double celsius;
        if ("°C".equals(sourceUnit)) {
            celsius = value;
        } else if ("°F".equals(sourceUnit)) {
            celsius = (value - 32) * 5 / 9;
        } else if ("K".equals(sourceUnit)) {
            celsius = value - 273.15;
        } else {
            throw new IllegalArgumentException("Unidad de temperatura desconocida.");
        }

        if ("°C".equals(targetUnit)) {
            return celsius;
        }
        if ("°F".equals(targetUnit)) {
            return celsius * 9 / 5 + 32;
        }
        if ("K".equals(targetUnit)) {
            return celsius + 273.15;
        }
        throw new IllegalArgumentException("Unidad de temperatura desconocida.");
    }
}
