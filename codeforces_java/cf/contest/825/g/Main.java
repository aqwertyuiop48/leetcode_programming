import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer q
                && new int[n + 2] instanceof int[] st
                && IntStream.range(0, n - 1).allMatch(i -> ++st[o[2 + 2 * i] + 1] > 0 && ++st[o[3 + 2 * i] + 1] > 0)
                && IntStream.rangeClosed(1, n).allMatch(v -> (st[v + 1] += st[v]) >= 0)
                && new int[n + 2] instanceof int[] pt && IntStream.rangeClosed(0, n + 1).allMatch(v -> (pt[v] = st[v]) >= 0)
                && new int[2 * n] instanceof int[] adj
                && IntStream.range(0, n - 1).allMatch(i -> (adj[pt[o[2 + 2 * i]]++] = o[3 + 2 * i]) > 0 && (adj[pt[o[3 + 2 * i]]++] = o[2 + 2 * i]) > 0)
                && new int[n + 1] instanceof int[] dpv && new int[n + 1] instanceof int[] par && new int[n + 1] instanceof int[] qu
                && new int[]{0, Integer.MAX_VALUE, 0, 0} instanceof int[] w && new StringBuilder() instanceof StringBuilder sb
                && IntStream.range(0, q).allMatch(i -> (Integer) ((o[3 + 2 * (n - 1) + 2 * i] + w[2]) % n + 1) instanceof Integer x
                        && (o[2 + 2 * (n - 1) + 2 * i] == 1
                                ? (w[0] == 1 || (w[0] = 1) == 1 && (dpv[x] = x) > 0 && (qu[0] = x) > 0 && (w[3] = 1) > 0
                                        && IntStream.range(0, n).allMatch(z -> (Integer) qu[z] instanceof Integer u
                                                && IntStream.range(st[u], st[u + 1]).allMatch(e -> adj[e] == par[u] || (par[adj[e]] = u) > 0 && (dpv[adj[e]] = Math.min(dpv[u], adj[e])) > 0 && (qu[w[3]++] = adj[e]) > 0)))
                                        && (w[1] = Math.min(w[1], dpv[x])) > 0
                                : (w[2] = Math.min(dpv[x], w[1])) > 0 && sb.append(w[2]).append('\n') != null))
                ? sb.toString() : "");
    }
}
