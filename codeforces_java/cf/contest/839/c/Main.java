import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n
                && new int[n + 2] instanceof int[] st && IntStream.range(0, n - 1).allMatch(i -> ++st[o[1 + 2 * i] + 1] > 0 && ++st[o[2 + 2 * i] + 1] > 0)
                && IntStream.rangeClosed(1, n).allMatch(v -> (st[v + 1] += st[v]) >= 0)
                && new int[n + 2] instanceof int[] pt && IntStream.rangeClosed(0, n + 1).allMatch(v -> (pt[v] = st[v]) >= 0)
                && new int[2 * n] instanceof int[] adj
                && IntStream.range(0, n - 1).allMatch(i -> (adj[pt[o[1 + 2 * i]]++] = o[2 + 2 * i]) > 0 && (adj[pt[o[2 + 2 * i]]++] = o[1 + 2 * i]) > 0)
                && new int[n + 1] instanceof int[] qu && new int[n + 1] instanceof int[] par && new double[n + 1] instanceof double[] pr && new int[1] instanceof int[] qe
                && (qu[0] = 1) > 0 && (qe[0] = 1) > 0 && (pr[1] = 1) > 0
                ? IntStream.range(0, n).mapToDouble(t -> (Integer) qu[t] instanceof Integer v
                        && (IntStream.range(st[v], st[v + 1]).filter(e -> adj[e] != par[v]).map(e -> (par[adj[e]] = v) > 0 && (pr[adj[e]] = pr[v] / (st[v + 1] - st[v] - (v == 1 ? 0 : 1))) > 0 && (qu[qe[0]++] = adj[e]) > 0 ? 1 : 0).sum() >= 0)
                        ? (v == 1 ? 0 : pr[v]) : 0).sum() : "");
    }
}
