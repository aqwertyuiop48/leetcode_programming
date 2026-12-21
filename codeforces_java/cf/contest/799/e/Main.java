
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 4] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && (Integer) o[2] instanceof Integer k
                && Arrays.copyOfRange(o, 3, 3 + n) instanceof int[] pr
                && (Integer) o[3 + n] instanceof Integer cm && (Integer) o[4 + n + cm] instanceof Integer ca
                && new int[n] instanceof int[] fl
                && IntStream.range(0, cm).allMatch(i -> (fl[o[4 + n + i] - 1] |= 1) > 0)
                && IntStream.range(0, ca).allMatch(i -> (fl[o[5 + n + cm + i] - 1] |= 2) > 0)
                && IntStream.range(0, n).boxed().sorted(Comparator.comparingInt((Integer i) -> pr[i])).mapToInt(Integer::intValue).toArray() instanceof int[] ord
                && IntStream.range(0, n).map(j -> pr[ord[j]]).toArray() instanceof int[] sp
                && IntStream.range(0, n).filter(j -> fl[ord[j]] == 3).map(j -> j + 1).toArray() instanceof int[] pB
                && IntStream.range(0, n).filter(j -> fl[ord[j]] == 1).map(j -> j + 1).toArray() instanceof int[] pM
                && IntStream.range(0, n).filter(j -> fl[ord[j]] == 2).map(j -> j + 1).toArray() instanceof int[] pA
                && new long[pB.length + 1] instanceof long[] sB && IntStream.range(0, pB.length).allMatch(i -> (sB[i + 1] = sB[i] + sp[pB[i] - 1]) >= 0)
                && new long[pM.length + 1] instanceof long[] sM && IntStream.range(0, pM.length).allMatch(i -> (sM[i + 1] = sM[i] + sp[pM[i] - 1]) >= 0)
                && new long[pA.length + 1] instanceof long[] sA && IntStream.range(0, pA.length).allMatch(i -> (sA[i + 1] = sA[i] + sp[pA[i] - 1]) >= 0)
                && new int[n + 2] instanceof int[] bc && new long[n + 2] instanceof long[] bs && new int[4] instanceof int[] ui
                && ((IntPredicate) (p0 -> (ui[0] = p0) > 0 && IntStream.range(0, 19).allMatch(z -> ui[0] > n
                        || (--bc[ui[0]] >= 0 && (bs[ui[0]] -= sp[p0 - 1]) >= 0 && (ui[0] += ui[0] & -ui[0]) > 0)))) instanceof IntPredicate rem
                && ((IntPredicate) (p0 -> (ui[0] = p0) > 0 && IntStream.range(0, 19).allMatch(z -> ui[0] > n
                        || (++bc[ui[0]] > 0 && (bs[ui[0]] += sp[p0 - 1]) >= 0 && (ui[0] += ui[0] & -ui[0]) > 0)))) instanceof IntPredicate add
                && new int[4] instanceof int[] di && new long[2] instanceof long[] dq
                && ((IntToLongFunction) (qq -> qq <= 0 ? 0L
                        : (dq[0] = 0) == 0 && (di[0] = 0) == 0 && (di[1] = qq) > 0
                                && IntStream.range(0, 18).map(i -> 17 - i).allMatch(z -> (Integer) (1 << z) instanceof Integer pw
                                        && (di[0] + pw > n || bc[di[0] + pw] >= di[1]
                                                || ((di[1] -= bc[di[0] + pw]) >= 0 && (dq[0] += bs[di[0] + pw]) >= 0 && (di[0] += pw) > 0)))
                                ? dq[0] + sp[di[0]] : 0L)) instanceof IntToLongFunction qsum
                && IntStream.rangeClosed(1, n).allMatch(j -> add.test(j))
                && new int[]{Math.min(k, pM.length), Math.min(k, pA.length)} instanceof int[] pt
                && IntStream.range(0, pt[0]).allMatch(i -> rem.test(pM[i])) && IntStream.range(0, pt[1]).allMatch(i -> rem.test(pA[i]))
                && new long[]{Long.MAX_VALUE} instanceof long[] best
                && IntStream.rangeClosed(0, Math.min(pB.length, m)).allMatch(t ->
                        (t == 0 || rem.test(pB[t - 1]))
                                && (Integer) Math.max(0, k - t) instanceof Integer x
                                && (pt[0] <= Math.min(x, pM.length) || add.test(pM[--pt[0]]))
                                && (pt[1] <= Math.min(x, pA.length) || add.test(pA[--pt[1]]))
                                && (x > pM.length || x > pA.length || t + 2 * x > m
                                        || (Long) (sB[t] + sM[x] + sA[x] + qsum.applyAsLong(m - t - 2 * x)) instanceof Long cand
                                                && (best[0] = Math.min(best[0], cand)) >= 0))
                ? (best[0] == Long.MAX_VALUE ? -1L : best[0]) : "");
    }
}
