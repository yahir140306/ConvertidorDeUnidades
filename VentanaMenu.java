import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.util.function.Supplier;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class VentanaMenu extends JFrame {
    private static final int WINDOW_WIDTH = 460;
    private static final int WINDOW_HEIGHT = 400;

    public VentanaMenu() {
        super("Convertidor de unidades");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        setLocationRelativeTo(null);

        JPanel content = new JPanel(new BorderLayout(12, 16));
        content.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 24, 16, 24));
        setContentPane(content);

        JLabel title = new JLabel("Conversor de unidades", SwingConstants.CENTER);
        content.add(title, BorderLayout.NORTH);

        JPanel options = new JPanel(new GridLayout(4, 2, 12, 12));
        options.setOpaque(false);
        addConverter(options, "Longitud", Longitud::new);
        addConverter(options, "Superficie", Superficie::new);
        addConverter(options, "Volumen", Volumen::new);
        addConverter(options, "Presión", Presion::new);
        addConverter(options, "Energía", Energia::new);
        addConverter(options, "Energéticos", Energeticos::new);
        addConverter(options, "Potencia", Potencia::new);
        addConverter(options, "Temperatura", Temperatura::new);
        content.add(options, BorderLayout.CENTER);

        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        JLabel credits = new JLabel("Yahir, Evelyn, Zury, Tania y Anahi", SwingConstants.CENTER);
        footer.add(credits, BorderLayout.CENTER);
        JButton exitButton = new JButton("Salir");
        exitButton.addActionListener(event -> dispose());
        footer.add(exitButton, BorderLayout.EAST);
        content.add(footer, BorderLayout.SOUTH);

        setJMenuBar(createThemeMenu(content, title, credits));
    }

    private void addConverter(JPanel panel, String label, Supplier<? extends JFrame> windowFactory) {
        JButton button = new JButton(label);
        button.addActionListener(event -> windowFactory.get().setVisible(true));
        panel.add(button);
    }

    private JMenuBar createThemeMenu(JPanel content, JLabel title, JLabel credits) {
        JMenuBar menuBar = new JMenuBar();
        JMenu themeMenu = new JMenu("Tema");
        String[] themeNames = { "Negro", "Blanco", "Verde", "Azul", "Rojo" };
        Color[] themeColors = { Color.BLACK, Color.WHITE, Color.GREEN, Color.BLUE, Color.RED };

        for (int index = 0; index < themeNames.length; index++) {
            Color color = themeColors[index];
            JMenuItem item = new JMenuItem(themeNames[index]);
            item.addActionListener(event -> {
                content.setBackground(color);
                boolean darkBackground = 0.299 * color.getRed()
                        + 0.587 * color.getGreen()
                        + 0.114 * color.getBlue() < 128;
                Color foreground = darkBackground ? Color.WHITE : Color.BLACK;
                title.setForeground(foreground);
                credits.setForeground(foreground);
                content.repaint();
            });
            themeMenu.add(item);
        }

        menuBar.add(themeMenu);
        return menuBar;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaMenu().setVisible(true));
    }
}
