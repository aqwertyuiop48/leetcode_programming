import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[2 * n - 1] instanceof Integer q
                && new int[n + 1] instanceof int[] head && new int[2 * n] instanceof int[] nxt && new int[2 * n] instanceof int[] to && new int[n + 1] instanceof int[] par && new int[n + 1] instanceof int[] dep && new int[n] instanceof int[] ord && new int[n + 1] instanceof int[] sz && new int[n + 1] instanceof int[] dsu && new int[]{1} instanceof int[] qe
                && new long[n + 1] instanceof long[] s && new long[n + 1] instanceof long[] sc && new long[1] instanceof long[] ans
                && IntStream.range(0, n - 1).filter(i -> (to[2 * i + 1] = o[2 + 2 * i]) + (nxt[2 * i + 1] = head[o[1 + 2 * i]]) + (head[o[1 + 2 * i]] = 2 * i + 1) + (to[2 * i + 2] = o[1 + 2 * i]) + (nxt[2 * i + 2] = head[o[2 + 2 * i]]) + (head[o[2 + 2 * i]] = 2 * i + 2) < 0).count() == 0
                && (ord[0] = 1) > 0
                && IntStream.range(0, n).allMatch(i -> (Integer) ord[i] instanceof Integer v && IntStream.iterate(head[v], e -> e != 0, e -> nxt[e]).filter(e -> to[e] != par[v] && (par[to[e]] = v) + (dep[to[e]] = dep[v] + 1) + (ord[qe[0]++] = to[e]) < 0).count() == 0)
                && IntStream.rangeClosed(1, n).filter(v -> (sz[v] = 1) + (dsu[v] = v) + (s[v] = 1) < 0).count() == 0
                && IntStream.range(0, n - 1).filter(ii -> (Integer) ord[n - 1 - ii] instanceof Integer v && (sz[par[v]] += sz[v]) + (sc[par[v]] += (long) sz[v] * (sz[v] - 1)) < 0).count() == 0
                && (Long) ((long) (n - 1) * (n - 2)) instanceof Long K
                && ((LongUnaryOperator) w -> s[(int) w] * (K - sc[(int) w] - (long) (n - sz[(int) w]) * (n - sz[(int) w] - 1))) instanceof LongUnaryOperator ct
                && IntStream.rangeClosed(1, n).filter(v -> (ans[0] += ct.applyAsLong(v)) < 0).count() == 0
                && ((IntUnaryOperator) x -> IntStream.iterate(x, y -> dsu[y] != y, y -> dsu[y] = dsu[dsu[y]]).reduce((a, b) -> b) instanceof OptionalInt r && r.isPresent() ? dsu[r.getAsInt()] : x) instanceof IntUnaryOperator find
                ? ans[0] + "\n" + IntStream.range(0, q).mapToObj(k -> IntStream.range(0, n).anyMatch(z -> (Integer) find.applyAsInt(o[2 * n + 2 * k]) instanceof Integer a && (Integer) find.applyAsInt(o[2 * n + 2 * k + 1]) instanceof Integer b
                        && (a - b == 0 || ((Integer) (dep[a] >= dep[b] ? a : b) instanceof Integer A && (Integer) find.applyAsInt(par[A]) instanceof Integer P
                                && (ans[0] -= ct.applyAsLong(A) + ct.applyAsLong(P)) + (dsu[A] = P) + (s[P] += s[A]) + (sc[P] += sc[A] - (long) sz[A] * (sz[A] - 1)) + (ans[0] += ct.applyAsLong(P)) < 0) || false)) ? ans[0] : ans[0]).map(String::valueOf).collect(Collectors.joining("\n")) : "");
    }
}
