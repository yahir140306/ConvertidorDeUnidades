import javax.swing.SwingUtilities;

public class Energeticos extends ConversionFrame {
    private static final String[] UNITS = {
        "Terajulio - TJ",
        "Gigavatio-hora - GWh",
        "Teracaloría (IT) - Tcal",
        "Tonelada equivalente de carbón",
        "Tonelada equivalente de petróleo",
        "Barril de petróleo"
    };
    private static final Converter CONVERTER =
            UnitConversions.linear(UNITS, 1e12, 3.6e12, 4.1868e12,
                    2.93076e10, 4.1868e10, 6.1178632e9);

    public Energeticos() {
        super("Convertir energéticos", UNITS, CONVERTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Energeticos().setVisible(true));
    }
}
