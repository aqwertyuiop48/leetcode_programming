import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.print(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer k && new int[2] instanceof int[] w
                && ((IntBinaryOperator) ((lo, hi) -> (w[0] = lo) >= 0 && (w[1] = hi) >= 0
                        && IntStream.range(0, 40).anyMatch(z -> w[0] >= w[1] || (System.out.printf("1 %d %d\n", (w[0] + w[1]) / 2, (w[0] + w[1]) / 2 + 1) != null && sc.next().equals("TAK")
                                ? (w[1] = (w[0] + w[1]) / 2) >= 0 : (w[0] = (w[0] + w[1]) / 2 + 1) >= 0) && false) ? w[0] : -1)) instanceof IntBinaryOperator f
                && (Integer) (n > 1 ? f.applyAsInt(1, n) : 1) instanceof Integer a
                && (a > 1 && (Integer) f.applyAsInt(1, a - 1) instanceof Integer b && System.out.printf("1 %d %d\n", b, a) != null && sc.next().equals("TAK")
                        ? System.out.printf("2 %d %d\n", b, a) != null : System.out.printf("2 %d %d\n", f.applyAsInt(a + 1, n), a) != null) ? "" : "");
    }
}
