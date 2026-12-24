import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[1]) | (ps[1] = 0) | (ps[2] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && (Integer) o[2] instanceof Integer k
                && new int[n + 2] instanceof int[] deg && new int[n] instanceof int[] indeg && new int[m] instanceof int[] adj && new int[n + 2] instanceof int[] fp && new int[n] instanceof int[] ord && new int[2] instanceof int[] st
                && new int[n] instanceof int[] lo && new int[n] instanceof int[] hi && new int[n] instanceof int[] val && new int[k + 2] instanceof int[] cov && (Long) 1048575L instanceof Long MK
                && IntStream.range(0, m).allMatch(e -> ++deg[o[3 + n + 2 * e]] > 0 && ++indeg[o[4 + n + 2 * e] - 1] > 0)
                && IntStream.rangeClosed(1, n).allMatch(i -> (deg[i] += deg[i - 1]) >= 0)
                && IntStream.rangeClosed(1, n).allMatch(i -> (fp[i] = deg[i - 1]) >= 0)
                && IntStream.range(0, m).allMatch(e -> (adj[fp[o[3 + n + 2 * e]]++] = o[4 + n + 2 * e] - 1) >= 0)
                && IntStream.range(0, n).allMatch(v -> indeg[v] != 0 || (ord[st[1]++] = v) >= 0)
                && IntStream.range(0, n).allMatch(z -> z >= st[1] || ((Integer) ord[z] instanceof Integer v && IntStream.range(deg[v], deg[v + 1]).allMatch(j -> --indeg[adj[j]] != 0 || (ord[st[1]++] = adj[j]) >= 0)))
                && st[1] == n
                && IntStream.range(0, n).allMatch(v -> (lo[v] = Math.max(1, o[3 + v])) > 0 && (hi[v] = o[3 + v] > 0 ? o[3 + v] : k) > 0 && (o[3 + v] == 0 || (cov[o[3 + v]] = 1) > 0))
                && IntStream.range(0, n).allMatch(z -> (Integer) ord[n - 1 - z] instanceof Integer v && IntStream.range(deg[v], deg[v + 1]).allMatch(j -> (lo[v] = Math.max(lo[v], lo[adj[j]] + 1)) > 0))
                && IntStream.range(0, n).allMatch(z -> (Integer) ord[z] instanceof Integer v && IntStream.range(deg[v], deg[v + 1]).allMatch(j -> (hi[adj[j]] = Math.min(hi[adj[j]], hi[v] - 1)) > -1000000))
                && IntStream.range(0, n).allMatch(v -> lo[v] <= hi[v])
                && IntStream.range(0, n).filter(v -> o[3 + v] == 0).mapToLong(v -> (long) lo[v] << 20 | v).sorted().toArray() instanceof long[] fk && new PriorityQueue<Long>() instanceof PriorityQueue<Long> pq && (st[0] = 0) == 0
                && IntStream.rangeClosed(1, k).allMatch(r -> (IntStream.range(0, n + 1).anyMatch(z -> !(st[0] < fk.length && (fk[st[0]] >> 20) <= r && pq.add((long) hi[(int) (fk[st[0]] & MK)] << 20 | (fk[st[0]] & MK)) && ++st[0] > 0)) || true)
                        && (cov[r] == 1 || (IntStream.range(0, n + 1).anyMatch(z -> !(!pq.isEmpty() && (pq.peek() >> 20) < r && pq.poll() != null)) || true) && !pq.isEmpty() && (Long) pq.poll() instanceof Long w && (val[(int) (w & MK)] = r) > 0))
                && IntStream.range(0, n).allMatch(v -> val[v] > 0 || o[3 + v] == 0 || (val[v] = o[3 + v]) > 0)
                && new int[n] instanceof int[] lo2
                && IntStream.range(0, n).allMatch(v -> (lo2[v] = Math.max(1, val[v])) > 0)
                && IntStream.range(0, n).allMatch(z -> (Integer) ord[n - 1 - z] instanceof Integer v && IntStream.range(deg[v], deg[v + 1]).allMatch(j -> (lo2[v] = Math.max(lo2[v], lo2[adj[j]] + 1)) > 0))
                && IntStream.range(0, n).map(v -> val[v] > 0 ? val[v] : lo2[v]).toArray() instanceof int[] rk
                && IntStream.range(0, n).allMatch(v -> rk[v] <= k)
                && IntStream.range(0, m).allMatch(e -> rk[o[3 + n + 2 * e] - 1] > rk[o[4 + n + 2 * e] - 1])
                ? Arrays.stream(rk).mapToObj(Integer::toString).collect(Collectors.joining(" ")) : "-1");
    }
}
