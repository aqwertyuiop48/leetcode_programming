import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[1] instanceof int[] p
                && (java.util.function.IntSupplier) (() -> Stream.iterate(0, z -> raw[p[0]] <= 32, z -> p[0]++).count() >= 0 ? IntStream.iterate(0, z -> p[0] < raw.length && raw[p[0]] > 32, z -> z).reduce(0, (a, z) -> a * 10 + raw[p[0]++] - 48) : 0) instanceof java.util.function.IntSupplier rd
                && (Integer) rd.getAsInt() instanceof Integer n && (Integer) rd.getAsInt() instanceof Integer m && (Integer) rd.getAsInt() instanceof Integer k && (Integer) (m + 2) instanceof Integer W
                && new byte[n + 1][] instanceof byte[][] T && IntStream.rangeClosed(1, n).allMatch(i -> Stream.iterate(0, z -> raw[p[0]] <= 32, z -> p[0]++).count() >= 0 && (T[i] = Arrays.copyOfRange(raw, p[0] - 1, p[0] + m)) != null && (p[0] += m) > 0)
                && new int[k][5] instanceof int[][] Q && IntStream.range(0, k).allMatch(i -> (Q[i][0] = rd.getAsInt()) + (Q[i][1] = rd.getAsInt()) + (Q[i][2] = rd.getAsInt()) + (Q[i][3] = rd.getAsInt()) > 0
                        && Stream.iterate(0, z -> raw[p[0]] <= 32, z -> p[0]++).count() >= 0 && (Q[i][4] = raw[p[0]++] - 97) >= 0)
                && new int[26][(n + 2) * W] instanceof int[][] cnt
                && Arrays.stream(Q).allMatch(q -> (cnt[q[4]][q[0] * W + q[1]] += 1) + (cnt[q[4]][q[0] * W + q[3] + 1] -= 1) + (q[2] + 1 <= n ? (cnt[q[4]][(q[2] + 1) * W + q[1]] -= 1) + (q[3] + 1 <= m ? (cnt[q[4]][(q[2] + 1) * W + q[3] + 1] += 1) : 0) : 0) != 1 << 30 || true)
                && IntStream.range(0, 26).allMatch(c -> cnt[c] instanceof int[] A && IntStream.of(0).peek(z -> Arrays.setAll(A, x -> x % W == 0 ? A[x] : A[x] + A[x - 1])).peek(z -> Arrays.setAll(A, x -> x < W ? A[x] : A[x] + A[x - W])).sum() == 0)
                && new int[(n + 2) * W] instanceof int[] tc && IntStream.rangeClosed(1, n).allMatch(i -> IntStream.rangeClosed(1, m).allMatch(j -> (tc[i * W + j] = T[i][j] - 97) >= 0))
                && new long[26][(n + 2) * W] instanceof long[][] G && new long[(n + 2) * W] instanceof long[] base && new long[(n + 2) * W] instanceof long[] R
                && IntStream.of(0).peek(z -> Arrays.setAll(R, x -> k)).sum() == 0 && IntStream.range(0, 26).allMatch(c -> IntStream.of(0).peek(z -> Arrays.setAll(R, x -> R[x] - cnt[c][x])).sum() == 0)
                && IntStream.of(0).peek(z -> Arrays.setAll(tc, x -> (cnt[tc[x]][x] += (int) R[x]) >= 0 ? tc[x] : 0)).sum() == 0
                && IntStream.range(0, 26).allMatch(c -> IntStream.of(0).peek(z -> Arrays.setAll(G[0], x -> G[0][x] + (long) cnt[c][x] * c)).sum() == 0)
                && IntStream.of(0).peek(z -> Arrays.setAll(R, x -> 0)).sum() == 0
                && IntStream.range(0, 25).allMatch(e -> IntStream.of(0).peek(z -> Arrays.setAll(R, x -> R[x] + cnt[e][x])).peek(z -> Arrays.setAll(G[e + 1], x -> G[e][x] + 2 * R[x] - k)).sum() == 0)
                && IntStream.of(0).peek(z -> Arrays.setAll(base, x -> G[tc[x]][x])).sum() == 0
                && IntStream.range(0, 27).allMatch(c -> (c < 26 ? G[c] : base) instanceof long[] A && IntStream.of(0).peek(z -> Arrays.setAll(A, x -> x % W == 0 || x % W > m || x / W > n ? 0 : A[x] + A[x - 1])).peek(z -> Arrays.setAll(A, x -> x < W ? 0 : A[x] + A[x - W])).sum() == 0)
                ? Arrays.stream(Q).mapToLong(q -> base[n * W + m] + G[q[4]][q[2] * W + q[3]] - G[q[4]][(q[0] - 1) * W + q[3]] - G[q[4]][q[2] * W + q[1] - 1] + G[q[4]][(q[0] - 1) * W + q[1] - 1]
                        - (base[q[2] * W + q[3]] - base[(q[0] - 1) * W + q[3]] - base[q[2] * W + q[1] - 1] + base[(q[0] - 1) * W + q[1] - 1])).min().getAsLong() : "");
    }
}
