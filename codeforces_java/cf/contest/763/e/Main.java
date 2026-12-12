import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer k && (Integer) o[2] instanceof Integer m && (Integer) o[3 + 2 * m] instanceof Integer q
                && new int[n + 2] instanceof int[] nb && IntStream.range(0, m).allMatch(e -> (Integer) Math.min(o[3 + 2 * e], o[4 + 2 * e]) instanceof Integer u && (nb[u] |= 1 << (Math.max(o[3 + 2 * e], o[4 + 2 * e]) - u - 1)) > 0)
                && new int[n + 2] instanceof int[] par && new int[n + 2] instanceof int[] tp
                && new IntUnaryOperator[1] instanceof IntUnaryOperator[] FD && (FD[0] = x -> par[x] == x ? x : (par[x] = FD[0].applyAsInt(par[x]))) != null && FD[0] instanceof IntUnaryOperator fd
                && new IntUnaryOperator[1] instanceof IntUnaryOperator[] FT && (FT[0] = x -> tp[x] == x ? x : (tp[x] = FT[0].applyAsInt(tp[x]))) != null && FT[0] instanceof IntUnaryOperator ft
                && new int[n + 2] instanceof int[] cL && new int[n + 2] instanceof int[] cR && new int[(n + 2) * 5] instanceof int[] lL && new int[(n + 2) * 5] instanceof int[] lR && new int[q] instanceof int[] ans && new int[1] instanceof int[] cnt
                && new ArrayDeque<Object[]>() instanceof ArrayDeque<Object[]> qu && qu.add(new Object[]{1, n, IntStream.range(0, q).toArray()})
                && Stream.generate(qu::poll).takeWhile(Objects::nonNull).allMatch(sg -> (Integer) sg[0] instanceof Integer lo && (Integer) sg[1] instanceof Integer hi && (int[]) sg[2] instanceof int[] qs
                        && (lo - hi == 0 ? Arrays.stream(qs).allMatch(i -> (ans[i] = 1) > 0) : (Integer) ((lo + hi) / 2) instanceof Integer mid
                            && qu.add(new Object[]{lo, mid, Arrays.stream(qs).filter(i -> o[5 + 2 * m + 2 * i] <= mid).toArray()}) && qu.add(new Object[]{mid + 1, hi, Arrays.stream(qs).filter(i -> o[4 + 2 * m + 2 * i] > mid).toArray()})
                            && Arrays.stream(qs).filter(i -> o[4 + 2 * m + 2 * i] <= mid && o[5 + 2 * m + 2 * i] > mid).toArray() instanceof int[] cq
                            && (cq.length == 0 || (cnt[0] = 0) == 0
                                && IntStream.iterate(mid, l -> l >= lo, l -> l - 1).allMatch(l -> (par[l] = l) + cnt[0]++ >= 0
                                    && IntStream.rangeClosed(1, k).allMatch(d -> l + d > mid || (nb[l] >> (d - 1) & 1) == 0 || (Integer) fd.applyAsInt(l) instanceof Integer ru && (Integer) fd.applyAsInt(l + d) instanceof Integer rv && (ru - rv == 0 || (par[ru] = rv) + cnt[0]-- > -9))
                                    && (cL[l] = cnt[0]) >= 0 && IntStream.range(0, k).allMatch(j -> (lL[l * 5 + j] = mid - j >= l ? fd.applyAsInt(mid - j) : -1) > -2))
                                && (cnt[0] = 0) == 0
                                && IntStream.rangeClosed(mid + 1, hi).allMatch(r -> (par[r] = r) + cnt[0]++ >= 0
                                    && IntStream.rangeClosed(1, k).allMatch(d -> r - d <= mid || (nb[r - d] >> (d - 1) & 1) == 0 || (Integer) fd.applyAsInt(r) instanceof Integer ru && (Integer) fd.applyAsInt(r - d) instanceof Integer rv && (ru - rv == 0 || (par[ru] = rv) + cnt[0]-- > -9))
                                    && (cR[r] = cnt[0]) >= 0 && IntStream.range(0, k).allMatch(j -> (lR[r * 5 + j] = mid + 1 + j <= r ? fd.applyAsInt(mid + 1 + j) : -1) > -2))
                                && Arrays.stream(cq).allMatch(i -> (Integer) o[4 + 2 * m + 2 * i] instanceof Integer l && (Integer) o[5 + 2 * m + 2 * i] instanceof Integer r
                                    && IntStream.range(0, k).allMatch(j -> (lL[l * 5 + j] < 0 || (tp[lL[l * 5 + j]] = lL[l * 5 + j]) >= 0) && (lR[r * 5 + j] < 0 || (tp[lR[r * 5 + j]] = lR[r * 5 + j]) >= 0))
                                    && (ans[i] = cL[l] + cR[r] - (int) IntStream.rangeClosed(Math.max(l, mid - k + 1), mid).flatMap(x -> IntStream.rangeClosed(mid + 1, Math.min(r, x + k)).filter(y -> (nb[x] >> (y - x - 1) & 1) == 1).map(y -> x * 8 + (y - x)))
                                        .filter(z -> (Integer) ft.applyAsInt(lL[l * 5 + mid - z / 8]) instanceof Integer ra && (Integer) ft.applyAsInt(lR[r * 5 + z / 8 + z % 8 - mid - 1]) instanceof Integer rb && ra - rb != 0 && (tp[ra] = rb) >= 0).count()) >= 0))))
                ? Arrays.stream(ans).mapToObj(String::valueOf).collect(Collectors.joining("\n")) : "");
    }
}
