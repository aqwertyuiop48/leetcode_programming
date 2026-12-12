import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && new int[n + 1] instanceof int[] hd && new int[2 * n] instanceof int[] nx && new int[2 * n] instanceof int[] to
                && IntStream.rangeClosed(0, n).allMatch(i -> (hd[i] = -1) < 0)
                && IntStream.range(0, 2 * (n - 1)).allMatch(e -> (to[e] = o[1 + (e ^ 1)]) >= 0 && (nx[e] = hd[o[1 + e]]) > -2 && (hd[o[1 + e]] = e) >= 0)
                && new int[n + 1] instanceof int[] par && new int[n] instanceof int[] ord && new int[]{1} instanceof int[] sz && (ord[0] = 1) > 0
                && IntStream.range(0, n).allMatch(i -> Stream.iterate(hd[ord[i]], e -> e >= 0, e -> nx[e]).allMatch(e -> to[e] == par[ord[i]] || (par[to[e]] = ord[i]) + (ord[sz[0]++] = to[e]) > 0))
                && (LongUnaryOperator) (z -> (z = ((z = (z ^ (z >>> 33)) * 0xff51afd7ed558ccdL) ^ (z >>> 33)) * 0xc4ceb9fe1a85ec53L) ^ (z >>> 33)) instanceof LongUnaryOperator mx
                && (LongUnaryOperator) (z -> mx.applyAsLong(z * 31 + 1234567)) instanceof LongUnaryOperator M && (LongUnaryOperator) (z -> mx.applyAsLong(z ^ 0x9e3779b97f4a7c15L)) instanceof LongUnaryOperator G
                && new long[n + 1] instanceof long[] sd && new long[n + 1] instanceof long[] D && new long[n + 1] instanceof long[] S && new long[n + 1] instanceof long[] U && new long[n + 1] instanceof long[] F
                && IntStream.iterate(n - 1, i -> i >= 0, i -> i - 1).allMatch(i -> (D[ord[i]] = M.applyAsLong(sd[ord[i]])) != 0 | true && (i == 0 || (sd[par[ord[i]]] += G.applyAsLong(D[ord[i]])) != 0 | true))
                && (S[1] = sd[1]) != 0 | true && (F[1] = M.applyAsLong(S[1])) != 0 | true
                && IntStream.range(1, n).allMatch(i -> (Integer) ord[i] instanceof Integer v && (U[v] = M.applyAsLong(S[par[v]] - G.applyAsLong(D[v]))) != 0 | true && (S[v] = sd[v] + G.applyAsLong(U[v])) != 0 | true && (F[v] = M.applyAsLong(S[v])) != 0 | true)
                && new HashMap<Long, Integer>() instanceof HashMap<Long, Integer> cnt && (BiPredicate<Long, Integer>) ((key, dl) -> cnt.merge(key, dl, Integer::sum) instanceof Integer r && (r != 0 || cnt.remove(key) != null)) instanceof BiPredicate<Long, Integer> upd
                && upd.test(F[1], 1) && IntStream.rangeClosed(2, n).allMatch(v -> upd.test(D[v], 1))
                && new int[n + 1] instanceof int[] res && new ArrayDeque<Integer>() instanceof ArrayDeque<Integer> stk && stk.add(1)
                && Stream.generate(stk::pollLast).takeWhile(Objects::nonNull).allMatch(x -> x >= 0
                        ? (x == 1 || upd.test(F[par[x]], -1) && upd.test(D[x], -1) && upd.test(U[x], 1) && upd.test(F[x], 1)) && (res[x] = cnt.size()) > 0 && stk.add(~x)
                            && Stream.iterate(hd[x], e -> e >= 0, e -> nx[e]).allMatch(e -> to[e] == par[x] || stk.add(to[e]))
                        : ~x == 1 || upd.test(F[~x], -1) && upd.test(U[~x], -1) && upd.test(D[~x], 1) && upd.test(F[par[~x]], 1))
                && (Integer) IntStream.rangeClosed(1, n).map(v -> res[v]).max().getAsInt() instanceof Integer best
                ? IntStream.rangeClosed(1, n).filter(v -> res[v] == best).findFirst().getAsInt() : "");
    }
}
