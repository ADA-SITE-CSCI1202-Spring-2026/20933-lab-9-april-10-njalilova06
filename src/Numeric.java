public class Numeric<T extends Number> {

    private T value;

    public Numeric(T value) {
        this.value = value;
    }

    public double reciprocal() {
        double num = value.doubleValue();

        if (num == 0) {
            throw new ArithmeticException("Cannot calculate reciprocal of zero.");
        }

        return 1.0 / num;
    }

    public double fractionalPart() {
        double num = value.doubleValue();
        return Math.abs(num - Math.floor(num));
    }

    public static boolean isAbsoluteEqual(Number a, Number b) {
        double diff = Math.abs(Math.abs(a.doubleValue()) - Math.abs(b.doubleValue()));
        return diff < 1e-9; // avoids floating-point precision errors
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }

    public static void main(String[] args) {

        Numeric<Double> num1 = new Numeric<>(9.76);
        System.out.println("Reciprocal: " + num1.reciprocal());
        System.out.println("Fractional part: " + num1.fractionalPart());

        Numeric<Integer> num2 = new Numeric<>(5);
        System.out.println("Reciprocal: " + num2.reciprocal());
        System.out.println("Fractional part: " + num2.fractionalPart());

        Float f = 5.5f;
        Double d = -5.5;

        System.out.println("Absolute equal? " + Numeric.isAbsoluteEqual(f, d));
    }
}