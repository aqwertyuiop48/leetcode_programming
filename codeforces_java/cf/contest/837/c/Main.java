import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer a && (Integer) sc.nextInt() instanceof Integer b
                && new int[n] instanceof int[] x && new int[n] instanceof int[] y && IntStream.range(0, n).allMatch(i -> (x[i] = sc.nextInt()) > 0 && (y[i] = sc.nextInt()) > 0)
                ? IntStream.range(0, 4 * n * n).filter(t -> t / 4 / n < t / 4 % n && ((t & 1) == 0 ? x[t / 4 / n] : y[t / 4 / n]) + ((t & 2) == 0 ? x[t / 4 % n] : y[t / 4 % n]) <= a
                        && Math.max((t & 1) == 0 ? y[t / 4 / n] : x[t / 4 / n], (t & 2) == 0 ? y[t / 4 % n] : x[t / 4 % n]) <= b
                        || t / 4 / n < t / 4 % n && Math.max((t & 1) == 0 ? x[t / 4 / n] : y[t / 4 / n], (t & 2) == 0 ? x[t / 4 % n] : y[t / 4 % n]) <= a
                                && ((t & 1) == 0 ? y[t / 4 / n] : x[t / 4 / n]) + ((t & 2) == 0 ? y[t / 4 % n] : x[t / 4 % n]) <= b)
                        .map(t -> x[t / 4 / n] * y[t / 4 / n] + x[t / 4 % n] * y[t / 4 % n]).max().orElse(0) : "");
    }
}
