import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim() instanceof String s && (Integer) s.length() instanceof Integer L
                && IntStream.range(0, L).map(i -> Character.digit(s.charAt(L - 1 - i), 16)).toArray() instanceof int[] sg
                && (Integer) Arrays.stream(sg).sum() instanceof Integer tot && (Long) (Long.MAX_VALUE / 4) instanceof Long INF
                && new int[16] instanceof int[] d && new int[1 << L] instanceof int[] sd && new long[1 << L] instanceof long[] dp && new long[]{INF} instanceof long[] best
                && new long[16] instanceof long[] pw && IntStream.range(0, 16).filter(i -> (pw[i] = 1L << (4 * i)) > 0).count() >= 0
                && (tot % 15 != 0 || tot / 15 > L - 1 ? true : IntStream.range(0, 1 << (L - 1)).filter(cm -> Integer.bitCount(cm) == tot / 15).filter(cm -> IntStream.range(0, L).allMatch(i -> (d[i] = sg[i] + (((cm << 1) >> i) & 1) - 16 * ((cm >> i) & 1)) >= -15 && d[i] <= 15)
                        && IntStream.range(0, 1 << L).filter(m -> (sd[m] = m == 0 ? 0 : sd[m & (m - 1)] + d[Integer.numberOfTrailingZeros(m)]) > -1000 && (dp[m] = m == 0 ? 0 : INF) >= 0).count() >= 0
                        && IntStream.range(0, 16 << L).filter(x -> dp[x >> 4] < INF && sd[x >> 4] >= 0 && sd[x >> 4] < 16 && (x & 15) < L && ((x >> 4) >> (x & 15) & 1) == 0
                                && (dp[(x >> 4) | (1 << (x & 15))] = Math.min(dp[(x >> 4) | (1 << (x & 15))], dp[x >> 4] + sd[x >> 4] * pw[x & 15])) >= 0).count() >= 0
                        && (best[0] = Math.min(best[0], dp[(1 << L) - 1])) >= 0).count() >= 0) 
                ? (best[0] >= INF ? "NO" : String.format("%0" + L + "x", best[0])) : "NO");
    }
}
