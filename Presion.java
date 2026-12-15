import javax.swing.SwingUtilities;

public class Presion extends ConversionFrame {
    private static final String[] UNITS = {
        "Kilopascal", "Atmósfera técnica", "Milímetro de mercurio",
        "Metro de columna de agua", "Libra por pulgada cuadrada", "Bar"
    };
    private static final Converter CONVERTER =
            UnitConversions.linear(UNITS, 1000, 98_066.5, 133.322387415,
                    9806.65, 6894.757293, 100_000);

    public Presion() {
        super("Convertir presión", UNITS, CONVERTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Presion().setVisible(true));
    }
}
