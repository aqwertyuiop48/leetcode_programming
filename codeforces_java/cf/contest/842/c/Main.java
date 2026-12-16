import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0

                && (Integer) o[0] instanceof Integer n && new int[n + 2] instanceof int[] st
                && IntStream.range(0, n - 1).allMatch(i -> ++st[o[n + 1 + 2 * i] + 1] > 0 && ++st[o[n + 2 + 2 * i] + 1] > 0)
                && IntStream.rangeClosed(1, n).allMatch(v -> (st[v + 1] += st[v]) >= 0)
                && new int[n + 2] instanceof int[] pt && IntStream.rangeClosed(0, n + 1).allMatch(v -> (pt[v] = st[v]) >= 0)
                && new int[2 * n] instanceof int[] adj
                && IntStream.range(0, n - 1).allMatch(i -> (adj[pt[o[n + 1 + 2 * i]]++] = o[n + 2 + 2 * i]) > 0 && (adj[pt[o[n + 2 + 2 * i]]++] = o[n + 1 + 2 * i]) > 0)
                && new int[n + 1] instanceof int[] par && new int[n + 1] instanceof int[] ord && new int[2] instanceof int[] qc
                && (ord[0] = 1) > 0 && (qc[0] = 1) > 0
                && IntStream.range(0, n).allMatch(t -> (Integer) ord[t] instanceof Integer u
                        && IntStream.range(st[u], st[u + 1]).allMatch(e -> adj[e] == par[u] || (par[adj[e]] = u) > 0 && (ord[qc[0]++] = adj[e]) > 0))
                && new int[n + 1] instanceof int[] g0 && new int[4] instanceof int[] w
                && IntStream.range(1, n).allMatch(t -> (Integer) ord[t] instanceof Integer v && (w[0] = g0[par[v]]) >= 0 && (w[1] = o[v]) > 0
                        && IntStream.range(0, 60).anyMatch(z -> w[1] == 0 || ((w[2] = w[0] % w[1]) | (w[0] = w[1]) | (w[1] = w[2])) < 0) && (g0[v] = w[0]) > 0)
                && (Integer) o[1] instanceof Integer a1 && new int[n + 1] instanceof int[] ans && new int[n + 1] instanceof int[] cnt
                && IntStream.rangeClosed(1, a1).filter(d -> a1 % d == 0).toArray() instanceof int[] dv && (Integer) dv.length instanceof Integer D
                && new int[a1 + 1] instanceof int[] im && IntStream.range(0, D).allMatch(i -> (im[dv[i]] = i) >= 0)
                && new byte[D * D] instanceof byte[] tbl && IntStream.range(0, D * D).allMatch(k -> (tbl[k] = (byte) (dv[k / D] % dv[k % D] != 0 ? 1 : 0)) >= 0)
                && new int[n + 1] instanceof int[] bi
                && IntStream.range(1, n).allMatch(t -> (Integer) ord[t] instanceof Integer v && (w[0] = o[v]) > 0 && (w[1] = a1) > 0
                        && IntStream.range(0, 60).anyMatch(z -> w[1] == 0 || ((w[2] = w[0] % w[1]) | (w[0] = w[1]) | (w[1] = w[2])) < 0) && (bi[v] = im[w[0]] * D) >= 0)
                && new int[]{n - 1} instanceof int[] rem && (IntStream.range(0, D).map(i -> D - 1 - i).anyMatch(di -> rem[0] == 0 || IntStream.range(1, n).map(t -> ord[t]).allMatch(v -> (cnt[v] = cnt[par[v]] + tbl[bi[v] + di]) >= 0 && (cnt[v] > 1 || ans[v] != 0 || (ans[v] = dv[di]) > 0 && --rem[0] >= 0)) && false) || true)
                ? IntStream.rangeClosed(1, n).mapToObj(v -> "" + (v == 1 ? a1 : Math.max(ans[v], g0[v]))).collect(Collectors.joining(" ")) : "");
    }
}
