
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer start && (Integer) sc.nextInt() instanceof Integer x
                && new int[2] instanceof int[] w && new int[]{Integer.MAX_VALUE, -1, 0, 0} instanceof int[] s
                && ((IntPredicate) i -> System.out.printf("? %d\n", i) != null && (w[0] = sc.nextInt()) != Integer.MIN_VALUE && (w[1] = sc.nextInt()) != Integer.MIN_VALUE) instanceof IntPredicate qry
                && (n <= 1998
                        ? IntStream.rangeClosed(1, n).allMatch(i -> qry.test(i) && (w[0] < x || w[0] >= s[0] || (s[0] = w[0]) > -5))
                        : qry.test(start) && (w[0] < x ? (s[1] = w[0]) > -5 && (s[2] = w[1]) > -5 : (s[0] = w[0]) > -5 && (s[2] = -1) < 0)
                                && IntStream.range(0, 998).allMatch(i -> qry.test(ThreadLocalRandom.current().nextInt(n) + 1)
                                        && (w[0] >= x ? w[0] >= s[0] || (s[0] = w[0]) > -5 : w[0] <= s[1] || (s[1] = w[0]) > -5 && (s[2] = w[1]) > -5))
                                && (IntStream.range(0, 1000).anyMatch(i -> s[2] == -1 || !qry.test(s[2]) || (w[0] >= x ? (s[0] = Math.min(s[0], w[0])) > -5 && (s[2] = -1) < 0 : (s[2] = w[1]) < -5)) || true))
                ? "! " + (s[0] == Integer.MAX_VALUE ? -1 : s[0]) : "");
    }
}
