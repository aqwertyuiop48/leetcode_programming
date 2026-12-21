
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && new long[1000000] instanceof long[] c && new long[1000000] instanceof long[] s1 && new long[1000000] instanceof long[] s2
                && IntStream.range(0, n).allMatch(i -> ++c[o[1 + i]] + (s1[o[1 + i]] += o[1 + i]) + (s2[o[1 + i]] = (s2[o[1 + i]] + (long) o[1 + i] * o[1 + i]) % 1000000007L) > 0)
                && new int[]{1, 10, 100, 1000, 10000, 100000} instanceof int[] pw
                && IntStream.range(0, 6).allMatch(d -> IntStream.iterate(999999, x -> x >= 0, x -> x - 1).filter(x -> x / pw[d] % 10 < 9).allMatch(x -> (c[x] += c[x + pw[d]]) + (s1[x] += s1[x + pw[d]]) + (s2[x] = (s2[x] + s2[x + pw[d]]) % 1000000007L) >= 0))
                && new long[n + 1] instanceof long[] p2 && (p2[0] = 1) > 0 && IntStream.rangeClosed(1, n).allMatch(i -> (p2[i] = p2[i - 1] * 2 % 1000000007L) > 0)
                && new long[1000000] instanceof long[] g && IntStream.of(0).peek(z -> Arrays.setAll(g, x -> c[x] >= 2 ? p2[(int) c[x] - 2] * (((s1[x] % 1000000007L) * (s1[x] % 1000000007L) + s2[x]) % 1000000007L) % 1000000007L : c[x] == 1 ? s2[x] : 0)).sum() == 0
                && IntStream.range(0, 6).allMatch(d -> IntStream.range(0, 1000000).filter(x -> x / pw[d] % 10 < 9).allMatch(x -> (g[x] = (g[x] - g[x + pw[d]] + 1000000007L) % 1000000007L) >= 0))
                ? IntStream.range(0, 1000000).mapToLong(x -> x * g[x]).reduce(0L, (a, b) -> a ^ b) : "");
    }
}
