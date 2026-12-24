import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.printf("! %s%n", new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n
                && ((IntUnaryOperator) m -> System.out.printf("? %s%n", "1".repeat(m) + "0".repeat(n - m)).checkError() ? 0 : sc.nextInt()) instanceof IntUnaryOperator ask
                && (Integer) ask.applyAsInt(0) instanceof Integer k && (Integer) ask.applyAsInt(1) instanceof Integer d1 && (Integer) (d1 == k + 1 ? 0 : 1) instanceof Integer s1
                && new int[]{2, n} instanceof int[] s
                && IntStream.range(0, 12).allMatch(z -> s[0] >= s[1] || ((Integer) ((s[0] + s[1]) / 2) instanceof Integer m && (Integer) ask.applyAsInt(m) instanceof Integer d
                    && ((k + m - d) / 2 == (s1 == 1 ? m : 0) ? (s[0] = m + 1) : (s[1] = m)) > 0))
                ? s1 == 0 ? "1 " + s[0] : s[0] + " 1" : "");
    }
}
