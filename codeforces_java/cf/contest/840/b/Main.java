import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m
                && (Boolean) (IntStream.rangeClosed(1, n).filter(v -> o[1 + v] == 1).count() % 2 == 1) instanceof Boolean odd
                && (Integer) IntStream.rangeClosed(1, n).filter(v -> o[1 + v] == -1).findFirst().orElse(0) instanceof Integer fr
                && (!odd || fr > 0)
                && new int[n + 2] instanceof int[] t && IntStream.rangeClosed(1, n).allMatch(v -> (t[v] = o[1 + v] == 1 ? 1 : 0) >= 0) && (fr == 0 || !odd || (t[fr] = 1) == 1)
                && new int[n + 2] instanceof int[] st && IntStream.range(0, m).allMatch(i -> ++st[o[2 + n + 2 * i] + 1] > 0 && ++st[o[3 + n + 2 * i] + 1] > 0)
                && IntStream.rangeClosed(1, n).allMatch(v -> (st[v + 1] += st[v]) >= 0)
                && new int[n + 2] instanceof int[] pt && IntStream.rangeClosed(0, n + 1).allMatch(v -> (pt[v] = st[v]) >= 0)
                && new int[2 * m + 1] instanceof int[] adj && new int[2 * m + 1] instanceof int[] aei
                && IntStream.range(0, m).allMatch(i -> (adj[pt[o[2 + n + 2 * i]]] = o[3 + n + 2 * i]) > 0 && (aei[pt[o[2 + n + 2 * i]]++] = i + 1) > 0 && (adj[pt[o[3 + n + 2 * i]]] = o[2 + n + 2 * i]) > 0 && (aei[pt[o[3 + n + 2 * i]]++] = i + 1) > 0)
                && new int[n + 1] instanceof int[] par && new int[n + 1] instanceof int[] pe && new int[n + 1] instanceof int[] od && new boolean[n + 1] instanceof boolean[] seen && new int[1] instanceof int[] qc
                && (od[0] = 1) > 0 && (qc[0] = 1) > 0 && (seen[1] = true)
                && IntStream.range(0, n).allMatch(z -> z >= qc[0] || (Integer) od[z] instanceof Integer u
                        && IntStream.range(st[u], st[u + 1]).allMatch(e -> seen[adj[e]] || (seen[adj[e]] = true) && (par[adj[e]] = u) > 0 && (pe[adj[e]] = aei[e]) > 0 && (od[qc[0]++] = adj[e]) > 0))
                && new boolean[m + 1] instanceof boolean[] sel
                && IntStream.range(1, n).allMatch(z -> (Integer) od[n - z] instanceof Integer v && (t[v] == 0 || (sel[pe[v]] = true) && (t[par[v]] ^= 1) >= 0))
                && IntStream.rangeClosed(1, m).filter(i -> sel[i]).toArray() instanceof int[] res
                ? res.length + "\n" + IntStream.of(res).mapToObj(String::valueOf).collect(Collectors.joining("\n")) + (res.length > 0 ? "\n" : "") : "-1\n");
    }
}
