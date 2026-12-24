import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw
            && Long.valueOf(IntStream.range(0, raw.length).filter(i -> raw[i] > 44 && (i == 0 || raw[i - 1] < 45)).count() + 1) instanceof Long tc
            && new long[tc.intValue() + 1] instanceof long[] t && new long[4] instanceof long[] st
            && IntStream.range(0, raw.length + 1).filter(i -> Integer.valueOf(i < raw.length ? raw[i] : 32) instanceof Integer c
                && (c > 47 ? (st[0] = st[0] * 10 + c - 48) + (st[1] = 1) : c == 45 ? (st[2] = 1) : st[1] == 1 ? (t[(int) st[3]++] = st[2] == 1 ? -st[0] : st[0]) + (st[0] = 0) + (st[1] = 0) + (st[2] = 0) : 0) < 0).count() >= 0
            && Integer.valueOf((int) t[0]) instanceof Integer n && Long.valueOf(t[1]) instanceof Long p && Long.valueOf(t[2]) instanceof Long l && Long.valueOf(t[3]) instanceof Long r
            && new long[]{p} instanceof long[] rem && new long[12] instanceof long[] qs && new int[1] instanceof int[] nc
            && IntStream.rangeClosed(2, 31623).filter(d -> rem[0] % d == 0 && (qs[nc[0]++] = d) > 0 && IntStream.range(0, 31).anyMatch(z -> rem[0] % d != 0 || (rem[0] /= d) < 0)).count() >= 0
            && (rem[0] > 1 ? (qs[nc[0]++] = rem[0]) > 0 : true)
            && Integer.valueOf(nc[0]) instanceof Integer cc && new int[cc][n + 1] instanceof int[][] ex && new long[cc][] instanceof long[][] pw && new long[n + 1] instanceof long[] strp
            && IntStream.rangeClosed(0, n).filter(k -> (strp[k] = k) < 0).count() >= 0
            && IntStream.range(0, cc).filter(i -> LongStream.iterate(qs[i], x -> x * qs[i]).takeWhile(x -> x <= n)
                .filter(pj -> IntStream.rangeClosed(1, (int) (n / pj)).filter(u -> (ex[i][(int) (u * pj)]++) + (strp[(int) (u * pj)] /= qs[i]) < 0).count() >= 0 && false).count() >= 0
                && IntStream.rangeClosed(1, n).filter(k -> (ex[i][k] += ex[i][k - 1]) < 0).count() >= 0
                && (pw[i] = new long[ex[i][n] + 1]) != null && (pw[i][0] = 1 % p) >= 0
                && IntStream.rangeClosed(1, ex[i][n]).filter(e -> (pw[i][e] = pw[i][e - 1] * (qs[i] % p) % p) < 0).count() >= 0).count() >= 0
            && new long[n + 1] instanceof long[] c && new long[n + 1] instanceof long[] ic && (c[0] = 1 % p) >= 0
            && IntStream.rangeClosed(1, n).filter(k -> (c[k] = c[k - 1] * strp[k] % p) < 0).count() >= 0
            && (ic[n] = java.math.BigInteger.valueOf(c[n]).modInverse(java.math.BigInteger.valueOf(p)).longValue()) >= 0
            && IntStream.range(0, n).filter(z -> Integer.valueOf(n - z) instanceof Integer k && (ic[k - 1] = ic[k] * strp[k] % p) < 0).count() >= 0
            && new java.util.function.LongBinaryOperator[1] instanceof java.util.function.LongBinaryOperator[] bn
            && (bn[0] = (a, b) -> b < 0 || b > a ? 0 : c[(int) a] * ic[(int) b] % p * ic[(int) (a - b)] % p
                * IntStream.range(0, cc).mapToLong(i -> pw[i][ex[i][(int) a] - ex[i][(int) b] - ex[i][(int) (a - b)]]).reduce(1L, (x, y) -> x * y % p) % p) != null
            ? LongStream.rangeClosed(0, n).map(k -> Long.valueOf(l + ((k - l) & 1)) instanceof Long h1 && Long.valueOf(Math.min(r, k) - ((k - Math.min(r, k)) & 1)) instanceof Long h2
                ? (h1 > h2 ? 0 : bn[0].applyAsLong(n, k) * (((bn[0].applyAsLong(k, (k - h1) / 2) - bn[0].applyAsLong(k, (k - h2) / 2 - 1)) % p + p) % p) % p) : 0).sum() % p : "");
    }
}
