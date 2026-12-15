import javax.swing.SwingUtilities;

public class Temperatura extends ConversionFrame {
    private static final String[] UNITS = {"°C", "°F", "K"};
    private static final Converter CONVERTER = UnitConversions::convertTemperature;

    public Temperatura() {
        super("Convertir temperatura", UNITS, CONVERTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Temperatura().setVisible(true));
    }
}
