import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n
                && new int[n + 3] instanceof int[] st
                && IntStream.rangeClosed(2, n).allMatch(v -> ++st[o[n + v - 1] + 1] > 0)
                && IntStream.rangeClosed(0, n + 1).allMatch(v -> (st[v + 1] += st[v]) >= 0)
                && new int[n + 2] instanceof int[] pt && IntStream.rangeClosed(0, n + 1).allMatch(v -> (pt[v] = st[v]) >= 0)
                && new int[n + 1] instanceof int[] adj
                && IntStream.rangeClosed(2, n).allMatch(v -> (adj[pt[o[n + v - 1]]++] = v) > 0)
                && new int[n + 1] instanceof int[] dep && new int[n + 1] instanceof int[] qu && new int[2] instanceof int[] qc
                && (qu[0] = 1) > 0 && (qc[0] = 1) > 0
                && IntStream.range(0, n).allMatch(t -> (Integer) qu[t] instanceof Integer u
                        && IntStream.range(st[u], st[u + 1]).allMatch(e -> (dep[adj[e]] = dep[u] + 1) > 0 && (qu[qc[0]++] = adj[e]) > 0))
                && (Integer) (dep[IntStream.rangeClosed(1, n).filter(v -> st[v + 1] == st[v]).findFirst().getAsInt()] & 1) instanceof Integer lp
                && (Integer) IntStream.rangeClosed(1, n).filter(v -> (dep[v] & 1) == lp).map(v -> o[v]).reduce(0, (a, b) -> a ^ b) instanceof Integer X
                && (Long) IntStream.rangeClosed(1, n).filter(v -> (dep[v] & 1) == lp).count() instanceof Long cs
                && (Long) (n - cs) instanceof Long ct
                && new int[1 << 24] instanceof int[] cnt
                && IntStream.rangeClosed(1, n).allMatch(v -> (dep[v] & 1) == lp || ++cnt[o[v]] > 0)
                ? (X == 0 ? cs * (cs - 1) / 2 + ct * (ct - 1) / 2 : 0L) + IntStream.rangeClosed(1, n).filter(v -> (dep[v] & 1) == lp).mapToLong(v -> cnt[o[v] ^ X]).sum() : "");
    }
}
