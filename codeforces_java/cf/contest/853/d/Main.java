import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 2] instanceof long[] o && new long[4] instanceof long[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) + (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[(int) st[0]++] = st[3] == 1 ? -st[1] : st[1]) + (st[1] = 0) + (st[2] = 0) + (st[3] = 0)) < 0).count() >= 0
                && (Integer) (int) o[0] instanceof Integer n && (Integer) 45 instanceof Integer B && (Long) 4000000000000000000L instanceof Long INF
                && new long[][]{new long[B + 1], new long[B + 1]} instanceof long[][] dp && IntStream.range(1, B + 1).allMatch(j -> (dp[0][j] = INF) > 0)
                && IntStream.range(0, n).allMatch(i -> (Integer) (int) o[1 + i] instanceof Integer a && IntStream.rangeClosed(0, B).allMatch(j -> (dp[(i + 1) & 1][j] = INF) > 0)
                        && IntStream.rangeClosed(0, B).filter(j -> dp[i & 1][j] < INF && ((dp[(i + 1) & 1][Math.min(B, j + a / 1000)] = Math.min(dp[(i + 1) & 1][Math.min(B, j + a / 1000)], dp[i & 1][j] + a)) + (dp[(i + 1) & 1][j * 100 >= a ? j - a / 100 : 0] = Math.min(dp[(i + 1) & 1][j * 100 >= a ? j - a / 100 : 0], dp[i & 1][j] + (j * 100 >= a ? 0 : a - 100 * j)))) < 0).count() >= 0)
                ? Arrays.stream(dp[n & 1]).min().getAsLong() : "");
    }
}
