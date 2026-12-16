import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer x
                && new int[n + 3] instanceof int[] st
                && IntStream.range(0, n - 1).allMatch(i -> ++st[o[2 + 2 * i] + 1] > 0 && ++st[o[3 + 2 * i] + 1] > 0)
                && IntStream.rangeClosed(0, n + 1).allMatch(v -> (st[v + 1] += st[v]) >= 0)
                && new int[n + 2] instanceof int[] pt && IntStream.rangeClosed(0, n + 1).allMatch(v -> (pt[v] = st[v]) >= 0)
                && new int[2 * n] instanceof int[] adj
                && IntStream.range(0, n - 1).allMatch(i -> (adj[pt[o[2 + 2 * i]]++] = o[3 + 2 * i]) > 0 && (adj[pt[o[3 + 2 * i]]++] = o[2 + 2 * i]) > 0)
                && new int[n + 1] instanceof int[] da && new int[n + 1] instanceof int[] qa && new int[1] instanceof int[] ca && IntStream.rangeClosed(0, n).allMatch(v -> (da[v] = -1) < 0)
                && (qa[0] = 1) > 0 && (da[1] = 0) == 0 && (ca[0] = 1) > 0
                && IntStream.range(0, n).allMatch(t -> IntStream.range(st[qa[t]], st[qa[t] + 1]).allMatch(e -> da[adj[e]] >= 0 || (da[adj[e]] = da[qa[t]] + 1) > 0 && (qa[ca[0]++] = adj[e]) > 0))
                && new int[n + 1] instanceof int[] db && new int[n + 1] instanceof int[] qb && new int[1] instanceof int[] cb && IntStream.rangeClosed(0, n).allMatch(v -> (db[v] = -1) < 0)
                && (qb[0] = x) > 0 && (db[x] = 0) == 0 && (cb[0] = 1) > 0
                && IntStream.range(0, n).allMatch(t -> IntStream.range(st[qb[t]], st[qb[t] + 1]).allMatch(e -> db[adj[e]] >= 0 || (db[adj[e]] = db[qb[t]] + 1) > 0 && (qb[cb[0]++] = adj[e]) > 0))
                ? 2 * IntStream.rangeClosed(1, n).filter(v -> db[v] < da[v]).map(v -> da[v]).max().getAsInt() : "");
    }
}
