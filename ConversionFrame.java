import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class ConversionFrame extends JFrame {
    @FunctionalInterface
    public interface Converter {
        double convert(double value, String sourceUnit, String targetUnit);
    }

    private final JTextField inputField = new JTextField();
    private final JTextField resultField = new JTextField();
    private final JComboBox<String> sourceUnit;
    private final JComboBox<String> targetUnit;
    private final Converter converter;

    public ConversionFrame(String title, String[] units, Converter converter) {
        super(title);
        this.converter = converter;
        sourceUnit = new JComboBox<>(units.clone());
        targetUnit = new JComboBox<>(units.clone());

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(440, 340);
        setLocationRelativeTo(null);

        JPanel content = new JPanel(new BorderLayout(12, 12));
        content.setBorder(BorderFactory.createEmptyBorder(20, 24, 16, 24));
        setContentPane(content);

        JPanel form = new JPanel(new GridLayout(0, 1, 8, 8));
        form.add(new JLabel("Cantidad a convertir"));
        form.add(inputField);

        JPanel unitSelectors = new JPanel(new GridLayout(2, 2, 8, 8));
        unitSelectors.add(new JLabel("De"));
        unitSelectors.add(new JLabel("A"));
        unitSelectors.add(sourceUnit);
        unitSelectors.add(targetUnit);
        form.add(unitSelectors);

        JButton convertButton = new JButton("Convertir");
        convertButton.addActionListener(event -> convert());
        form.add(convertButton);

        form.add(new JLabel("Resultado"));
        resultField.setEditable(false);
        form.add(resultField);
        content.add(form, BorderLayout.CENTER);

        JLabel credits = new JLabel("Yahir, Evelyn, Zury, Tania y Anahi", SwingConstants.CENTER);
        content.add(credits, BorderLayout.SOUTH);
        getRootPane().setDefaultButton(convertButton);
    }

    private void convert() {
        resultField.setText("");
        try {
            String valueText = inputField.getText().trim().replace(',', '.');
            double value = Double.parseDouble(valueText);
            if (!Double.isFinite(value)) {
                throw new NumberFormatException();
            }

            double result = converter.convert(
                    value,
                    (String) sourceUnit.getSelectedItem(),
                    (String) targetUnit.getSelectedItem());
            if (!Double.isFinite(result)) {
                throw new ArithmeticException("El resultado está fuera del rango permitido.");
            }

            resultField.setText(String.format(Locale.ROOT, "%.4f", result));
        } catch (NumberFormatException exception) {
            showInputError();
        } catch (ArithmeticException exception) {
            JOptionPane.showMessageDialog(
                    this, exception.getMessage(), "No se pudo convertir", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showInputError() {
        JOptionPane.showMessageDialog(
                this,
                "Escribe un número válido para convertir.",
                "Dato inválido",
                JOptionPane.ERROR_MESSAGE);
        inputField.requestFocusInWindow();
    }
}
