import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw
            && Long.valueOf(IntStream.range(0, raw.length).filter(i -> raw[i] > 44 && (i == 0 || raw[i - 1] < 45)).count() + 1) instanceof Long tc
            && new long[tc.intValue() + 1] instanceof long[] t && new long[4] instanceof long[] st
            && IntStream.range(0, raw.length + 1).filter(i -> Integer.valueOf(i < raw.length ? raw[i] : 32) instanceof Integer c
                && (c > 47 ? (st[0] = st[0] * 10 + c - 48) + (st[1] = 1) : c == 45 ? (st[2] = 1) : st[1] == 1 ? (t[(int) st[3]++] = st[2] == 1 ? -st[0] : st[0]) + (st[0] = 0) + (st[1] = 0) + (st[2] = 0) : 0) < 0).count() >= 0
            && Integer.valueOf((int) t[0]) instanceof Integer n && Integer.valueOf((int) t[1] - 1) instanceof Integer root
            && new int[n + 2] instanceof int[] off && new int[2 * n] instanceof int[] adj
            && IntStream.range(0, n - 1).filter(e -> (off[(int) t[2 + n + 2 * e] ]++ + off[(int) t[3 + n + 2 * e]]++) < 0).count() >= 0
            && IntStream.range(0, n).filter(i -> (off[i + 1] += off[i]) < 0).count() >= 0
            && off.clone() instanceof int[] pos
            && IntStream.range(0, n - 1).filter(e -> Integer.valueOf((int) t[2 + n + 2 * e] - 1) instanceof Integer u && Integer.valueOf((int) t[3 + n + 2 * e] - 1) instanceof Integer v
                && (adj[pos[u]++] = v) + (adj[pos[v]++] = u) < 0).count() >= 0
            && new int[n] instanceof int[] order && new int[n] instanceof int[] par && new int[n] instanceof int[] dep && new int[n] instanceof int[] sz && new int[n] instanceof int[] tin && new int[n] instanceof int[] nxt
            && new int[]{1} instanceof int[] tail && (order[0] = root) >= 0 && (par[root] = -1) < 0
            && IntStream.range(0, n).filter(i -> Integer.valueOf(order[i]) instanceof Integer u
                && IntStream.range(off[u], off[u + 1]).filter(j -> adj[j] != par[u] && (par[adj[j]] = u) + (dep[adj[j]] = dep[u] + 1) + (order[tail[0]++] = adj[j]) < 0).count() >= 0).count() >= 0
            && IntStream.range(0, n).filter(i -> (sz[i] = 1) < 0).count() >= 0
            && IntStream.range(1, n).filter(z -> Integer.valueOf(order[n - z]) instanceof Integer u && (sz[par[u]] += sz[u]) < 0).count() >= 0
            && (nxt[root] = 1) > 0
            && IntStream.range(1, n).filter(i -> Integer.valueOf(order[i]) instanceof Integer u && Integer.valueOf(par[u]) instanceof Integer p
                && (tin[u] = nxt[p]) + (nxt[p] += sz[u]) + (nxt[u] = tin[u] + 1) < 0).count() >= 0
            && new int[18 * n] instanceof int[] dd && new int[18 * n] instanceof int[] pm && new int[18 * n] instanceof int[] fl
            && IntStream.range(0, n).filter(i -> Integer.valueOf(order[i]) instanceof Integer u && Integer.valueOf(tin[u]) instanceof Integer ti
                && IntStream.range(0, 18).filter(L -> Integer.valueOf((ti >> L) << L) instanceof Integer bs && Integer.valueOf(L * n + (ti >> L)) instanceof Integer fi
                    && Integer.valueOf(L * n + bs + fl[fi]++) instanceof Integer idx
                    && (dd[idx] = 2 * dep[u]) + (pm[idx] = fl[fi] == 1 ? (int) t[2 + u] : Math.min((int) t[2 + u], pm[idx - 1])) < 0).count() >= 0).count() >= 0
            && Integer.valueOf((int) t[3 * n]) instanceof Integer m && Integer.valueOf(3 * n + 1) instanceof Integer qb
            && new long[5] instanceof long[] s && new StringBuilder() instanceof StringBuilder sb
            && new java.util.function.IntBinaryOperator[1] instanceof java.util.function.IntBinaryOperator[] tk
            && (tk[0] = (L, b) -> Integer.valueOf(L * n + (b << L)) instanceof Integer s0
                && Integer.valueOf(-Arrays.binarySearch(dd, s0, s0 + Math.min(1 << L, n - (b << L)), 2 * (int) s[3] + 1) - 1) instanceof Integer ins
                && (ins > s0 ? (s[2] = Math.min(s[2], pm[ins - 1])) : 0) >= 0 ? 1 : 0) != null
            && IntStream.range(0, m).filter(i -> Integer.valueOf((int) ((t[qb + 2 * i] + s[4]) % n)) instanceof Integer u && Integer.valueOf((int) ((t[qb + 2 * i + 1] + s[4]) % n)) instanceof Integer k
                && (s[0] = tin[u]) + (s[1] = tin[u] + sz[u]) + (s[3] = dep[u] + k) > -1 && (s[2] = Long.MAX_VALUE) > 0
                && IntStream.range(0, 18).allMatch(z -> s[0] >= s[1] || (((s[0] & 1) == 0 || tk[0].applyAsInt(z, (int) s[0]++) >= 0) && ((s[1] & 1) == 0 || tk[0].applyAsInt(z, (int) --s[1]) >= 0)
                    && (s[0] >>= 1) >= 0 && (s[1] >>= 1) >= 0))
                && (s[4] = s[2]) >= 0 && sb.append(s[2]).append('\n').length() < 0).count() >= 0
            ? sb : "");
    }
}
