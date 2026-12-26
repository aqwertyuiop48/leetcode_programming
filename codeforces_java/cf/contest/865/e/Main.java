import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim() instanceof String s && (Integer) s.length() instanceof Integer L
                && new int[16] instanceof int[] sg && IntStream.range(0, L).allMatch(i -> (sg[i] = Character.digit(s.charAt(L - 1 - i), 16)) >= 0)
                && new int[]{0} instanceof int[] tt && IntStream.range(0, L).allMatch(i -> (tt[0] += sg[i]) >= 0) && (Integer) tt[0] instanceof Integer tot && (Long) (Long.MAX_VALUE / 4) instanceof Long INF
                && new int[16] instanceof int[] d && new long[16] instanceof long[] wj && new long[]{0, 0} instanceof long[] lbt && new int[128] instanceof int[] sl && new int[128] instanceof int[] sh && new long[128] instanceof long[] ll && new long[128] instanceof long[] lh && new int[]{0} instanceof int[] v
                && new long[1 << L] instanceof long[] dp && IntStream.range(0, 1 << L).allMatch(i -> (dp[i] = INF) > 0) && new long[]{INF} instanceof long[] best
                && (IntBinaryOperator) ((m, j) -> j < L && ((m >> j) & 1) == 0 && dp[m | (1 << j)] > dp[m] + ((long) v[0] << (4 * j)) && dp[m] + ((long) v[0] << (4 * j)) + lbt[1] - wj[j] < best[0] && (dp[m | (1 << j)] = dp[m] + ((long) v[0] << (4 * j))) >= 0 ? 1 : 0) instanceof IntBinaryOperator rx
                && (tot % 15 != 0 || tot / 15 > L - 1 ? true : IntStream.range(0, 1 << (L - 1)).allMatch(cm -> Integer.bitCount(cm) != tot / 15 || (lbt[0] = 0) == 0 && IntStream.range(0, L).allMatch(i -> (d[i] = sg[i] + (((cm << 1) >> i) & 1) - 16 * ((cm >> i) & 1)) >= -15 && d[i] <= 15 && (lbt[0] += wj[i] = d[i] < 0 ? (long) -d[i] << (4 * i) : 0) >= 0)
                        && lbt[0] < best[0]
                        && IntStream.range(0, 128).allMatch(x -> (sl[x] = x == 0 ? 0 : sl[x & (x - 1)] + d[Integer.numberOfTrailingZeros(x)]) > -1000 && (sh[x] = x == 0 ? 0 : sh[x & (x - 1)] + d[7 + Integer.numberOfTrailingZeros(x)]) > -1000
                                && (ll[x] = x == 0 ? 0 : ll[x & (x - 1)] + wj[Integer.numberOfTrailingZeros(x)]) >= 0 && (lh[x] = x == 0 ? 0 : lh[x & (x - 1)] + wj[7 + Integer.numberOfTrailingZeros(x)]) >= 0)
                        && (dp[0] = 0) == 0
                        && IntStream.range(0, (1 << L) - 1).filter(m -> dp[m] < best[0] && ((v[0] = sl[m & 127] + sh[m >> 7]) >= 0 && v[0] < 16 ? (lbt[1] = lbt[0] - ll[m & 127] - lh[m >> 7]) >= 0 && rx.applyAsInt(m, 0) + rx.applyAsInt(m, 1) + rx.applyAsInt(m, 2) + rx.applyAsInt(m, 3) + rx.applyAsInt(m, 4) + rx.applyAsInt(m, 5) + rx.applyAsInt(m, 6) + rx.applyAsInt(m, 7) + rx.applyAsInt(m, 8) + rx.applyAsInt(m, 9) + rx.applyAsInt(m, 10) + rx.applyAsInt(m, 11) + rx.applyAsInt(m, 12) + rx.applyAsInt(m, 13) >= 0 : true) && (dp[m] = INF) > 0).count() >= 0
                        && (best[0] = Math.min(best[0], dp[(1 << L) - 1])) >= 0 && (dp[(1 << L) - 1] = INF) > 0 || true))
                ? (best[0] >= INF ? "NO" : String.format("%0" + L + "x", best[0])) : "NO");
    }
}
