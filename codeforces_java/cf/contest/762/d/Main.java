
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 2] instanceof long[] o && new long[4] instanceof long[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[(int) st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) (int) o[0] instanceof Integer n && new long[4 * n + 4] instanceof long[] cs
                && IntStream.range(0, 3 * n).allMatch(z -> (cs[4 * (z % n) + z / n + 1] = o[1 + z]) > Long.MIN_VALUE)
                && IntStream.range(0, n).allMatch(i -> (cs[4 * i + 2] += cs[4 * i + 1]) > Long.MIN_VALUE && (cs[4 * i + 3] += cs[4 * i + 2]) > Long.MIN_VALUE)
                && new long[3 * n + 3] instanceof long[] dp
                && IntStream.range(0, 3 * n + 3).allMatch(i -> (dp[i] = Long.MIN_VALUE / 4) < 0) && (dp[0] = 0) == 0
                && IntStream.range(0, n).allMatch(i -> IntStream.range(0, 9).allMatch(z -> (dp[3 * i + 3 + z % 3] = Math.max(dp[3 * i + 3 + z % 3], dp[3 * i + z / 3] + cs[4 * i + Math.max(z / 3, z % 3) + 1] - cs[4 * i + Math.min(z / 3, z % 3)])) > Long.MIN_VALUE)
                        && (i + 2 > n || (Long) (cs[4 * i + 3] + cs[4 * i + 7]) instanceof Long s && (dp[3 * i + 8] = Math.max(dp[3 * i + 8], dp[3 * i] + s)) > Long.MIN_VALUE && (dp[3 * i + 6] = Math.max(dp[3 * i + 6], dp[3 * i + 2] + s)) > Long.MIN_VALUE))
                ? dp[3 * n + 2] : "");
    }
}
