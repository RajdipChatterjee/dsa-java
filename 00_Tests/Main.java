import java.util.function.IntBinaryOperator;

public class Main {
    public static void main(String[] args) {
        final int a = 12;
        System.out.println(a);

        IntBinaryOperator add = (m, n) -> m + n;
        System.out.println(add.applyAsInt(4, 5));
        System.out.println(product(3, 6));
    }

    public static int product(int a, int b) {
        return a * b;
    }
}