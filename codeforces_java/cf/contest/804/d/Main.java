import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && (Integer) o[2] instanceof Integer q
                && new int[n + 2] instanceof int[] deg && new int[n + 2] instanceof int[] ad && new int[2 * m + 2] instanceof int[] to && new int[n + 1] instanceof int[] fill
                && IntStream.range(0, m).allMatch(e -> ++deg[o[3 + 2 * e] - 1] > 0 && ++deg[o[4 + 2 * e] - 1] > 0)
                && IntStream.range(0, n).allMatch(v -> (ad[v + 1] = ad[v] + deg[v]) >= 0)
                && IntStream.range(0, m).allMatch(e -> (Integer) (o[3 + 2 * e] - 1) instanceof Integer a && (Integer) (o[4 + 2 * e] - 1) instanceof Integer b
                        && (to[ad[a] + fill[a]++] = b) >= 0 && (to[ad[b] + fill[b]++] = a) >= 0)
                && new int[3][n] instanceof int[][] ds && IntStream.range(0, 3 * n).allMatch(i -> (ds[i / n][i % n] = -1) < 0)
                && new int[n] instanceof int[] qq && new int[4] instanceof int[] h
                && ((IntBinaryOperator) ((src, di) -> (ds[di][src] = 0) == 0 && (qq[h[0]] = src) >= 0 && (h[1] = h[0]) >= 0 && (h[2] = h[0] + 1) > 0
                        && (IntStream.range(0, n).anyMatch(z -> !(h[1] < h[2] && (Integer) qq[h[1]++] instanceof Integer v
                                && IntStream.range(ad[v], ad[v + 1]).allMatch(e -> ds[di][to[e]] >= 0 || (ds[di][to[e]] = ds[di][v] + 1) > 0 && (qq[h[2]++] = to[e]) >= 0))) || true)
                        ? h[2] - h[0] : 0)) instanceof IntBinaryOperator bfs
                && new int[n] instanceof int[] cid && new int[n + 1] instanceof int[] cs && new int[n + 1] instanceof int[] cd && new int[n + 2] instanceof int[] off && new int[n] instanceof int[] ecc
                && new int[2] instanceof int[] nc && new long[2 * n + 2 * n] instanceof long[] sc && new long[2 * n + 2 * n] instanceof long[] ss
                && IntStream.range(0, n).allMatch(x -> ds[0][x] >= 0 || (Integer) nc[0] instanceof Integer c && (h[0] = nc[1]) >= 0
                        && (Integer) bfs.applyAsInt(x, 0) instanceof Integer size
                        && (Integer) bfs.applyAsInt(qq[h[0] + size - 1], 1) instanceof Integer s1
                        && (Integer) qq[h[0] + size - 1] instanceof Integer v
                        && (Integer) bfs.applyAsInt(v, 2) instanceof Integer s2
                        && (cs[c] = size) > 0 && (cd[c] = ds[1][v]) >= 0 && (off[c + 1] = off[c] + size + 1) > 0
                        && IntStream.range(h[0], h[0] + size).allMatch(i -> (cid[qq[i]] = c) >= 0 && (ecc[qq[i]] = Math.max(ds[1][qq[i]], ds[2][qq[i]])) >= 0 && ++sc[off[c] + ecc[qq[i]]] > 0)
                        && (nc[1] += size) > 0 && ++nc[0] > 0)
                && IntStream.range(0, nc[0]).allMatch(c -> IntStream.range(0, cs[c]).allMatch(t0 -> (Integer) (cs[c] - 1 - t0) instanceof Integer t && (Long) sc[off[c] + t] instanceof Long rw
                        && (ss[off[c] + t] = ss[off[c] + t + 1] + t * rw) >= 0 && (sc[off[c] + t] = rw + sc[off[c] + t + 1]) >= 0))
                && new HashMap<Long, Double>() instanceof HashMap<Long, Double> memo && new StringBuilder() instanceof StringBuilder sb
                && IntStream.range(0, q).allMatch(i -> (Integer) cid[o[3 + 2 * m + 2 * i] - 1] instanceof Integer cu && (Integer) cid[o[4 + 2 * m + 2 * i] - 1] instanceof Integer cv
                        && (cu - cv == 0 ? sb.append("-1\n") != null
                                : (Integer) (cs[cu] < cs[cv] || cs[cu] == cs[cv] && cu < cv ? cu : cv) instanceof Integer A && (Integer) (A - cu == 0 ? cv : cu) instanceof Integer B
                                        && (Long) (A * (long) nc[0] + B) instanceof Long key
                                        && (memo.containsKey(key) || memo.put(key, (Integer) Math.max(cd[A], cd[B]) instanceof Integer D
                                                ? IntStream.range(0, cs[A]).mapToLong(t -> (Long) (sc[off[A] + t] - sc[off[A] + t + 1]) instanceof Long ca && ca > 0
                                                        && (Integer) Math.min(cs[B], Math.max(0, D - t)) instanceof Integer thr
                                                        ? ca * (sc[off[B] + thr] * (t + 1) + ss[off[B] + thr] + (cs[B] - sc[off[B] + thr]) * (long) D) : 0).sum() / ((double) cs[A] * cs[B]) : 0.0) == null)
                                        && sb.append(String.format(Locale.US, "%.10f", memo.get(key))).append('\n') != null))
                ? sb.toString() : "");
    }
}
