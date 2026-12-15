import javax.swing.SwingUtilities;

public class Superficie extends ConversionFrame {
    private static final String[] UNITS = {
        "Metro cuadrado", "Hectárea", "Pulgada cuadrada",
        "Pie cuadrado", "Yarda cuadrada", "Acre"
    };
    private static final Converter CONVERTER =
            UnitConversions.linear(UNITS, 1, 10_000, 0.00064516,
                    0.09290304, 0.83612736, 4046.8564224);

    public Superficie() {
        super("Convertir superficie", UNITS, CONVERTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Superficie().setVisible(true));
    }
}
