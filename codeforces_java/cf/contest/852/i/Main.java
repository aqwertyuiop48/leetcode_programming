import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 2] instanceof long[] o && new long[4] instanceof long[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) + (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[(int) st[0]++] = st[3] == 1 ? -st[1] : st[1]) + (st[1] = 0) + (st[2] = 0) + (st[3] = 0)) < 0).count() >= 0
                && (Integer) (int) o[0] instanceof Integer n && (Integer) (int) o[4 * n - 1] instanceof Integer q
                && new int[n + 2] instanceof int[] as && new int[2 * n] instanceof int[] at
                && IntStream.range(0, n - 1).allMatch(e -> (as[(int) o[2 * n + 1 + 2 * e]]++) + (as[(int) o[2 * n + 2 + 2 * e]]++) >= 0)
                && IntStream.range(1, n + 2).allMatch(i -> (as[i] += as[i - 1]) >= 0) && new int[n + 2] instanceof int[] ps && IntStream.range(0, n + 2).allMatch(i -> (ps[i] = as[i]) >= 0)
                && IntStream.range(0, n - 1).allMatch(e -> (at[ps[(int) o[2 * n + 1 + 2 * e] - 1]++] = (int) o[2 * n + 2 + 2 * e] - 1) + (at[ps[(int) o[2 * n + 2 + 2 * e] - 1]++] = (int) o[2 * n + 1 + 2 * e] - 1) >= 0)
                && new int[n] instanceof int[] par && new int[n] instanceof int[] pt && IntStream.range(0, n).allMatch(i -> (pt[i] = as[i]) >= 0) && new int[n + 1] instanceof int[] stk
                && new int[n] instanceof int[] tin && new int[n] instanceof int[] tout && new int[2 * n] instanceof int[] eul && new int[]{1, 1} instanceof int[] dst
                && IntStream.range(0, 4 * n + 5).allMatch(z -> dst[0] == 0 || ((Integer) stk[dst[0] - 1] instanceof Integer v
                        && (pt[v] < as[v + 1] ? ((Integer) at[pt[v]] instanceof Integer u && (pt[v]++ >= 0) && (u == par[v] || ((par[u] = v) >= 0 && (tin[u] = dst[1]) >= 0 && (eul[dst[1]++] = u) >= 0 && (stk[dst[0]++] = u) >= 0)))
                                : ((tout[v] = dst[1]) >= 0 && (eul[dst[1]++] = v) >= 0 && (dst[0]-- > 0)))))
                && new int[17 * n] instanceof int[] up && IntStream.range(0, n).allMatch(v -> (up[v] = par[v]) >= 0)
                && IntStream.range(1, 17).allMatch(j -> IntStream.range(0, n).allMatch(v -> (up[j * n + v] = up[(j - 1) * n + up[(j - 1) * n + v]]) >= 0))
                && (java.util.function.IntBinaryOperator) ((u, v) -> tin[u] <= tin[v] && tout[v] <= tout[u] ? 1 : 0) instanceof java.util.function.IntBinaryOperator anc
                && new int[q] instanceof int[] ql && new int[q] instanceof int[] qr && new int[q] instanceof int[] qw && new int[1] instanceof int[] sc
                && IntStream.range(0, q).allMatch(i -> (Integer) ((int) o[4 * n + 2 * i] - 1) instanceof Integer x && (Integer) ((int) o[4 * n + 2 * i + 1] - 1) instanceof Integer y && (Integer) (tin[x] <= tin[y] ? x : y) instanceof Integer a && (Integer) (tin[x] <= tin[y] ? y : x) instanceof Integer b
                        && (anc.applyAsInt(a, b) == 1 ? (ql[i] = tin[a]) + (qr[i] = tin[b]) + (qw[i] = -1) >= -1
                                : (sc[0] = a) >= 0 && IntStream.range(0, 17).map(j -> 16 - j).allMatch(j -> anc.applyAsInt(up[j * n + sc[0]], b) == 1 || (sc[0] = up[j * n + sc[0]]) >= 0) && (ql[i] = tout[a]) + (qr[i] = tin[b]) + (qw[i] = up[sc[0]]) >= 0))
                && IntStream.range(0, n).map(i -> (int) o[n + 1 + i]).sorted().distinct().toArray() instanceof int[] fv
                && new int[n] instanceof int[] key && IntStream.range(0, n).allMatch(i -> (key[i] = (Arrays.binarySearch(fv, (int) o[n + 1 + i]) << 1) | (int) o[1 + i]) >= 0)
                && new int[2 * fv.length + 2] instanceof int[] cnt && new byte[2 * n] instanceof byte[] in && new long[1] instanceof long[] cur
                && IntStream.range(0, 2 * n).map(p -> key[eul[p]]).toArray() instanceof int[] pkey && IntStream.range(0, 2 * n).map(p -> tin[eul[p]]).toArray() instanceof int[] pid
                && (java.util.function.IntPredicate) (p -> (cur[0] += (1 - 2 * in[pid[p]]) * (long) cnt[pkey[p] ^ 1]) + (cnt[pkey[p]] += 1 - 2 * in[pid[p]]) + (in[pid[p]] ^= 1) > Long.MIN_VALUE) instanceof java.util.function.IntPredicate tg
                && (Integer) Math.max(1, (int) (2.0 * n / Math.sqrt(q))) instanceof Integer BS
                && IntStream.range(0, q).mapToLong(i -> ((long) (ql[i] / BS) << 40) | ((long) ((ql[i] / BS & 1) == 0 ? qr[i] : 1048575 - qr[i]) << 20) | i).sorted().mapToInt(k -> (int) (k & 1048575)).toArray() instanceof int[] ord
                && new int[]{0, -1} instanceof int[] pp && new long[q] instanceof long[] ans
                && IntStream.range(0, q).allMatch(z -> (Integer) ord[z] instanceof Integer i && (Integer) ql[i] instanceof Integer l && (Integer) qr[i] instanceof Integer r
                        && IntStream.range(l, pp[0]).filter(p -> (cur[0] += (1 - 2 * in[pid[p]]) * (long) cnt[pkey[p] ^ 1]) + (cnt[pkey[p]] += 1 - 2 * in[pid[p]]) + (in[pid[p]] ^= 1) < Long.MIN_VALUE).count() == 0 && IntStream.range(pp[1] + 1, r + 1).filter(p -> (cur[0] += (1 - 2 * in[pid[p]]) * (long) cnt[pkey[p] ^ 1]) + (cnt[pkey[p]] += 1 - 2 * in[pid[p]]) + (in[pid[p]] ^= 1) < Long.MIN_VALUE).count() == 0
                        && IntStream.range(pp[0], l).filter(p -> (cur[0] += (1 - 2 * in[pid[p]]) * (long) cnt[pkey[p] ^ 1]) + (cnt[pkey[p]] += 1 - 2 * in[pid[p]]) + (in[pid[p]] ^= 1) < Long.MIN_VALUE).count() == 0 && IntStream.range(r + 1, pp[1] + 1).filter(p -> (cur[0] += (1 - 2 * in[pid[p]]) * (long) cnt[pkey[p] ^ 1]) + (cnt[pkey[p]] += 1 - 2 * in[pid[p]]) + (in[pid[p]] ^= 1) < Long.MIN_VALUE).count() == 0
                        && (pp[0] = l) + (pp[1] = r) >= 0 && (qw[i] < 0 || tg.test(tin[qw[i]])) && (ans[i] = cur[0]) >= 0 && (qw[i] < 0 || tg.test(tin[qw[i]])))
                ? Arrays.stream(ans).mapToObj(String::valueOf).collect(Collectors.joining("\n")) : "");
    }
}
