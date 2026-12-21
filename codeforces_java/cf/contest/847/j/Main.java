
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m
                && new int[m] instanceof int[] eu && new int[m] instanceof int[] ev && new int[n + 2] instanceof int[] deg && new int[n + 2] instanceof int[] as && new int[n + 2] instanceof int[] ps2
                && new int[2 * m + 1] instanceof int[] adj && new int[n + 2] instanceof int[] seen && new int[n + 2] instanceof int[] qu && new int[n + 2] instanceof int[] pe && new int[10] instanceof int[] h
                && IntStream.range(0, m).allMatch(e -> ++as[o[2 + 2 * e] + 1] > 0 && ++as[o[3 + 2 * e] + 1] > 0
                        && (deg[o[2 + 2 * e]] <= deg[o[3 + 2 * e]] ? (eu[e] = o[2 + 2 * e]) > 0 && (ev[e] = o[3 + 2 * e]) > 0 : (eu[e] = o[3 + 2 * e]) > 0 && (ev[e] = o[2 + 2 * e]) > 0) && ++deg[eu[e]] > 0)
                && IntStream.range(0, n + 1).allMatch(v -> (as[v + 1] += as[v]) >= 0 && (ps2[v] = as[v]) >= 0)
                && IntStream.range(0, m).allMatch(e -> (adj[ps2[o[2 + 2 * e]]++] = e) >= 0 && (adj[ps2[o[3 + 2 * e]]++] = e) >= 0)
                && ((IntPredicate) (s -> ++h[7] > 0 && (qu[0] = s) > 0 && (seen[s] = h[7]) > 0 && (h[0] = 0) == 0 && (h[1] = 1) > 0 && (h[2] = 0) == 0
                        && (IntStream.range(0, n).anyMatch(z2 -> h[0] >= h[1] || h[2] != 0 || ((h[3] = qu[h[0]++]) > 0 && IntStream.range(as[h[3]], as[h[3] + 1]).allMatch(t -> adj[t] >= 0 && (eu[adj[t]] != h[3] || seen[ev[adj[t]]] == h[7]
                                || ((seen[ev[adj[t]]] = h[7]) > 0 && (pe[ev[adj[t]]] = adj[t]) >= 0 && (qu[h[1]++] = ev[adj[t]]) > 0 && (deg[ev[adj[t]]] > h[5] - 2 || (h[2] = ev[adj[t]]) > 0 || true) || true))) && false)) || true)
                        && h[2] != 0
                        && (IntStream.range(0, n + 1).anyMatch(z3 -> h[2] == s || ((h[3] = eu[pe[h[2]]]) > 0 && --deg[h[3]] >= 0 && ++deg[h[2]] > 0 && (ev[pe[h[2]]] = h[2]) > 0 && (eu[pe[h[2]]] = h[2]) > 0 && (ev[pe[h[2]]] = h[3]) > 0 && (h[2] = h[3]) > 0 && false)) || true))) instanceof IntPredicate fix
                && (IntStream.range(0, 3000000).anyMatch(z -> (h[5] = IntStream.rangeClosed(1, n).map(v -> deg[v]).max().getAsInt()) >= 0 && !fix.test(IntStream.rangeClosed(1, n).filter(v -> deg[v] == h[5]).findFirst().getAsInt())) || true)
                ? h[5] + "\n" + IntStream.range(0, m).mapToObj(e -> eu[e] + " " + ev[e]).collect(Collectors.joining("\n")) : "");
    }
}
