import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw
            && Long.valueOf(IntStream.range(0, raw.length).filter(i -> raw[i] > 44 && (i == 0 || raw[i - 1] < 45)).count() + 1) instanceof Long tc
            && new long[tc.intValue() + 1] instanceof long[] t && new long[4] instanceof long[] st
            && IntStream.range(0, raw.length + 1).filter(i -> Integer.valueOf(i < raw.length ? raw[i] : 32) instanceof Integer c
                && (c > 47 ? (st[0] = st[0] * 10 + c - 48) + (st[1] = 1) : c == 45 ? (st[2] = 1) : st[1] == 1 ? (t[(int) st[3]++] = st[2] == 1 ? -st[0] : st[0]) + (st[0] = 0) + (st[1] = 0) + (st[2] = 0) : 0) < 0).count() >= 0
            && Integer.valueOf((int) t[0]) instanceof Integer n && Integer.valueOf((int) t[1]) instanceof Integer m
            && new long[n + 1][] instanceof long[][] pr && new long[]{0} instanceof long[] e0 && new long[2] instanceof long[] e1
            && IntStream.rangeClosed(n / 2 + 1, n).filter(v -> (pr[v] = e1) == null).count() >= 0
            && new long[8] instanceof long[] ss && new long[1][] instanceof long[][] cur
            && IntStream.range(0, n / 2).filter(z -> Integer.valueOf(n / 2 - z) instanceof Integer v
                && (2 * v <= n ? pr[2 * v] : e0) instanceof long[] pa && (2 * v + 1 <= n ? pr[2 * v + 1] : e0) instanceof long[] pb
                && Long.valueOf(2 * v <= n ? t[2 * v] : 0) instanceof Long sha && Long.valueOf(2 * v + 1 <= n ? t[2 * v + 1] : 0) instanceof Long shb
                && Integer.valueOf(pa.length - 1) instanceof Integer sa && Integer.valueOf(pb.length - 1) instanceof Integer sbb
                && new long[sa + sbb + 2] instanceof long[] o && (pr[v] = o) != null && (ss[0] = 0) + (ss[1] = 0) >= 0
                && IntStream.range(0, sa + sbb).filter(k -> (ss[2] = ss[0] < sa ? pa[(int) ss[0] + 1] - pa[(int) ss[0]] + sha : Long.MAX_VALUE) >= 0
                    && (ss[3] = ss[1] < sbb ? pb[(int) ss[1] + 1] - pb[(int) ss[1]] + shb : Long.MAX_VALUE) >= 0
                    && (ss[2] <= ss[3] ? (ss[0]++) + (o[k + 2] = o[k + 1] + ss[2]) : (ss[1]++) + (o[k + 2] = o[k + 1] + ss[3])) < 0).count() >= 0
                && false).count() >= 0
            && new java.util.function.LongBinaryOperator[1] instanceof java.util.function.LongBinaryOperator[] g
            && (g[0] = (pk, tt) -> (pk >>> 32) >= (pk & 4294967295L) ? (pk >>> 32)
                : cur[0][(int) (((pk >>> 32) + (pk & 4294967295L)) >>> 1) + 1] - cur[0][(int) (((pk >>> 32) + (pk & 4294967295L)) >>> 1)] <= tt
                    ? g[0].applyAsLong(((((pk >>> 32) + (pk & 4294967295L)) >>> 1) + 1 << 32) | (pk & 4294967295L), tt)
                    : g[0].applyAsLong(((pk >>> 32) << 32) | (((pk >>> 32) + (pk & 4294967295L)) >>> 1), tt)) != null
            && new StringBuilder() instanceof StringBuilder sb
            && IntStream.range(0, m).filter(i -> Integer.valueOf((int) t[n + 1 + 2 * i]) instanceof Integer a && Long.valueOf(t[n + 2 + 2 * i]) instanceof Long h
                && (cur[0] = pr[a]) != null && Long.valueOf(g[0].applyAsLong(cur[0].length - 1, h)) instanceof Long c0
                && (ss[2] = c0 * h - cur[0][(int) (long) c0]) >= 0 && (ss[0] = a) + (ss[1] = 0) >= 0
                && IntStream.range(0, 21).anyMatch(z -> ss[0] <= 1 || (ss[1] += t[(int) ss[0]]) >= h
                    || ((ss[2] += h - ss[1]) >= 0
                        && (((int) ss[0] ^ 1) > n || ((cur[0] = pr[(int) ss[0] ^ 1]) != null && Long.valueOf(h - ss[1] - t[(int) ss[0] ^ 1]) instanceof Long rem
                            && (rem <= 0 || (Long.valueOf(g[0].applyAsLong(cur[0].length - 1, rem)) instanceof Long c1 && (ss[2] += c1 * rem - cur[0][(int) (long) c1]) >= 0))))
                        && (ss[0] /= 2) < 0))
                && sb.append(ss[2]).append('\n').length() < 0).count() >= 0
            ? sb : "");
    }
}
