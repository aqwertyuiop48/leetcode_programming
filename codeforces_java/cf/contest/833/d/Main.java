import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n
                && new int[n + 2] instanceof int[] st
                && IntStream.range(0, n - 1).allMatch(k -> ++st[o[1 + 4 * k] + 1] > 0 && ++st[o[2 + 4 * k] + 1] > 0)
                && IntStream.rangeClosed(1, n).allMatch(v -> (st[v + 1] += st[v]) >= 0)
                && new int[n + 2] instanceof int[] pt && IntStream.rangeClosed(0, n + 1).allMatch(v -> (pt[v] = st[v]) >= 0)
                && new int[2 * n] instanceof int[] to && new int[2 * n] instanceof int[] eid && new int[2 * n] instanceof int[] cl
                && IntStream.range(0, n - 1).allMatch(k -> (to[pt[o[1 + 4 * k]]] = o[2 + 4 * k]) > 0 && (eid[pt[o[1 + 4 * k]]] = k) >= 0 && (cl[pt[o[1 + 4 * k]]++] = o[4 + 4 * k]) >= 0
                        && (to[pt[o[2 + 4 * k]]] = o[1 + 4 * k]) > 0 && (eid[pt[o[2 + 4 * k]]] = k) >= 0 && (cl[pt[o[2 + 4 * k]]++] = o[4 + 4 * k]) >= 0)
                && new int[n + 2] instanceof int[] ord && new int[n + 2] instanceof int[] par2 && new int[n + 2] instanceof int[] pe2
                && new int[n + 2] instanceof int[] A && new int[n + 2] instanceof int[] B && new int[n + 2] instanceof int[] sz && new int[n + 2] instanceof int[] rem
                && new long[n + 2] instanceof long[] sub && new long[n + 2] instanceof long[] X
                && new int[3 * n + 6] instanceof int[] cA && new int[3 * n + 6] instanceof int[] cB
                && new int[n + 2] instanceof int[] stk && new int[16] instanceof int[] h
                && ((IntPredicate) (s0 -> (h[11] = s0) >= 0 && (h[12] = st[ord[s0]]) >= 0 && IntStream.range(0, 3 * n + 5).anyMatch(z -> !(h[11] < h[2]
                        && (h[12] < st[ord[h[11]] + 1]
                                ? (to[h[12]] == par2[ord[h[11]]] || rem[to[h[12]]] == 1 || ((par2[to[h[12]]] = ord[h[11]]) > 0 && (pe2[to[h[12]]] = eid[h[12]]) >= 0 && (A[to[h[12]]] = A[ord[h[11]]] + 2 - 3 * cl[h[12]]) > Integer.MIN_VALUE && (B[to[h[12]]] = B[ord[h[11]]] - 1 + 3 * cl[h[12]]) > Integer.MIN_VALUE && (ord[h[2]++] = to[h[12]]) > 0)) | (h[12]++) >= 0
                                : (++h[11] < h[2] ? (h[12] = st[ord[h[11]]]) >= 0 : true)))) || true)) instanceof IntPredicate bfs
                && ((IntPredicate) (zz -> (h[8] = h[6] - h[5]) > 0
                        && IntStream.range(h[5], h[6]).allMatch(i -> ++cA[A[ord[i]] + h[8]] > 0 && ++cB[B[ord[i]] + h[8]] > 0)
                        && IntStream.rangeClosed(1, 3 * h[8]).allMatch(i -> (cA[i] += cA[i - 1]) >= 0 && (cB[i] += cB[i - 1]) >= 0)
                        && IntStream.range(h[5], h[6]).allMatch(i -> (sub[ord[i]] += h[7] * ((h[8] - 1 - A[ord[i]] < 0 ? 0 : cA[h[8] - 1 - A[ord[i]]]) + (h[8] - 1 - B[ord[i]] < 0 ? 0 : cB[h[8] - 1 - B[ord[i]]]))) > Long.MIN_VALUE)
                        && IntStream.rangeClosed(0, 3 * h[8] + 1).allMatch(i -> (cA[i] = 0) == 0 && (cB[i] = 0) == 0))) instanceof IntPredicate proc
                && (ord[0] = 1) > 0 && (h[2] = 1) > 0 && bfs.test(0) && (h[9] = h[2]) > 0
                && IntStream.range(0, n).allMatch(i -> (sz[ord[i]] = 1) > 0)
                && IntStream.range(1, n).map(i -> n - i).allMatch(p -> (sz[par2[ord[p]]] += sz[ord[p]]) > 0 && (X[pe2[ord[p]]] = (long) sz[ord[p]] * (n - sz[ord[p]])) > 0)
                && (stk[0] = 1) > 0 && (h[1] = 1) > 0
                && IntStream.range(0, n).allMatch(it -> (h[3] = stk[--h[1]]) > 0 && (ord[0] = h[3]) > 0 && (par2[h[3]] = 0) == 0 && (A[h[3]] = 0) == 0 && (B[h[3]] = 0) == 0 && (h[2] = 1) > 0 && bfs.test(0)
                        && (h[9] = h[2]) > 0
                        && IntStream.range(0, h[9]).allMatch(i -> (sz[ord[i]] = 1) > 0)
                        && IntStream.range(1, h[9]).map(i -> h[9] - i).allMatch(p -> (sz[par2[ord[p]]] += sz[ord[p]]) > 0)
                        && (h[4] = h[3]) > 0 && IntStream.range(0, h[9]).allMatch(i -> 2 * sz[ord[i]] < h[9] || (h[4] = ord[i]) > 0)
                        && (rem[h[4]] = 1) == 1 && (ord[0] = h[4]) > 0 && (par2[h[4]] = 0) == 0 && (A[h[4]] = 0) == 0 && (B[h[4]] = 0) == 0 && (h[2] = 1) > 0
                        && IntStream.range(st[h[4]], st[h[4] + 1]).allMatch(e -> rem[to[e]] == 1
                                || ((stk[h[1]++] = to[e]) > 0 && (h[10] = h[2]) > 0 && (ord[h[10]] = to[e]) > 0 && (par2[to[e]] = h[4]) > 0 && (pe2[to[e]] = eid[e]) >= 0
                                        && (A[to[e]] = 2 - 3 * cl[e]) > Integer.MIN_VALUE && (B[to[e]] = 3 * cl[e] - 1) > Integer.MIN_VALUE && (h[2] = h[10] + 1) > 0 && bfs.test(h[10])
                                        && (h[5] = h[10]) > 0 && (h[6] = h[2]) > 0 && (h[7] = -1) < 0 && proc.test(0)))
                        && (h[5] = 0) == 0 && (h[6] = h[2]) > 0 && (h[7] = 1) > 0 && proc.test(0)
                        && IntStream.range(1, h[9]).map(i -> h[9] - i).allMatch(p -> (X[pe2[ord[p]]] -= sub[ord[p]]) > Long.MIN_VALUE && (sub[par2[ord[p]]] += sub[ord[p]]) > Long.MIN_VALUE && (sub[ord[p]] = 0) == 0)
                        && (sub[h[4]] = 0) == 0)
                && new long[4] instanceof long[] L && (L[0] = 1) > 0
                && IntStream.range(0, n - 1).allMatch(k -> (L[1] = o[3 + 4 * k] % 1000000007L) >= 0 && (L[2] = X[k]) >= 0
                        && IntStream.range(0, 32).allMatch(b -> ((L[2] >> b & 1) == 1 ? (L[0] = L[0] * L[1] % 1000000007L) >= 0 : true) && (L[1] = L[1] * L[1] % 1000000007L) >= 0))
                ? L[0] : "");
    }
}
