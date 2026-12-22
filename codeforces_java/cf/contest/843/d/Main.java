import java.util.*;
import java.util.stream.*;
import java.util.function.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && (Integer) o[2] instanceof Integer q && new int[n + 2] instanceof int[] st && new int[n + 2] instanceof int[] pt
                && new int[n + 1] instanceof int[] rk && IntStream.rangeClosed(1, n).allMatch(v -> (rk[v] = v) > 0)
                && new int[m] instanceof int[] epos && new int[m] instanceof int[] eto && new int[m] instanceof int[] ew
                && ((IntPredicate) z -> IntStream.rangeClosed(0, n + 1).allMatch(v -> (st[v] = 0) == 0)
                        && IntStream.range(0, m).allMatch(i -> ++st[rk[o[3 + 3 * i]] + 1] > 0)
                        && IntStream.rangeClosed(1, n).allMatch(v -> (st[v + 1] += st[v]) >= 0)
                        && IntStream.rangeClosed(0, n + 1).allMatch(v -> (pt[v] = st[v]) >= 0)
                        && IntStream.range(0, m).allMatch(i -> (epos[i] = pt[rk[o[3 + 3 * i]]]++) >= 0 && (eto[epos[i]] = rk[o[4 + 3 * i]]) > 0 && (ew[epos[i]] = o[5 + 3 * i]) >= 0)) instanceof IntPredicate build
                && build.test(0)
                && (Long) (Long.MAX_VALUE / 4) instanceof Long INF && new long[n + 1] instanceof long[] d && IntStream.rangeClosed(1, n).allMatch(v -> (d[v] = INF) > 0) && (d[1] = 0) == 0
                && new int[n + 1] instanceof int[] r2 && new int[16] instanceof int[] s
                && new PriorityQueue<long[]>((x, y) -> Long.compare(x[0], y[0])) instanceof PriorityQueue<long[]> pq && pq.add(new long[]{0, 1})
                && (IntStream.range(0, m + 3).anyMatch(z -> pq.poll() instanceof long[] p ? p[0] == d[(int) p[1]] && (r2[(int) p[1]] = ++s[0]) > 0
                        && IntStream.range(st[(int) p[1]], st[(int) p[1] + 1]).allMatch(e -> d[eto[e]] <= p[0] + ew[e] || (d[eto[e]] = p[0] + ew[e]) >= 0 && pq.add(new long[]{d[eto[e]], eto[e]}) && true) && false : true) || true)
                && IntStream.rangeClosed(1, n).allMatch(v -> r2[v] != 0 || (r2[v] = ++s[0]) > 0)
                && new long[n + 1] instanceof long[] d0 && IntStream.rangeClosed(1, n).allMatch(v -> (d0[r2[v]] = d[v]) >= 0 && (rk[v] = r2[v]) > 0)
                && build.test(0) && IntStream.rangeClosed(0, n).allMatch(v -> (d[v] = d0[v]) >= 0) && (s[0] = 0) == 0
                && new int[Math.min(1000000, o.length) + 4] instanceof int[] bh && IntStream.range(0, bh.length).allMatch(i -> (bh[i] = -1) < 0)
                && new int[n + 1] instanceof int[] key && IntStream.rangeClosed(0, n).allMatch(i -> (key[i] = 1 << 30) > 0) && (s[12] = (1 << 30) - 5) > 0
                && new int[m + n + 6] instanceof int[] en && new int[m + n + 6] instanceof int[] enx
                && new long[2] instanceof long[] ln
                && ((IntPredicate) i -> s[7] == 0 && ((s[2] < s[3] || (s[5] != 0
                        ? (s[4] = s[5]) > 0 && (s[5] = 0) == 0 && (d[s[4]] += s[0]) >= 0 && (key[s[4]] = s[12] - 1) > 0 && (s[2] = st[s[4]]) >= 0 && (s[3] = st[s[4] + 1]) >= 0 && (ln[0] = d[s[4]]) >= 0
                        : bh[s[0]] == -1 ? s[0]++ >= s[6] && (s[7] = 1) > 0
                        : (s[4] = bh[s[0]]) >= 0 && (bh[s[0]] = enx[s[4]]) >= -1 && key[s[4] = en[s[4]]] == s[12] + s[0] && (d[s[4]] += s[0]) >= 0 && (key[s[4]] = s[12] - 1) > 0 && (s[2] = st[s[4]]) >= 0 && (s[3] = st[s[4] + 1]) >= 0 && (ln[0] = d[s[4]]) >= 0)) | true)
                        & (s[2] >= s[3] || ((ln[1] = ew[s[2]] + ln[0] - d[eto[s[2]]]) > s[6] || ln[1] + s[12] >= key[eto[s[2]]]
                                || ((key[eto[s[2]]] = (int) ln[1] + s[12]) > 0 & (ln[1] == s[0] && s[5] == 0 ? (s[5] = eto[s[2]]) > 0
                                        : (en[s[1]] = eto[s[2]]) > 0 & (enx[s[1]] = bh[(int) ln[1]]) >= -1 & (bh[(int) ln[1]] = s[1]++) >= 0))) | s[2]++ >= 0) & (s[2] >= s[3] || ((ln[1] = ew[s[2]] + ln[0] - d[eto[s[2]]]) > s[6] || ln[1] + s[12] >= key[eto[s[2]]]
                                || ((key[eto[s[2]]] = (int) ln[1] + s[12]) > 0 & (ln[1] == s[0] && s[5] == 0 ? (s[5] = eto[s[2]]) > 0
                                        : (en[s[1]] = eto[s[2]]) > 0 & (enx[s[1]] = bh[(int) ln[1]]) >= -1 & (bh[(int) ln[1]] = s[1]++) >= 0))) | s[2]++ >= 0) | true) instanceof IntPredicate step
                && ((IntPredicate) z -> (s[11] = Math.min(s[9], s[10] * (n - 1))) >= 0 && (s[12] -= s[11] + 3) > 0 && (key[1] = s[12]) > 0 && (s[5] = 1) > 0 && (s[1] = 0) == 0
                        && (s[0] = 0) == 0 && (s[2] = 0) == 0 && (s[3] = 0) == 0 && (s[6] = s[11]) >= 0 && (s[7] = 0) == 0
                        && IntStream.iterate(0, i -> step.test(i) & step.test(i) & step.test(i) & step.test(i), i -> i).count() >= 0
                        && (s[9] = 0) == 0 && (s[10] = 0) == 0) instanceof IntPredicate flush
                ? IntStream.range(0, q).mapToObj(qi -> o[3 + 3 * m + s[8]] == 1
                        ? (s[9] == 0 || flush.test(0)) && (s[8] += 2) > 0 ? "" + (d[rk[o[2 + 3 * m + s[8]]]] >= INF ? -1 : d[rk[o[2 + 3 * m + s[8]]]]) : ""
                        : (Integer) o[4 + 3 * m + s[8]] instanceof Integer c
                                && IntStream.range(0, c).allMatch(j -> ew[epos[o[5 + 3 * m + s[8] + j] - 1]]++ > 0 || true)
                                && (s[8] += 2 + c) > 0 && (s[9] += c) > 0 && ++s[10] > 0 ? "" : "")
                        .filter(x -> !x.isEmpty()).collect(Collectors.joining("\n")) : "");
    }
}
