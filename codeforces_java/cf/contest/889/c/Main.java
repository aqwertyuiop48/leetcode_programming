import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 2] instanceof long[] o && new long[4] instanceof long[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) + (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[(int) st[0]++] = st[3] == 1 ? -st[1] : st[1]) + (st[1] = 0) + (st[2] = 0) + (st[3] = 0)) < 0).count() >= 0
                && Integer.valueOf((int) o[0]) instanceof Integer n && Integer.valueOf((int) o[1]) instanceof Integer k && new long[n + 2] instanceof long[] inv && new long[n + 2] instanceof long[] P && new long[]{1} instanceof long[] f && (P[1] = 1) == 1
                && IntStream.range(1, n).filter(m -> (P[m + 1] = (P[m] + (inv[m] = m < 2 ? 1 : (1000000007L - 1000000007L / m) * inv[(int) (1000000007L % m)] % 1000000007L) * ((P[m] - P[Math.max(0, m - k)] + 1000000007L) % 1000000007L) % 1000000007L) % 1000000007L) < 0 | (f[0] = f[0] * m % 1000000007L) < 0).count() == 0
                ? f[0] * ((n - P[n]) % 1000000007L + 1000000007L) % 1000000007L : "");
    }
}
