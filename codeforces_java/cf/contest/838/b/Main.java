import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps0
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps0[1] = ps0[1] * 10 + x - 48) | (ps0[2] = 1)) < 0 : x == 45 ? (ps0[3] = 1) < 0 : ps0[2] == 1 && ((o[ps0[0]++] = ps0[3] == 1 ? -ps0[1] : ps0[1]) | (ps0[1] = 0) | (ps0[2] = 0) | (ps0[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer q && (Integer) (2 * n - 2) instanceof Integer E
                && new int[n + 2] instanceof int[] cs && IntStream.range(0, n - 1).allMatch(i -> ++cs[o[2 + 3 * i] + 1] > 0)
                && IntStream.rangeClosed(1, n).allMatch(v -> (cs[v + 1] += cs[v]) >= 0)
                && new int[n + 2] instanceof int[] pt && IntStream.rangeClosed(0, n + 1).allMatch(v -> (pt[v] = cs[v]) >= 0)
                && new int[n] instanceof int[] adj && new long[n] instanceof long[] adjw && new int[n + 1] instanceof int[] par
                && IntStream.range(0, n - 1).allMatch(i -> (adj[pt[o[2 + 3 * i]]] = o[3 + 3 * i]) > 0 && (adjw[pt[o[2 + 3 * i]]++] = o[4 + 3 * i]) > 0 && (par[o[3 + 3 * i]] = o[2 + 3 * i]) > 0)
                && new int[n + 2] instanceof int[] stk && new int[2] instanceof int[] sp && new int[n + 1] instanceof int[] tin && new int[n] instanceof int[] ord && new long[n + 1] instanceof long[] d0
                && (stk[sp[0]++] = 1) > 0
                && IntStream.range(0, n).allMatch(t -> (Integer) stk[--sp[0]] instanceof Integer v && (tin[v] = sp[1]++) >= 0 && (ord[tin[v]] = v) > 0
                        && IntStream.range(cs[v], cs[v + 1]).allMatch(e -> (d0[adj[e]] = d0[v] + adjw[e]) > 0 && (stk[sp[0]++] = adj[e]) > 0))
                && new int[n + 1] instanceof int[] siz
                && IntStream.range(0, n).allMatch(t -> (siz[ord[n - 1 - t]] += 1) > 0 && (ord[n - 1 - t] == 1 || (siz[par[ord[n - 1 - t]]] += siz[ord[n - 1 - t]]) > 0))
                && new long[E] instanceof long[] ew && IntStream.range(0, E).allMatch(i -> (ew[i] = o[4 + 3 * i]) > 0)
                && new long[n + 1] instanceof long[] back && IntStream.rangeClosed(1, n).allMatch(v -> (back[v] = 100000000000000000L) > 0)
                && IntStream.range(n - 1, E).allMatch(i -> (back[o[2 + 3 * i]] = o[4 + 3 * i]) > 0)
                && (Integer) (n == 1 ? 1 : Integer.highestOneBit(n - 1) << 1) instanceof Integer sz && (Integer) (31 - Integer.numberOfLeadingZeros(sz)) instanceof Integer H
                && new long[2 * sz] instanceof long[] t && new long[sz] instanceof long[] dl
                && IntStream.range(0, 2 * sz).allMatch(i -> (t[i] = 100000000000000000L) > 0)
                && IntStream.rangeClosed(1, n).allMatch(v -> (t[sz + tin[v]] = d0[v] + back[v]) > 0)
                && IntStream.range(1, sz).allMatch(k -> (t[sz - k] = Math.min(t[2 * (sz - k)], t[2 * (sz - k) + 1])) > 0)
                && new long[8] instanceof long[] hw
                && ((LongBinaryOperator) ((p, v) -> (t[(int) p] += v) > Long.MIN_VALUE && (p >= sz || (dl[(int) p] += v) > Long.MIN_VALUE) ? 1 : 0)) instanceof LongBinaryOperator ap
                && ((LongUnaryOperator) (p0 -> IntStream.rangeClosed(1, H).allMatch(s -> (t[(int) (hw[3] >> s)] = Math.min(t[(int) (2 * (hw[3] >> s))], t[(int) (2 * (hw[3] >> s) + 1)]) + dl[(int) (hw[3] >> s)]) > Long.MIN_VALUE && (t[(int) ((hw[4] - 1) >> s)] = Math.min(t[(int) (2 * ((hw[4] - 1) >> s))], t[(int) (2 * ((hw[4] - 1) >> s) + 1)]) + dl[(int) ((hw[4] - 1) >> s)]) > Long.MIN_VALUE) ? 1 : 0)) instanceof LongUnaryOperator bd
                && ((LongUnaryOperator) (p0 -> IntStream.rangeClosed(1, H).map(s -> H + 1 - s).allMatch(s -> (dl[(int) (hw[0] >> s)] == 0 || ap.applyAsLong(2 * (hw[0] >> s), dl[(int) (hw[0] >> s)]) >= 0 && ap.applyAsLong(2 * (hw[0] >> s) + 1, dl[(int) (hw[0] >> s)]) >= 0 && (dl[(int) (hw[0] >> s)] = 0) == 0) && (dl[(int) ((hw[1] - 1) >> s)] == 0 || ap.applyAsLong(2 * ((hw[1] - 1) >> s), dl[(int) ((hw[1] - 1) >> s)]) >= 0 && ap.applyAsLong(2 * ((hw[1] - 1) >> s) + 1, dl[(int) ((hw[1] - 1) >> s)]) >= 0 && (dl[(int) ((hw[1] - 1) >> s)] = 0) == 0)) ? 1 : 0)) instanceof LongUnaryOperator psh
                && ((IntPredicate) (z -> (hw[0] += sz) > 0 && (hw[1] += sz) > 0 && (hw[3] = hw[0]) > 0 && (hw[4] = hw[1]) > 0
                        && IntStream.rangeClosed(0, H).allMatch(s -> hw[0] >= hw[1] || ((hw[0] & 1) == 0 || ap.applyAsLong(hw[0]++, hw[2]) >= 0) && ((hw[1] & 1) == 0 || ap.applyAsLong(--hw[1], hw[2]) >= 0)
                                && (hw[0] >>= 1) >= 0 && (hw[1] >>= 1) >= 0)
                        && bd.applyAsLong(0) >= 0)) instanceof IntPredicate inc
                && ((IntPredicate) (z -> (hw[0] += sz) > 0 && (hw[1] += sz) > 0 && psh.applyAsLong(0) >= 0 && (hw[5] = 100000000000000000L) > 0
                        && IntStream.rangeClosed(0, H).allMatch(s -> hw[0] >= hw[1] || ((hw[0] & 1) == 0 || (hw[5] = Math.min(hw[5], t[(int) hw[0]++])) > Long.MIN_VALUE)
                                && ((hw[1] & 1) == 0 || (hw[5] = Math.min(hw[5], t[(int) --hw[1]])) > Long.MIN_VALUE) && (hw[0] >>= 1) >= 0 && (hw[1] >>= 1) >= 0))) instanceof IntPredicate qry
                && new long[n + 3] instanceof long[] bit && new long[8] instanceof long[] hb
                && ((IntPredicate) (z -> IntStream.range(0, 20).allMatch(y -> hb[0] > n || (bit[(int) hb[0]] += hb[1]) > Long.MIN_VALUE && (hb[0] += hb[0] & -hb[0]) > 0))) instanceof IntPredicate badd
                && ((IntPredicate) (z -> (hb[2] = 0) == 0 && (hb[4] = 0) == 0 && IntStream.range(0, 19).allMatch(y -> (hb[0] <= 0 || (hb[2] += bit[(int) hb[0]]) > Long.MIN_VALUE && (hb[0] -= hb[0] & -hb[0]) >= 0) && (hb[3] <= 0 || (hb[4] += bit[(int) hb[3]]) > Long.MIN_VALUE && (hb[3] -= hb[3] & -hb[3]) >= 0)))) instanceof IntPredicate bsum
                && new StringBuilder() instanceof StringBuilder out && (Integer) (2 + 3 * E) instanceof Integer QB
                && IntStream.range(0, q).allMatch(j -> o[QB + 3 * j] == 1
                        ? (Integer) (o[QB + 3 * j + 1] - 1) instanceof Integer idx && (Long) (o[QB + 3 * j + 2] - ew[idx]) instanceof Long dlt && (ew[idx] = o[QB + 3 * j + 2]) > 0
                                && (idx < n - 1
                                        ? (Integer) o[3 + 3 * idx] instanceof Integer c && (hw[0] = tin[c]) >= 0 && (hw[1] = tin[c] + siz[c]) > 0 && (hw[2] = dlt) > Long.MIN_VALUE && inc.test(0)
                                                && (hb[0] = tin[c] + 1) > 0 && (hb[1] = dlt) > Long.MIN_VALUE && badd.test(0) && (hb[0] = tin[c] + siz[c] + 1) > 0 && (hb[1] = -dlt) < Long.MAX_VALUE && badd.test(0)
                                        : (Integer) o[2 + 3 * idx] instanceof Integer a && (hw[0] = tin[a]) >= 0 && (hw[1] = tin[a] + 1) > 0 && (hw[2] = dlt) > Long.MIN_VALUE && inc.test(0))
                        : (Integer) o[QB + 3 * j + 1] instanceof Integer u && (Integer) o[QB + 3 * j + 2] instanceof Integer v
                                && (hb[0] = tin[u] + 1) > 0 && (hb[3] = tin[v] + 1) > 0 && bsum.test(0) && (Long) (d0[u] + hb[2]) instanceof Long du && (Long) (d0[v] + hb[4]) instanceof Long dv
                                && (hw[0] = tin[u]) >= 0 && (hw[1] = tin[u] + siz[u]) > 0 && qry.test(0)
                                && out.append(Math.min(tin[u] <= tin[v] && tin[v] < tin[u] + siz[u] ? dv - du : Long.MAX_VALUE, hw[5] - du + dv)).append('\n') != null)
                ? out : "");
    }
}
