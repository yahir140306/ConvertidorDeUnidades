import javax.swing.SwingUtilities;

public class Potencia extends ConversionFrame {
    private static final String[] UNITS = {
        "Kilovatio", "Kilocaloría por hora", "BTU por hora",
        "Caballo de fuerza (US)", "Caballo de vapor", "Tonelada de refrigeración"
    };
    private static final Converter CONVERTER =
            UnitConversions.linear(UNITS, 1000, 1.163, 0.29307107,
                    745.6998716, 735.49875, 3516.85284);

    public Potencia() {
        super("Convertir potencia", UNITS, CONVERTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Potencia().setVisible(true));
    }
}
