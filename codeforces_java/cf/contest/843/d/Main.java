
import java.util.*;
import java.util.stream.*;
import java.util.function.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0

                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && (Integer) o[2] instanceof Integer q && new int[n + 2] instanceof int[] st
                && IntStream.range(0, m).allMatch(i -> ++st[o[3 + 3 * i] + 1] > 0)
                && IntStream.rangeClosed(1, n).allMatch(v -> (st[v + 1] += st[v]) >= 0)
                && new int[n + 2] instanceof int[] pt && IntStream.rangeClosed(0, n + 1).allMatch(v -> (pt[v] = st[v]) >= 0)
                && new int[m] instanceof int[] epos && new int[m] instanceof int[] eto && new int[m] instanceof int[] ew
                && IntStream.range(0, m).allMatch(i -> (epos[i] = pt[o[3 + 3 * i]]++) >= 0 && (eto[epos[i]] = o[4 + 3 * i]) > 0 && (ew[epos[i]] = o[5 + 3 * i]) >= 0)
                && (Long) (Long.MAX_VALUE / 4) instanceof Long INF && new long[n + 1] instanceof long[] d && IntStream.rangeClosed(1, n).allMatch(v -> (d[v] = INF) > 0) && (d[1] = 0) == 0
                && new PriorityQueue<long[]>((x, y) -> Long.compare(x[0], y[0])) instanceof PriorityQueue<long[]> pq && pq.add(new long[]{0, 1})
                && (IntStream.range(0, m + 3).anyMatch(z -> pq.poll() instanceof long[] p ? p[0] == d[(int) p[1]]
                        && IntStream.range(st[(int) p[1]], st[(int) p[1] + 1]).allMatch(e -> d[eto[e]] <= p[0] + ew[e] || (d[eto[e]] = p[0] + ew[e]) >= 0 && pq.add(new long[]{d[eto[e]], eto[e]}) && true) && false : true) || true)
                && new int[n + 2] instanceof int[] bh && IntStream.range(0, n + 2).allMatch(i -> (bh[i] = -1) < 0)
                && new int[n + 1] instanceof int[] inc && IntStream.rangeClosed(0, n).allMatch(i -> (inc[i] = 1 << 29) > 0)
                && new int[m + n + 6] instanceof int[] en && new int[m + n + 6] instanceof int[] enx && new int[8] instanceof int[] s
                && new long[2] instanceof long[] ln
                ? IntStream.range(0, q).mapToObj(qi -> o[3 + 3 * m + s[0]] == 1
                        ? "" + ((s[0] += 2) > 0 ? (d[o[2 + 3 * m + s[0]]] >= INF ? -1 : d[o[2 + 3 * m + s[0]]]) : 0)
                        : (Integer) o[4 + 3 * m + s[0]] instanceof Integer c && (Integer) Math.min(c, n - 1) instanceof Integer B
                                && IntStream.range(0, c).allMatch(j -> ew[epos[o[5 + 3 * m + s[0] + j] - 1]]++ > 0 || true)
                                && (s[0] += 2 + c) > 0 && (en[0] = 1) > 0 && (enx[0] = -1) < 0 && (bh[0] = 0) == 0 && (inc[1] = 0) == 0 && (s[1] = 1) > 0
                                && (s[3] = 0) == 0 && (s[4] = 0) == 0 && (s[5] = 0) == 0 && (s[6] = 0) == 0 && (s[7] = 0) == 0
                                && ((IntPredicate) e -> (ln[0] = ew[e] + ln[1] - d[eto[e]] + s[3]) >= inc[eto[e]] || ln[0] > B || (inc[eto[e]] = (int) ln[0]) >= 0 && (en[s[1]] = eto[e]) > 0 && (enx[s[1]] = bh[(int) ln[0]]) >= -1 && (bh[(int) ln[0]] = s[1]++) >= 0) instanceof IntPredicate rel
                                && IntStream.range(0, 3 * (m + n) + 20).anyMatch(z -> ((s[5] < s[6] ? rel.test(s[5]++)
                                        : bh[s[3]] == -1 ? s[3]++ >= B ? (s[7] = 1) > 0 : true
                                                : (s[2] = bh[s[3]]) >= 0 && (bh[s[3]] = enx[s[2]]) >= -1
                                                        && (inc[en[s[2]]] != s[3] || (s[4] = en[s[2]]) > 0 && (s[5] = st[s[4]]) >= 0 && (s[6] = st[s[4] + 1]) >= 0 && (ln[1] = d[s[4]]) >= 0 && (s[5] >= s[6] || rel.test(s[5]++)))) || true) && s[7] != 0) | true
                                && IntStream.range(0, s[1]).allMatch(j -> inc[en[j]] == 1 << 29 || (d[en[j]] += inc[en[j]]) >= 0 && (inc[en[j]] = 1 << 29) > 0)
                                && IntStream.rangeClosed(0, B).allMatch(k -> (bh[k] = -1) < 0) ? "" : "")
                        .filter(x -> !x.isEmpty()).collect(Collectors.joining("\n")) : "");
    }
}
