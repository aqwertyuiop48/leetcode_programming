import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer k
                && new int[n] instanceof int[] a && new int[n + 1] instanceof int[] c && new int[n] instanceof int[] nx && new int[n + 1] instanceof int[] last && (Integer) (2 * n - 1) instanceof Integer M
                && new int[2 * M] instanceof int[] fr && new int[2 * M] instanceof int[] to && new int[2 * M] instanceof int[] cap && new int[2 * M] instanceof int[] cs && new int[n] instanceof int[] dist && new int[n] instanceof int[] pe && new long[1] instanceof long[] save
                && IntStream.range(0, n).allMatch(i -> (a[i] = sc.nextInt()) >= 0)
                && IntStream.range(1, n + 1).allMatch(i -> (c[i] = sc.nextInt()) >= 0)
                && IntStream.range(0, n + 1).allMatch(i -> (last[i] = n) >= 0)
                && IntStream.range(0, n).allMatch(t -> (nx[n - 1 - t] = last[a[n - 1 - t]]) >= 0 && (last[a[n - 1 - t]] = n - 1 - t) >= 0)
                && IntStream.range(0, 2 * M).allMatch(e -> (Integer) (e >> 1) instanceof Integer m && (Boolean) ((e & 1) == 0) instanceof Boolean fw && (Boolean) (m >= n - 1 && nx[m - n + 1] > m - n + 2 && nx[m - n + 1] < n && c[a[m - n + 1]] > 0) instanceof Boolean iv
                        && (Integer) (m < n - 1 ? m : iv ? m - n + 2 : 0) instanceof Integer u && (Integer) (m < n - 1 ? m + 1 : iv ? nx[m - n + 1] : 0) instanceof Integer v
                        && (Integer) (m < n - 1 ? k - 1 : iv ? 1 : 0) instanceof Integer cp && (Integer) (m < n - 1 ? 0 : iv ? -c[a[m - n + 1]] : 0) instanceof Integer co
                        && (fr[e] = fw ? u : v) >= 0 && (to[e] = fw ? v : u) >= 0 && (cap[e] = fw ? cp : 0) >= 0 && (cs[e] = fw ? co : -co) > -2e9)
                && IntStream.range(0, k - 1).allMatch(it -> IntStream.range(0, n).allMatch(v -> (dist[v] = v == 0 ? 0 : 1000000000) >= 0)
                        && (IntStream.range(0, n + 1).anyMatch(r -> IntStream.range(0, 2 * M).filter(e -> cap[e] > 0 && dist[fr[e]] < 1000000000 && dist[fr[e]] + cs[e] < dist[to[e]] && (dist[to[e]] = dist[fr[e]] + cs[e]) < 1000000000 && (pe[to[e]] = e) >= 0).count() == 0) || true)
                        && (dist[n - 1] >= 0 || (IntStream.iterate(n - 1, v -> v != 0, v -> fr[pe[v]]).allMatch(v -> cap[pe[v]]-- > 0 && ++cap[pe[v] ^ 1] > 0) && (save[0] -= dist[n - 1]) > 0)))
                ? IntStream.range(0, n).mapToLong(i -> c[a[i]] * (nx[i] == i + 1 && nx[i] < n ? 0L : 1L)).sum() - save[0] : "");
    }
}
