
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && (Integer) o[2] instanceof Integer k && (Integer) o[3] instanceof Integer q
                && new int[n + 1] instanceof int[] par && new int[m + 1] instanceof int[] last
                && IntStream.range(0, k).allMatch(i -> (par[o[4 + 2 * i]] = last[o[5 + 2 * i]]) >= 0 && (last[o[5 + 2 * i]] = o[4 + 2 * i]) > 0)
                && new int[n + 3] instanceof int[] st
                && IntStream.rangeClosed(1, n).allMatch(v -> ++st[par[v] + 1] > 0)
                && IntStream.rangeClosed(0, n + 1).allMatch(v -> (st[v + 1] += st[v]) >= 0)
                && new int[n + 2] instanceof int[] pt && IntStream.rangeClosed(0, n + 1).allMatch(v -> (pt[v] = st[v]) >= 0)
                && new int[n + 1] instanceof int[] adj
                && IntStream.rangeClosed(1, n).allMatch(v -> (adj[pt[par[v]]++] = v) > 0)
                && new int[n + 2] instanceof int[] ptr && IntStream.rangeClosed(0, n + 1).allMatch(v -> (ptr[v] = st[v]) >= 0)
                && new int[n + 2] instanceof int[] stk && new int[n + 1] instanceof int[] dep && new int[n + 1] instanceof int[] tin && new int[n + 1] instanceof int[] tout && new int[2] instanceof int[] h
                && (h[0] = 1) > 0
                && (IntStream.range(0, 2 * n + 3).anyMatch(z -> !(h[0] > 0 && ((Integer) stk[h[0] - 1] instanceof Integer v
                        && (ptr[v] < st[v + 1] ? (Integer) adj[ptr[v]++] instanceof Integer c && (dep[c] = dep[v] + 1) >= 0 && (tin[c] = ++h[1]) > 0 && (stk[h[0]++] = c) > 0
                                : (tout[v] = h[1] + 1) > 0 && --h[0] >= 0)))) || true)
                ? IntStream.range(0, q).mapToObj(j -> (Integer) o[4 + 2 * k + 2 * j] instanceof Integer x && (Integer) last[o[5 + 2 * k + 2 * j]] instanceof Integer t
                        && t != 0 && t != x && tin[t] >= tin[x] && tin[t] < tout[x] ? tout[x] - tin[x] : 0).map(String::valueOf).collect(Collectors.joining("\n")) : "");
    }
}
