
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 4] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer k && (Integer) o[2] instanceof Integer d
                && Arrays.copyOfRange(o, 3, 3 + n) instanceof int[] a
                && new int[]{0, 1, 0, 0, 0} instanceof int[] bst
                ? d == 0
                        ? (IntStream.range(0, n).allMatch(r -> (r > 0 && a[r] == a[r - 1] ? ++bst[4] > 0 : (bst[4] = 1) > 0)
                                && (bst[4] <= bst[1] || ((bst[1] = bst[4]) > 0 && (bst[0] = r - bst[4] + 1) >= 0)))
                                ? (bst[0] + 1) + " " + (bst[0] + bst[1]) : "")
                        : (IntStream.range(0, n).map(i -> Math.floorDiv(a[i], d)).toArray() instanceof int[] b
                                && (Integer) (Integer.highestOneBit(n) == n ? n : Integer.highestOneBit(n) * 2) instanceof Integer sz
                                && new long[2 * sz] instanceof long[] mn && new long[sz] instanceof long[] ad
                                && new long[4] instanceof long[] qa && new int[4] instanceof int[] uv && new int[2] instanceof int[] dn && new long[2] instanceof long[] dv
                                && IntStream.range(0, sz).allMatch(i -> (mn[sz + i] = i < n ? i : 100000000000000000L) >= 0)
                                && (sz < 2 || IntStream.range(1, sz).map(i -> sz - i).allMatch(i -> (mn[i] = Math.min(mn[2 * i], mn[2 * i + 1])) >= 0))
                                && ((IntPredicate) (zz -> (uv[2] = (int) qa[0] + sz) >= 0 && (uv[3] = (int) qa[1] + sz) >= 0 && (uv[0] = uv[2]) >= 0 && (uv[1] = uv[3] + 1) >= 0
                                        && IntStream.range(1, 20).allMatch(i ->
                                                (uv[0] >= uv[1] || (((uv[0] & 1) == 0 || ((mn[uv[0]] += qa[2]) > Long.MIN_VALUE && (uv[0] >= sz || (ad[uv[0]] += qa[2]) > Long.MIN_VALUE) && ++uv[0] > 0))
                                                        && ((uv[1] & 1) == 0 || (--uv[1] >= 0 && (mn[uv[1]] += qa[2]) > Long.MIN_VALUE && (uv[1] >= sz || (ad[uv[1]] += qa[2]) > Long.MIN_VALUE)))
                                                        && (uv[0] >>= 1) >= 0 && (uv[1] >>= 1) >= 0))
                                                        && ((uv[2] >> i) < 1 || (mn[uv[2] >> i] = Math.min(mn[2 * (uv[2] >> i)], mn[2 * (uv[2] >> i) + 1]) + ad[uv[2] >> i]) > Long.MIN_VALUE)
                                                        && ((uv[3] >> i) < 1 || (mn[uv[3] >> i] = Math.min(mn[2 * (uv[3] >> i)], mn[2 * (uv[3] >> i) + 1]) + ad[uv[3] >> i]) > Long.MIN_VALUE)))) instanceof IntPredicate upd
                                && a.clone() instanceof int[] sa && IntStream.of(0).peek(z -> Arrays.sort(sa)).sum() == 0
                                && IntStream.range(0, n).map(i -> Arrays.binarySearch(sa, a[i])).toArray() instanceof int[] cid
                                && new int[n] instanceof int[] lst && IntStream.of(0).peek(z -> Arrays.fill(lst, -1)).sum() == 0
                                && new int[n] instanceof int[] smax && new int[n] instanceof int[] smin && new int[4] instanceof int[] st
                                && IntStream.range(0, n).allMatch(r ->
                                        (Integer) (r > 0 && Math.floorMod(a[r], d) == Math.floorMod(a[r - 1], d) ? st[3] : r) instanceof Integer bs
                                                && (st[3] = bs) >= 0
                                                && (Integer) Math.max(st[2], Math.max(bs, lst[cid[r]] + 1)) instanceof Integer nl
                                                && (nl <= st[2] || ((qa[0] = st[2]) >= 0 && (qa[1] = nl - 1) >= 0 && (qa[2] = 1000000000000000L) > 0 && upd.test(0)))
                                                && (st[2] = nl) >= 0
                                                && (lst[cid[r]] = r) >= 0
                                                && (IntStream.range(0, n).anyMatch(z -> !(st[0] > 0 && b[smax[st[0] - 1]] <= b[r]
                                                        && (qa[0] = st[0] > 1 ? smax[st[0] - 2] + 1 : 0) >= 0 && (qa[1] = smax[st[0] - 1]) >= 0
                                                                && (qa[2] = (long) b[r] - b[smax[st[0] - 1]]) > Long.MIN_VALUE && upd.test(0) && --st[0] >= 0)) || true)
                                                && (smax[st[0]++] = r) >= 0
                                                && (IntStream.range(0, n).anyMatch(z -> !(st[1] > 0 && b[smin[st[1] - 1]] >= b[r]
                                                        && (qa[0] = st[1] > 1 ? smin[st[1] - 2] + 1 : 0) >= 0 && (qa[1] = smin[st[1] - 1]) >= 0
                                                                && (qa[2] = (long) b[smin[st[1] - 1]] - b[r]) > Long.MIN_VALUE && upd.test(0) && --st[1] >= 0)) || true)
                                                && (smin[st[1]++] = r) >= 0
                                                && (qa[3] = (long) k + r) > Long.MIN_VALUE && (dn[0] = 1) > 0 && (dv[0] = 0) == 0
                                                && (Integer) (mn[1] > qa[3] ? -1
                                                        : IntStream.range(0, 20).allMatch(z -> dn[0] >= sz || (dv[0] += ad[dn[0]]) > Long.MIN_VALUE
                                                                && (dn[0] = dv[0] + mn[2 * dn[0]] <= qa[3] ? 2 * dn[0] : 2 * dn[0] + 1) > 0) ? dn[0] - sz : -1) instanceof Integer l
                                                && (l < 0 || r - l + 1 <= bst[1] || ((bst[1] = r - l + 1) > 0 && (bst[0] = l) >= 0)))
                                ? (bst[0] + 1) + " " + (bst[0] + bst[1]) : "")
                : "");
    }
}
