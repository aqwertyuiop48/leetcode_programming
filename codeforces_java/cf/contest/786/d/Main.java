
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 97 ? (o[ps[0]++] = x) < 0
                        : x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[1]) | (ps[1] = 0) | (ps[2] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && (Integer) (2 + 3 * (n - 1)) instanceof Integer QB
                && new int[n + 2] instanceof int[] st
                && IntStream.range(0, n - 1).allMatch(k -> ++st[o[2 + 3 * k] + 1] > 0 && ++st[o[3 + 3 * k] + 1] > 0)
                && IntStream.rangeClosed(1, n).allMatch(v -> (st[v + 1] += st[v]) >= 0)
                && new int[n + 2] instanceof int[] pt && IntStream.rangeClosed(0, n + 1).allMatch(v -> (pt[v] = st[v]) >= 0)
                && new int[2 * n] instanceof int[] to && new int[2 * n] instanceof int[] da
                && IntStream.range(0, n - 1).allMatch(k -> (to[pt[o[2 + 3 * k]]] = o[3 + 3 * k]) > 0 && (da[pt[o[2 + 3 * k]]++] = o[4 + 3 * k]) > 0
                        && (to[pt[o[3 + 3 * k]]] = o[2 + 3 * k]) > 0 && (da[pt[o[3 + 3 * k]]++] = o[4 + 3 * k]) > 0)
                && new int[n + 1] instanceof int[] pos && new int[n] instanceof int[] parK && new int[n] instanceof int[] chK && new int[n] instanceof int[] dep
                && new int[n + 1] instanceof int[] sN && new int[n + 1] instanceof int[] sPN && new int[n + 1] instanceof int[] sPP && new int[n + 1] instanceof int[] sC
                && new int[8] instanceof int[] h
                && (sN[0] = 1) > 0 && (sPN[0] = 0) == 0 && (sPP[0] = -1) < 0 && (h[0] = 1) > 0 && (h[1] = 0) == 0
                && IntStream.range(0, n).allMatch(t -> (Integer) (--h[0]) instanceof Integer tp && (Integer) sN[tp] instanceof Integer x && (Integer) sPN[tp] instanceof Integer px
                        && (Integer) h[1]++ instanceof Integer k
                        && (pos[x] = k) >= 0 && (parK[k] = sPP[tp]) > -2 && (chK[k] = sC[tp]) >= 0 && (dep[k] = k == 0 ? 0 : dep[parK[k]] + 1) >= 0
                        && IntStream.range(st[x], st[x + 1]).allMatch(e -> to[e] == px
                                || (sN[h[0]] = to[e]) > 0 && (sPN[h[0]] = x) > 0 && (sPP[h[0]] = k) >= 0 && (sC[h[0]++] = da[e]) > 0))
                && new int[15 * n] instanceof int[] upT && IntStream.range(0, n).allMatch(v -> (upT[v] = Math.max(parK[v], 0)) >= 0)
                && IntStream.range(1, 15).allMatch(k -> IntStream.range(0, n).allMatch(v -> (upT[k * n + v] = upT[(k - 1) * n + upT[(k - 1) * n + v]]) >= 0))
                && new int[2] instanceof int[] sk && new int[n] instanceof int[] sz && IntStream.range(0, n).allMatch(v -> (sz[v] = 1) > 0)
                && IntStream.range(0, n - 1).allMatch(i -> (sz[parK[n - 1 - i]] += sz[n - 1 - i]) > 0)
                && new int[n] instanceof int[] F && new int[n] instanceof int[] dk && new int[n] instanceof int[] mk && new int[n + 3] instanceof int[] s && new int[m] instanceof int[] ans
                && IntStream.range(0, m).allMatch(j -> (h[2] = pos[o[QB + 2 * j]]) >= 0 && (h[3] = pos[o[QB + 2 * j + 1]]) >= 0
                        && (Integer) (dep[h[2]] - dep[h[3]]) instanceof Integer df
                        && IntStream.range(0, 15).allMatch(k -> (Math.abs(df) >> k & 1) == 0 || (df > 0 ? (h[2] = upT[k * n + h[2]]) : (h[3] = upT[k * n + h[3]])) >= 0)
                        && (h[2] == h[3] || IntStream.range(0, 15).allMatch(k -> upT[(14 - k) * n + h[2]] == upT[(14 - k) * n + h[3]]
                                || (h[2] = upT[(14 - k) * n + h[2]]) >= 0 && (h[3] = upT[(14 - k) * n + h[3]]) >= 0) && (h[2] = parK[h[2]]) >= 0)
                        && (Integer) dep[h[2]] instanceof Integer dl
                        && (Integer) pos[o[QB + 2 * j]] instanceof Integer a && (Integer) pos[o[QB + 2 * j + 1]] instanceof Integer b
                        && (Integer) (dep[a] + dep[b] - 2 * dl) instanceof Integer L
                        && (h[4] = b) >= 0 && (h[5] = L) >= 0
                        && LongStream.range(0, dep[b] - dl).allMatch(z -> (s[h[5]--] = chK[h[4]]) > 0 && (h[4] = parK[h[4]]) >= 0)
                        && (s[L + 1] = 0) == 0 && (h[6] = L) >= 0
                        && (F[a] = 0) == 0 && (dk[a] = 0) == 0 && (mk[a] = j + 1) > 0 && (h[4] = a) >= 0 && (h[7] = 0) == 0
                        && (h[1] = dep[a] - dl) >= 0
                        && (LongStream.range(0, dep[a]).anyMatch(z -> !((h[5] = parK[h[4]]) >= 0
                                && (dk[h[5]] = dk[h[4]] + 1) > 0 && (dk[h[5]] > h[1] || (s[dk[h[5]]] = chK[h[4]]) > 0)
                                && (F[h[5]] = F[h[4]] != 0 ? F[h[4]] : chK[h[4]] < s[dk[h[5]]] ? 1 : chK[h[4]] > s[dk[h[5]]] ? -1 : 0) > -2
                                && (mk[h[5]] = j + 1) > 0
                                && (F[h[5]] != 1 && (F[h[5]] != 0 || dk[h[5]] >= h[6]) || ++h[7] > 0) && (h[4] = h[5]) >= 0
                                && !(F[h[5]] == -1 || F[h[5]] == 0 && dk[h[5]] >= h[6]))) || true)
                        && LongStream.range(0, dep[h[4]]).allMatch(z -> (h[4] = parK[h[4]]) >= 0 && (mk[h[4]] = j + 1) > 0 && (F[h[4]] = -1) < 0)
                        && (sk[0] = 0) == 0 && (sk[1] = 0) == 0
                        && LongStream.range(1, n).filter(kk -> kk >= sk[0] && mk[(int) kk] != j + 1 && (dk[(int) kk] = dk[parK[(int) kk]] + 1) > 0
                                && (F[(int) kk] = F[parK[(int) kk]] != 0 ? F[parK[(int) kk]] : chK[(int) kk] < s[dk[(int) kk]] ? 1 : chK[(int) kk] > s[dk[(int) kk]] ? -1 : 0) > -2
                                && (F[(int) kk] == 1 ? (sk[1] += sz[(int) kk]) < 0 || (sk[0] = (int) kk + sz[(int) kk]) < 0
                                        : F[(int) kk] == 0 && dk[(int) kk] < h[6] ? ++sk[1] < 0 : (sk[0] = (int) kk + sz[(int) kk]) < 0)).count() >= 0
                        && (ans[j] = h[7] + sk[1]) >= 0)
                && new StringBuilder() instanceof StringBuilder sb
                && IntStream.range(0, m).allMatch(j -> sb.append(ans[j]).append('\n') != null)
                ? sb.toString() : "");
    }
}
