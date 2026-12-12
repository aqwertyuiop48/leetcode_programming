import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m
                && (Integer) (Integer.highestOneBit(n) * 2) instanceof Integer SZ
                && new int[2 * SZ] instanceof int[] tg && new int[2 * SZ] instanceof int[] mt
                && IntStream.range(0, 2 * SZ).allMatch(i -> (tg[i] = Integer.MAX_VALUE) > 0 && (mt[i] = -1) < 0)
                && new int[n + 1] instanceof int[] ub && IntStream.rangeClosed(0, n).allMatch(i -> (ub[i] = Integer.MAX_VALUE) > 0)
                && new int[n + 1] instanceof int[] fr && new int[m + 1] instanceof int[] qx && new int[m + 1] instanceof int[] qw && new int[16] instanceof int[] s
                && (s[8] = 2) > 0
                && ((IntPredicate) (zz -> (s[2] = Integer.MAX_VALUE) > 0
                        && IntStream.range(0, 21).allMatch(j -> (s[2] = Math.min(s[2], tg[(s[0] + SZ) >> j])) > -1))) instanceof IntPredicate pq
                && ((IntPredicate) (zz -> IntStream.range(0, 21).allMatch(j -> s[4] >= s[5]
                        || ((s[4] & 1) == 0 || (tg[s[4]] = Math.min(tg[s[4]], s[3])) > -1 && ++s[4] > 0)
                        && ((s[5] & 1) == 0 || (tg[--s[5]] = Math.min(tg[s[5]], s[3])) > -1)
                        && (s[4] >>= 1) >= 0 && (s[5] >>= 1) >= 0))) instanceof IntPredicate cm
                && ((IntPredicate) (zz -> IntStream.range(0, 21).allMatch(j -> s[4] >= s[5]
                        || ((s[4] & 1) == 0 || (s[2] = Math.max(s[2], mt[s[4]])) > -2 && ++s[4] > 0)
                        && ((s[5] & 1) == 0 || (s[2] = Math.max(s[2], mt[--s[5]])) > -2)
                        && (s[4] >>= 1) >= 0 && (s[5] >>= 1) >= 0))) instanceof IntPredicate rm
                && ((IntPredicate) (zz -> (mt[s[6] + SZ] = s[7]) > -2
                        && IntStream.rangeClosed(1, 20).allMatch(j -> ((s[6] + SZ) >> j) == 0
                                || (mt[(s[6] + SZ) >> j] = Math.max(mt[2 * ((s[6] + SZ) >> j)], mt[2 * ((s[6] + SZ) >> j) + 1])) > -2))) instanceof IntPredicate as
                && IntStream.range(0, m).allMatch(i -> (Integer) o[s[8]] instanceof Integer ty
                        && (ty == 1
                                ? (s[4] = o[s[8] + 1] + SZ) > 0 && (s[5] = o[s[8] + 2] + SZ + 1) > 0 && (s[2] = -1) < 0 && rm.test(0)
                                        && (s[2] <= o[s[8] + 3] || (s[9] = 1) > 0)
                                        && (qx[s[10]] = o[s[8] + 3]) >= 0 && (qw[s[10]++] = s[2] == o[s[8] + 3] ? 1 : 0) >= 0
                                        && (s[4] = o[s[8] + 1] + SZ) > 0 && (s[5] = o[s[8] + 2] + SZ + 1) > 0 && (s[3] = o[s[8] + 3]) >= 0 && cm.test(0)
                                        && (s[8] += 4) > 0
                                : (s[0] = o[s[8] + 1]) > 0 && (fr[s[0]] == 1 || (fr[s[0]] = 1) > 0 && pq.test(0) && (ub[s[0]] = s[2]) >= 0)
                                        && (s[6] = o[s[8] + 1]) > 0 && (s[7] = o[s[8] + 2]) >= 0 && as.test(0) && (s[8] += 3) > 0))
                && IntStream.rangeClosed(1, n).allMatch(k -> fr[k] == 1 || (s[0] = k) > 0 && pq.test(0) && (ub[k] = s[2]) >= 0)
                && (Integer) s[10] instanceof Integer Q
                && LongStream.range(0, Q).map(i -> ((long) qx[(int) i] << 20) | i).sorted().toArray() instanceof long[] sk
                && IntStream.range(0, Q).map(i -> (int) (sk[i] >> 20)).toArray() instanceof int[] sx
                && IntStream.range(0, Q).map(i -> (int) (sk[i] & 0xFFFFF)).toArray() instanceof int[] qi
                && new int[Q + 1] instanceof int[] cq && new int[Q + 1] instanceof int[] fst
                && IntStream.rangeClosed(1, n).allMatch(k -> ub[k] == Integer.MAX_VALUE
                        || (Integer) Arrays.binarySearch(sx, 0, Q, ub[k]) instanceof Integer j && ++cq[j] > 0 && (fst[j] > 0 || (fst[j] = k) > 0))
                && s[9] == 0 && IntStream.range(0, Q).allMatch(j -> qw[qi[j]] == 1 || cq[j] > 0)
                && (Integer) IntStream.range(0, Q).filter(j -> qw[qi[j]] == 0).map(j -> sx[j]).reduce(0, (a, b) -> a | b) instanceof Integer F
                && new int[n + 1] instanceof int[] cp && new int[n + 1] instanceof int[] fo
                && IntStream.rangeClosed(1, n).allMatch(k -> ub[k] == Integer.MAX_VALUE ? (cp[k] = 1000000000) > 0
                        : (Integer) Arrays.binarySearch(sx, 0, Q, ub[k]) instanceof Integer j
                                && (cp[k] = ub[k]) >= 0 && (qw[qi[j]] == 1 || fst[j] != k || (fo[k] = 1) > 0))
                && (s[11] = -1) < 0
                && (IntStream.range(0, 30).anyMatch(t -> (Integer) (29 - t) instanceof Integer bb
                        && (Long) IntStream.rangeClosed(1, n).filter(k -> fo[k] == 0 && (cp[k] >> bb & 1) == 1).count() instanceof Long c
                        && (c >= 2 || c == 1 && (F >> bb & 1) == 1)
                        && (s[11] = bb) >= 0
                        && (s[12] = IntStream.rangeClosed(1, n).filter(k -> fo[k] == 0 && (cp[k] >> bb & 1) == 1).findFirst().getAsInt()) > 0) || true)
                && new StringBuilder("YES\n") instanceof StringBuilder sb
                && IntStream.rangeClosed(1, n).allMatch(k -> sb.append(fo[k] == 1 ? cp[k]
                        : s[11] < 0 ? cp[k]
                        : k == s[12] ? (((cp[k] >> s[11]) ^ 1) << s[11]) | ((1 << s[11]) - 1)
                        : (cp[k] >> s[11]) << s[11]).append(k < n ? ' ' : '\n') != null)
                ? sb.toString() : "NO\n");
    }
}
