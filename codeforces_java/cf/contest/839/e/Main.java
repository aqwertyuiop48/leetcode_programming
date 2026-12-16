import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer k && (Integer) (n / 2) instanceof Integer h && (Integer) (n - h) instanceof Integer r
                && new int[n] instanceof int[] adjL && new int[n] instanceof int[] adjR
                && IntStream.range(0, n * n).allMatch(t -> o[2 + t] == 0 || t / n == t % n || (t % n < h ? (adjL[t / n] |= 1 << t % n) : (adjR[t / n] |= 1 << (t % n - h))) > 0)
                && new int[1 << h] instanceof int[] nr && new byte[1 << r] instanceof byte[] dp
                && (nr[0] = (1 << r) - 1) >= 0
                && IntStream.range(1, 1 << h).allMatch(m -> (nr[m] = (nr[m & (m - 1)] < 0 || (adjL[Integer.numberOfTrailingZeros(m)] & (m & (m - 1))) != (m & (m - 1))) ? -1 : nr[m & (m - 1)] & adjR[Integer.numberOfTrailingZeros(m)]) > Integer.MIN_VALUE)
                && IntStream.range(1, 1 << r).allMatch(m -> (dp[m] = (byte) Math.max(dp[m & (m - 1)], 1 + dp[m & (m - 1) & adjR[h + Integer.numberOfTrailingZeros(m)]])) > 0)
                && (Integer) IntStream.range(0, 1 << h).filter(m -> nr[m] >= 0).map(m -> Integer.bitCount(m) + dp[nr[m]]).max().getAsInt() instanceof Integer c
                ? String.format("%.12f", (double) k * k * (c - 1) / (2.0 * c)) : "");
    }
}
