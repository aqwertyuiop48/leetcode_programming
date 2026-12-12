import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && new int[n + 1] instanceof int[] par && new int[n + 1] instanceof int[] sz && new int[n + 1] instanceof int[] deg
                && IntStream.rangeClosed(0, n).allMatch(i -> (par[i] = i) + (sz[i] = 1) >= 0) && new IntUnaryOperator[1] instanceof IntUnaryOperator[] F && new IntBinaryOperator[1] instanceof IntBinaryOperator[] U
                && (F[0] = x -> par[x] == x ? x : (par[x] = F[0].applyAsInt(par[x]))) != null
                && (U[0] = (a, b) -> (Integer) F[0].applyAsInt(a) instanceof Integer ra && (Integer) F[0].applyAsInt(b) instanceof Integer rb
                        && (ra - rb == 0 || (sz[ra] < sz[rb] ? (par[ra] = rb) + (sz[rb] += sz[ra]) : (par[rb] = ra) + (sz[ra] += sz[rb])) > 0) ? 0 : 0) != null
                && (Integer) (int) IntStream.range(0, m).filter(e -> o[2 + 2 * e] != o[3 + 2 * e]).peek(e -> U[0].applyAsInt(o[2 + 2 * e], o[3 + 2 * e])).peek(e -> deg[o[2 + 2 * e]]++).peek(e -> deg[o[3 + 2 * e]]++).count() instanceof Integer ne
                && (Integer) (m - ne) instanceof Integer L
                && IntStream.range(0, m).filter(e -> o[2 + 2 * e] != o[3 + 2 * e]).mapToLong(e -> Math.min(o[2 + 2 * e], o[3 + 2 * e]) * 1000003L + Math.max(o[2 + 2 * e], o[3 + 2 * e])).sorted().toArray() instanceof long[] ks
                && new long[]{0, 0} instanceof long[] rr
                ? (IntStream.range(0, m).anyMatch(e -> F[0].applyAsInt(o[2 + 2 * e]) != F[0].applyAsInt(o[2])) ? 0L
                        : IntStream.rangeClosed(1, n).mapToLong(v -> (long) deg[v] * (deg[v] - 1) / 2).sum() - IntStream.range(0, ks.length).mapToLong(i -> rr[0] = i > 0 && ks[i] == ks[i - 1] ? rr[0] + 1 : 0).sum()
                                + (long) L * (m - L) + (long) L * (L - 1) / 2) : "");
    }
}
