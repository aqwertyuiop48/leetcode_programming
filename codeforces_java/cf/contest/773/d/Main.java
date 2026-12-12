import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && new long[n][n] instanceof long[][] w && new int[]{1} instanceof int[] p
                && IntStream.range(0, n).allMatch(i -> IntStream.range(i + 1, n).allMatch(j -> (w[i][j] = w[j][i] = o[p[0]++]) > 0))
                && (Long) IntStream.range(0, n * n).filter(z -> z / n != z % n).mapToLong(z -> w[z / n][z % n]).min().getAsLong() instanceof Long mn
                && IntStream.range(0, n * n).allMatch(z -> (w[z / n][z % n] = z / n == z % n ? 0 : w[z / n][z % n] - mn) >= 0)
                && IntStream.range(0, n).mapToLong(v -> IntStream.range(0, n).filter(u -> u != v).mapToLong(u -> 2 * w[v][u]).min().getAsLong()).toArray() instanceof long[] d && new boolean[n] instanceof boolean[] done
                && IntStream.range(0, n).allMatch(it -> (Integer) IntStream.range(0, n).filter(v -> !done[v]).boxed().min(Comparator.comparingLong(v -> d[v])).get() instanceof Integer v
                        && (done[v] = true) && IntStream.range(0, n).allMatch(u -> (d[u] = Math.min(d[u], d[v] + w[v][u])) >= 0))
                ? Arrays.stream(d).mapToObj(x -> String.valueOf(x + (n - 1) * mn)).collect(Collectors.joining("\n")) : "");
    }
}
