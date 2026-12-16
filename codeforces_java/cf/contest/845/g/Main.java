import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0

                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && new int[n + 2] instanceof int[] st
                && IntStream.range(0, m).allMatch(i -> ++st[o[2 + 3 * i] + 1] > 0 && ++st[o[3 + 3 * i] + 1] > 0)
                && IntStream.rangeClosed(1, n).allMatch(v -> (st[v + 1] += st[v]) >= 0)
                && new int[n + 2] instanceof int[] pt && IntStream.rangeClosed(0, n + 1).allMatch(v -> (pt[v] = st[v]) >= 0)
                && new int[2 * m] instanceof int[] adj && new int[2 * m] instanceof int[] aw
                && IntStream.range(0, m).allMatch(i -> (adj[pt[o[2 + 3 * i]]] = o[3 + 3 * i]) > 0 && (aw[pt[o[2 + 3 * i]]++] = o[4 + 3 * i]) >= 0
                        && (adj[pt[o[3 + 3 * i]]] = o[2 + 3 * i]) > 0 && (aw[pt[o[3 + 3 * i]]++] = o[4 + 3 * i]) >= 0)
                && new int[n + 1] instanceof int[] x && new int[n + 1] instanceof int[] vis && new int[n + 1] instanceof int[] ord && new int[2] instanceof int[] qc
                && (ord[0] = 1) > 0 && (vis[1] = 1) > 0 && (qc[0] = 1) > 0
                && IntStream.range(0, n).allMatch(t -> t >= qc[0] || (Integer) ord[t] instanceof Integer u
                        && IntStream.range(st[u], st[u + 1]).allMatch(e -> vis[adj[e]] == 1 || (vis[adj[e]] = 1) > 0 && (x[adj[e]] = x[u] ^ aw[e]) >= 0 && (ord[qc[0]++] = adj[e]) > 0))
                && new int[31] instanceof int[] b && new int[2] instanceof int[] c
                && IntStream.range(0, m).allMatch(i -> (c[0] = x[o[2 + 3 * i]] ^ x[o[3 + 3 * i]] ^ o[4 + 3 * i]) >= 0
                        && (IntStream.range(0, 30).map(k -> 29 - k).anyMatch(k -> (c[0] >> k & 1) != 0 && (b[k] == 0 ? (b[k] = c[0]) > 0 : (c[0] ^= b[k]) < 0)) || true))
                && (c[1] = x[n]) >= 0 && IntStream.range(0, 30).map(k -> 29 - k).allMatch(k -> (c[1] = Math.min(c[1], c[1] ^ b[k])) >= 0)
                ? c[1] : "");
    }
}
