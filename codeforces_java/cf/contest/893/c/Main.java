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
            && IntStream.range(0, n).toArray() instanceof int[] p && new int[n] instanceof int[] sz
            && IntStream.range(0, n).filter(i -> (sz[i] = 1) < 0).count() >= 0
            && new java.util.function.IntUnaryOperator[1] instanceof java.util.function.IntUnaryOperator[] f
            && (f[0] = x -> p[x] == x ? x : f[0].applyAsInt(p[x])) != null
            && IntStream.range(0, m).filter(i -> Integer.valueOf(f[0].applyAsInt((int) t[n + 2 + 2 * i] - 1)) instanceof Integer a
                && Integer.valueOf(f[0].applyAsInt((int) t[n + 3 + 2 * i] - 1)) instanceof Integer b && a - b != 0
                && Integer.valueOf(sz[a] < sz[b] ? a : b) instanceof Integer lo && Integer.valueOf(a + b - lo) instanceof Integer hi
                && (p[lo] = hi) + (sz[hi] += sz[lo]) < 0).count() >= 0
            && new long[n] instanceof long[] mn && IntStream.range(0, n).filter(i -> (mn[i] = Long.MAX_VALUE) < 0).count() >= 0
            && IntStream.range(0, n).filter(i -> Integer.valueOf(f[0].applyAsInt(i)) instanceof Integer r && (mn[r] = Math.min(mn[r], t[2 + i])) < 0).count() >= 0
            ? LongStream.of(mn).filter(x -> x != Long.MAX_VALUE).sum() : "");
    }
}
