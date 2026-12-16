import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && (Integer) 18 instanceof Integer LG
                && IntStream.range(0, m).mapToLong(i -> ((long) o[4 + 3 * i] << 18) | i).sorted().toArray() instanceof long[] ord
                && ((Function<int[], IntUnaryOperator>) (d -> x -> new int[]{x} instanceof int[] c
                        && IntStream.range(0, n + 2).anyMatch(z -> !(d[c[0]] != c[0] && (d[c[0]] = d[d[c[0]]]) >= 0 && (c[0] = d[c[0]]) >= 0)) ? c[0] : -1)) instanceof Function<int[], IntUnaryOperator> mkf
                && new int[n + 1] instanceof int[] d1 && IntStream.rangeClosed(0, n).allMatch(i -> (d1[i] = i) >= 0) && mkf.apply(d1) instanceof IntUnaryOperator f1
                && new int[m] instanceof int[] inT && new int[n + 2] instanceof int[] st
                && IntStream.range(0, m).allMatch(k -> (Integer) (int) (ord[k] & 262143) instanceof Integer id && (Integer) f1.applyAsInt(o[2 + 3 * id]) instanceof Integer ra && (Integer) f1.applyAsInt(o[3 + 3 * id]) instanceof Integer rb
                        && (ra - rb == 0 || (d1[ra] = rb) >= 0 && (inT[id] = 1) > 0 && ++st[o[2 + 3 * id] + 1] > 0 && ++st[o[3 + 3 * id] + 1] > 0))
                && IntStream.rangeClosed(1, n).allMatch(v -> (st[v + 1] += st[v]) >= 0)
                && new int[n + 2] instanceof int[] pt && IntStream.rangeClosed(0, n + 1).allMatch(v -> (pt[v] = st[v]) >= 0)
                && new int[2 * n] instanceof int[] adj && new int[2 * n] instanceof int[] aei
                && IntStream.range(0, m).allMatch(i -> inT[i] == 0 || (adj[pt[o[2 + 3 * i]]] = o[3 + 3 * i]) > 0 && (aei[pt[o[2 + 3 * i]]++] = i) >= 0 && (adj[pt[o[3 + 3 * i]]] = o[2 + 3 * i]) > 0 && (aei[pt[o[3 + 3 * i]]++] = i) >= 0)
                && new int[n + 1] instanceof int[] par && new int[n + 1] instanceof int[] dep && new int[n + 1] instanceof int[] pw && new int[n + 1] instanceof int[] pe && new int[n + 1] instanceof int[] qu
                && (qu[0] = 1) > 0 && new int[]{1} instanceof int[] qc
                && IntStream.range(0, n).allMatch(z -> (Integer) qu[z] instanceof Integer v
                        && IntStream.range(st[v], st[v + 1]).allMatch(e -> adj[e] == par[v] || (par[adj[e]] = v) > 0 && (dep[adj[e]] = dep[v] + 1) > 0 && (pw[adj[e]] = o[4 + 3 * aei[e]]) > 0 && (pe[adj[e]] = aei[e]) >= 0 && (qu[qc[0]++] = adj[e]) > 0))
                && new int[LG * (n + 1)] instanceof int[] up && new int[LG * (n + 1)] instanceof int[] mx
                && IntStream.rangeClosed(1, n).allMatch(v -> (up[v] = par[v]) >= 0 && (mx[v] = pw[v]) >= 0)
                && IntStream.range(1, LG).allMatch(k -> IntStream.rangeClosed(1, n).allMatch(v -> (up[k * (n + 1) + v] = up[(k - 1) * (n + 1) + up[(k - 1) * (n + 1) + v]]) >= 0
                        && (mx[k * (n + 1) + v] = Math.max(mx[(k - 1) * (n + 1) + v], mx[(k - 1) * (n + 1) + up[(k - 1) * (n + 1) + v]])) >= 0))
                && new int[8] instanceof int[] w
                && ((IntPredicate) (zz -> (dep[w[0]] >= dep[w[1]] || (w[4] = w[0]) > 0 && (w[0] = w[1]) > 0 && (w[1] = w[4]) > 0) && (w[3] = 0) == 0
                        && (w[4] = dep[w[0]] - dep[w[1]]) >= 0
                        && IntStream.range(0, LG).allMatch(k -> (w[4] >> k & 1) == 0 || (w[3] = Math.max(w[3], mx[k * (n + 1) + w[0]])) >= 0 && (w[0] = up[k * (n + 1) + w[0]]) >= 0)
                        && (w[0] == w[1] ? (w[2] = w[0]) > 0
                                : IntStream.range(0, LG).allMatch(k -> up[(LG - 1 - k) * (n + 1) + w[0]] == up[(LG - 1 - k) * (n + 1) + w[1]]
                                        || (w[3] = Math.max(w[3], Math.max(mx[(LG - 1 - k) * (n + 1) + w[0]], mx[(LG - 1 - k) * (n + 1) + w[1]]))) >= 0
                                                && (w[0] = up[(LG - 1 - k) * (n + 1) + w[0]]) > 0 && (w[1] = up[(LG - 1 - k) * (n + 1) + w[1]]) > 0)
                                        && (w[3] = Math.max(w[3], Math.max(pw[w[0]], pw[w[1]]))) >= 0 && (w[2] = par[w[0]]) > 0))) instanceof IntPredicate lca
                && new int[n + 1] instanceof int[] d2 && IntStream.rangeClosed(0, n).allMatch(i -> (d2[i] = i) >= 0) && mkf.apply(d2) instanceof IntUnaryOperator f2
                && new int[m] instanceof int[] ans && new int[m] instanceof int[] cov
                && IntStream.range(0, m).allMatch(i -> (cov[i] = Integer.MAX_VALUE) > 0)
                && IntStream.range(0, m).allMatch(k -> (Integer) (int) (ord[k] & 262143) instanceof Integer id
                        && (inT[id] == 1 || (w[0] = o[2 + 3 * id]) > 0 && (w[1] = o[3 + 3 * id]) > 0 && lca.test(0) && (ans[id] = w[3] - 1) > -2
                                && (Integer) w[2] instanceof Integer l
                                && IntStream.range(2, 4).allMatch(s -> (w[5] = f2.applyAsInt(o[s + 3 * id])) > 0
                                        && IntStream.range(0, n + 1).anyMatch(z -> !(dep[w[5]] > dep[l] && (cov[pe[w[5]]] = o[4 + 3 * id]) > 0 && (d2[w[5]] = par[w[5]]) > 0 && (w[5] = f2.applyAsInt(w[5])) > 0)) || true)))
                ? IntStream.range(0, m).mapToObj(i -> "" + (inT[i] == 1 ? (cov[i] == Integer.MAX_VALUE ? -1 : cov[i] - 1) : ans[i])).collect(Collectors.joining(" ")) + "\n" : "");
    }
}
