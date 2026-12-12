import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1 + n] instanceof Integer q && Arrays.copyOfRange(o, 1, 1 + n) instanceof int[] a
                && Arrays.stream(a).distinct().sorted().toArray() instanceof int[] vals && (Integer) vals.length instanceof Integer V
                && (Integer) Integer.highestOneBit(Math.max(V, n) * 2 - 1) instanceof Integer S
                && new int[2 * S] instanceof int[] mp && IntStream.of(0).peek(z -> Arrays.fill(mp, -1)).sum() == 0 && new int[2 * S] instanceof int[] t && IntStream.of(0).peek(z -> Arrays.fill(t, Integer.MAX_VALUE)).sum() == 0
                && (IntBinaryOperator) ((l, r) -> new int[]{l + S, r + S + 1, -1} instanceof int[] w && IntStream.range(0, 64).takeWhile(z -> w[0] < w[1]).allMatch(z -> ((w[0] & 1) == 1 ? (w[2] = Math.max(w[2], mp[w[0]++])) : 0) + ((w[1] & 1) == 1 ? (w[2] = Math.max(w[2], mp[--w[1]])) : 0) != 0.5 && (w[0] >>= 1) + (w[1] >>= 1) >= 0) ? w[2] : -1) instanceof IntBinaryOperator qmax
                && (IntBinaryOperator) ((p, d) -> d < t[p + S] ? IntStream.iterate(p + S, x -> x > 0, x -> x >> 1).allMatch(x -> d < t[x] && (t[x] = d) >= 0) ? 0 : 0 : 0) instanceof IntBinaryOperator upd
                && (IntUnaryOperator) (v -> (Integer) Arrays.binarySearch(vals, v) instanceof Integer b ? b >= 0 ? b : -b - 1 : 0) instanceof IntUnaryOperator lb
                && new int[n] instanceof int[] id && IntStream.range(0, n).allMatch(i -> (id[i] = lb.applyAsInt(a[i])) >= 0)
                && IntStream.range(0, q).boxed().sorted(Comparator.comparingInt(i -> o[3 + n + 2 * i])).mapToInt(i -> i).toArray() instanceof int[] qo && new int[q] instanceof int[] ans && new int[]{0, 0, 0} instanceof int[] cur
                && Arrays.stream(qo).allMatch(i -> IntStream.range(cur[0], o[3 + n + 2 * i]).allMatch(r -> (cur[1] = V - 1) >= 0
                            && IntStream.range(0, 64).takeWhile(z -> cur[1] >= id[r] && (cur[2] = qmax.applyAsInt(id[r], cur[1])) >= 0).allMatch(z -> upd.applyAsInt(cur[2], a[cur[2]] - a[r]) >= 0
                                && (cur[1] = a[cur[2]] == a[r] ? -1 : lb.applyAsInt((int) (((long) a[r] + a[cur[2]]) / 2 + 1)) - 1) > -9)
                            && (cur[1] = 0) >= 0
                            && IntStream.range(0, 64).takeWhile(z -> cur[1] <= id[r] && (cur[2] = qmax.applyAsInt(cur[1], id[r])) >= 0).allMatch(z -> upd.applyAsInt(cur[2], a[r] - a[cur[2]]) >= 0
                                && (cur[1] = a[cur[2]] == a[r] ? V + 1 : lb.applyAsInt((int) (((long) a[r] + a[cur[2]] + 1) / 2))) > -9)
                            && IntStream.iterate(id[r] + S, x -> x > 0, x -> x >> 1).allMatch(x -> (mp[x] = Math.max(mp[x], r)) >= 0) && (cur[0] = r + 1) > 0)
                        && new int[]{o[2 + n + 2 * i] - 1 + S, o[3 + n + 2 * i] - 1 + S + 1, Integer.MAX_VALUE} instanceof int[] qq
                        && IntStream.range(0, 64).takeWhile(z -> qq[0] < qq[1]).allMatch(z -> ((qq[0] & 1) == 1 ? (qq[2] = Math.min(qq[2], t[qq[0]++])) : 0) + ((qq[1] & 1) == 1 ? (qq[2] = Math.min(qq[2], t[--qq[1]])) : 0) != 0.5 && (qq[0] >>= 1) + (qq[1] >>= 1) >= 0)
                        && (ans[i] = qq[2]) >= 0)
                ? Arrays.stream(ans).mapToObj(String::valueOf).collect(Collectors.joining("\n")) : "");
    }
}
