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
                && (IntFunction<int[]>) (root -> new int[]{-1, 0} instanceof int[] res ? (new int[n + 1] instanceof int[] par && new int[n] instanceof int[] ord && new int[]{1} instanceof int[] sz && (ord[0] = root) > 0 && (par[root] = 0) == 0
                        && IntStream.range(0, n).allMatch(i -> Stream.iterate(hd[ord[i]], e -> e >= 0, e -> nx[e]).allMatch(e -> to[e] == par[ord[i]] || (par[to[e]] = ord[i]) + (ord[sz[0]++] = to[e]) > 0))
                        && new int[n + 1] instanceof int[] len
                        && IntStream.iterate(n - 1, i -> i >= 0, i -> i - 1).allMatch(i -> (Integer) ord[i] instanceof Integer v
                            && Stream.iterate(hd[v], e -> e >= 0, e -> nx[e]).filter(e -> to[e] != par[v]).map(e -> len[to[e]] < 0 ? -1 : len[to[e]] + 1).collect(Collectors.toSet()) instanceof Set<Integer> s
                            && (s.contains(-1) || s.size() > 2 ? (len[v] = -1) < 0 && false : s.size() == 2 && v != root ? (len[v] = -1) < 0 && (res[1] = res[1] == 0 ? v : res[1]) > 0 && false
                                : (len[v] = s.size() == 2 ? s.stream().mapToInt(x -> x).sum() : s.stream().mapToInt(x -> x).sum()) >= 0))
                        ? new int[]{len[root], 0} : new int[]{-1, res[1]}) : null) instanceof IntFunction<int[]> solve
                && solve.apply(1) instanceof int[] r1 && (r1[0] >= 0 ? r1 : r1[1] > 0 ? solve.apply(r1[1]) : r1) instanceof int[] r2
                ? r2[0] < 0 ? -1 : IntStream.iterate(r2[0], x -> x % 2 == 0 && x > 0 ? x / 2 : x).limit(25).reduce((a, b) -> b).getAsInt() : "");
    }
}
