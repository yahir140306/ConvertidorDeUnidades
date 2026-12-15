public final class UnitConversionsTest {
    private static final double TOLERANCE = 1e-9;

    private UnitConversionsTest() {
    }

    public static void main(String[] args) throws ClassNotFoundException {
        testLinearConversions();
        testTemperatureConversions();
        testInvalidUnits();
        testCategoryConfiguration();
        System.out.println("All conversion checks passed.");
    }

    private static void testLinearConversions() {
        String[] units = {"meter", "millimeter"};
        ConversionFrame.Converter converter = UnitConversions.linear(units, 1, 0.001);

        assertClose(2000, converter.convert(2, "meter", "millimeter"));
        assertClose(2, converter.convert(2000, "millimeter", "meter"));
        assertClose(3, converter.convert(3, "meter", "meter"));
    }

    private static void testTemperatureConversions() {
        assertClose(32, UnitConversions.convertTemperature(0, "°C", "°F"));
        assertClose(273.15, UnitConversions.convertTemperature(32, "°F", "K"));
        assertClose(-40, UnitConversions.convertTemperature(-40, "°F", "°C"));
    }

    private static void testInvalidUnits() {
        ConversionFrame.Converter converter = UnitConversions.linear(
                new String[] {"meter", "millimeter"}, 1, 0.001);
        expectIllegalArgument(() -> converter.convert(1, "yard", "meter"));
        expectIllegalArgument(() -> UnitConversions.linear(new String[] {"meter"}, 1, 2));
    }

    private static void testCategoryConfiguration() throws ClassNotFoundException {
        for (String category : new String[] {
                "Longitud", "Superficie", "Volumen", "Presion",
                "Potencia", "Energia", "Energeticos", "Temperatura"
        }) {
            Class.forName(category);
        }
    }

    private static void assertClose(double expected, double actual) {
        if (Math.abs(expected - actual) > TOLERANCE) {
            throw new AssertionError("Expected " + expected + " but got " + actual);
        }
    }

    private static void expectIllegalArgument(Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError("Expected IllegalArgumentException");
    }
}
