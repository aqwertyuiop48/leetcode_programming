import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw
            && Long.valueOf(IntStream.range(0, raw.length).filter(i -> raw[i] > 44 && (i == 0 || raw[i - 1] < 45)).count() + 1) instanceof Long tc
            && new long[tc.intValue() + 1] instanceof long[] t && new long[4] instanceof long[] st
            && IntStream.range(0, raw.length + 1).filter(i -> Integer.valueOf(i < raw.length ? raw[i] : 32) instanceof Integer c
                && (c > 47 ? (st[0] = st[0] * 10 + c - 48) + (st[1] = 1) : c == 45 ? (st[2] = 1) : st[1] == 1 ? (t[(int) st[3]++] = st[2] == 1 ? -st[0] : st[0]) + (st[0] = 0) + (st[1] = 0) + (st[2] = 0) : 0) < 0).count() >= 0
            && Integer.valueOf((int) t[0]) instanceof Integer n && Integer.valueOf((int) t[1]) instanceof Integer m && Integer.valueOf((int) t[2 + 3 * m] - 1) instanceof Integer src
            && new int[n + 2] instanceof int[] off && new int[m] instanceof int[] to && new int[m] instanceof int[] wt
            && IntStream.range(0, m).filter(e -> off[(int) t[2 + 3 * e]]++ < 0).count() >= 0
            && IntStream.range(0, n).filter(i -> (off[i + 1] += off[i]) < 0).count() >= 0
            && off.clone() instanceof int[] ptr && off.clone() instanceof int[] pos
            && IntStream.range(0, m).filter(e -> Integer.valueOf(pos[(int) t[2 + 3 * e] - 1]++) instanceof Integer p && (to[p] = (int) t[3 + 3 * e] - 1) + (wt[p] = (int) t[4 + 3 * e]) < 0).count() >= 0
            && new int[n] instanceof int[] num && new int[n] instanceof int[] low && new int[n] instanceof int[] cs && new int[n] instanceof int[] ss2 && new int[n] instanceof int[] comp && new int[n] instanceof int[] pop
            && IntStream.range(0, n).filter(i -> (comp[i] = -1) > 0).count() >= 0
            && new int[8] instanceof int[] c
            && (num[src] = low[src] = c[2] = 1) > 0 && (cs[0] = src) + (ss2[0] = src) >= 0 && (c[0] = 1) + (c[1] = 1) > 0
            && IntStream.range(0, m + 3 * n + 5).filter(z -> c[0] == 0 || (c[4] == 1
                ? (Integer.valueOf(ss2[--c[1]]) instanceof Integer x && (comp[x] = c[3]) + (pop[c[5]++] = x) >= 0
                    && (x - cs[c[0] - 1] != 0 || ((c[4] = 0) + c[3]++ + (c[0]--) >= 0)) && false)
                : (Integer.valueOf(cs[c[0] - 1]) instanceof Integer u && (ptr[u] < off[u + 1]
                    ? (Integer.valueOf(to[ptr[u]++]) instanceof Integer v && (num[v] == 0 ? (num[v] = low[v] = ++c[2]) + (cs[c[0]++] = v) + (ss2[c[1]++] = v) >= 0
                        : (comp[v] < 0 ? (low[u] = Math.min(low[u], num[v])) >= 0 : true)))
                    : (low[u] == num[u] ? (c[4] = 1) >= 0 : (c[0]-- >= 0 && (low[cs[c[0] - 1]] = Math.min(low[cs[c[0] - 1]], low[u])) >= 0))) && false))).count() >= 0
            && new long[c[3] + 1] instanceof long[] ins && new long[c[3] + 1] instanceof long[] mx
            && IntStream.range(0, c[5]).filter(k -> Integer.valueOf(pop[k]) instanceof Integer u && Integer.valueOf(comp[u]) instanceof Integer cu
                && IntStream.range(off[u], off[u + 1]).filter(e -> Integer.valueOf(comp[to[e]]) instanceof Integer cv
                    && (cv - cu == 0 ? (ins[cu] += LongStream.of((long) ((Math.sqrt(8.0 * wt[e] + 1) - 1) / 2)).map(x -> x - (x * (x + 1) / 2 > wt[e] ? 1 : 0)).map(x -> x + ((x + 1) * (x + 2) / 2 <= wt[e] ? 1 : 0)).map(x -> (x + 1) * wt[e] - x * (x + 1) * (x + 2) / 6).sum())
                        : (mx[cu] = Math.max(mx[cu], wt[e] + ins[cv] + mx[cv]))) < 0).count() >= 0).count() >= 0
            ? ins[c[3] - 1] + mx[c[3] - 1] : "");
    }
}
