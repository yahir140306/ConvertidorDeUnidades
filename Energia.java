import javax.swing.SwingUtilities;

public class Energia extends ConversionFrame {
    private static final String[] UNITS = {
        "Kilojulio - kJ",
        "Kilovatio-hora - kWh",
        "Caballo de fuerza-hora - hp·h",
        "Caballo de vapor-hora - CV·h",
        "Kilocaloría (IT) - kcal",
        "BTU (IT) - BTU"
    };
    private static final Converter CONVERTER =
            UnitConversions.linear(UNITS, 1000, 3_600_000, 2_684_519.5,
                    2_647_795.5, 4186.8, 1055.0559);

    public Energia() {
        super("Convertir energía", UNITS, CONVERTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Energia().setVisible(true));
    }
}
