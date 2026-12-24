import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 2] instanceof long[] o && new long[4] instanceof long[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[(int) st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && new long[11][][] instanceof long[][][] cn && new long[11][] instanceof long[][] G && new long[11][] instanceof long[][] Sh
                && IntStream.rangeClosed(2, 10).allMatch(b -> (cn[b] = new long[64][1 << b]) instanceof long[][] c && (c[0][0] = 1) > 0
                        && IntStream.range(1, 64).allMatch(len -> IntStream.range(0, 1 << b).filter(m -> ((c[len][m] = IntStream.range(0, b).mapToLong(d -> c[len - 1][m ^ (1 << d)]).sum()) & 0) != 0).count() == 0)
                        && (G[b] = new long[((int) (42 / Math.log(b)) + 2) * (1 << b) * (b + 1)]) instanceof long[] g
                        && IntStream.range(0, g.length).filter(idx -> idx % (b + 1) != 0 && ((g[idx] = g[idx - 1] + c[idx / ((b + 1) << b)][(idx / (b + 1) % (1 << b)) ^ (1 << (idx % (b + 1) - 1))]) & 0) != 0).count() == 0
                        && (Sh[b] = new long[64]) instanceof long[] sh
                        && IntStream.range(1, 63).filter(L -> ((sh[L + 1] = sh[L] + IntStream.range(1, b).mapToLong(d -> c[L - 1][1 << d]).sum()) & 0) != 0).count() == 0)
                && new int[64] instanceof int[] dg && new long[2] instanceof long[] xs && new int[1] instanceof int[] pm
                && ((LongBinaryOperator) (N, bb) -> N == 0 ? 0L : (Integer) (int) bb instanceof Integer b && (xs[0] = N) > 0 && (pm[0] = 0) == 0
                        && (Integer) (int) IntStream.range(0, (int) (42 / Math.log(b)) + 1).filter(i -> xs[0] > 0 && (dg[i] = (int) (xs[0] % b)) >= 0 && (xs[0] /= b) >= 0).count() instanceof Integer L
                        ? Sh[b][L] + IntStream.range(0, L).mapToLong(i -> G[b][((L - 1 - i) * (1 << b) + pm[0]) * (b + 1) + dg[L - 1 - i]] + (pm[0] ^= 1 << dg[L - 1 - i]) * 0).sum() - cn[b][L - 1][1] + (pm[0] == 0 ? 1 : 0) : 0L) instanceof LongBinaryOperator f
                ? IntStream.range(0, (int) o[0]).mapToObj(i -> f.applyAsLong(o[3 + 3 * i], o[1 + 3 * i]) - f.applyAsLong(o[2 + 3 * i] - 1, o[1 + 3 * i])).map(String::valueOf).collect(Collectors.joining("\n")) : "");
    }
}
