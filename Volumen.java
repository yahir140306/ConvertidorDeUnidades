import javax.swing.SwingUtilities;

public class Volumen extends ConversionFrame {
    private static final String[] UNITS = {
        "Metro cúbico - m³",
        "Litro - L",
        "Pie cúbico - ft³",
        "Galón estadounidense - gal",
        "Galón imperial - gal",
        "Barril de petróleo - bbl"
    };
    private static final Converter CONVERTER =
            UnitConversions.linear(UNITS, 1, 0.001, 0.028316846592,
                    0.003785411784, 0.00454609, 0.158987294928);

    public Volumen() {
        super("Convertir volumen", UNITS, CONVERTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Volumen().setVisible(true));
    }
}
