import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Long) sc.nextLong() instanceof Long k
                && IntStream.range(0, n).map(i -> sc.nextInt()).toArray() instanceof int[] a
                && (Long) Arrays.stream(a).asLongStream().sum() instanceof Long sum && (Long) ((k + sum) / n) instanceof Long d0
                && new int[]{(int) Math.min(d0, 2000000000L), 0, 0, 0} instanceof int[] g && new long[2] instanceof long[] s
                && (d0 >= Arrays.stream(a).max().getAsInt() ? (Object) d0
                : IntStream.range(0, Integer.MAX_VALUE).anyMatch(z -> (g[3] = (a[g[2]] + g[0] - 1) / g[0]) > 0 && (s[0] += g[3]) > 0
                        && (g[1] = Math.max(g[1], (a[g[2]] + g[3] - 1) / g[3])) > 0 && ++g[2] == n
                        ? ((s[1] = Math.min(g[0], (k + sum) / s[0])) >= g[1]
                        || ((g[0] = g[1] - 1) >= 0 && (g[1] = 0) == 0 && (g[2] = 0) == 0 && (s[0] = 0) == 0 && false)) : false) ? (Object) s[1] : (Object) (-1)) instanceof Object res
                ? res : "");
    }
}
