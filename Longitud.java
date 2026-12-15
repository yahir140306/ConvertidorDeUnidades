import javax.swing.SwingUtilities;

public class Longitud extends ConversionFrame {
    private static final String[] UNITS = {
        "Metro", "Milímetro", "Pulgada", "Pie", "Yarda", "Milla"
    };
    private static final Converter CONVERTER =
            UnitConversions.linear(UNITS, 1, 0.001, 0.0254, 0.3048, 0.9144, 1609.344);

    public Longitud() {
        super("Convertir longitud", UNITS, CONVERTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Longitud().setVisible(true));
    }
}
