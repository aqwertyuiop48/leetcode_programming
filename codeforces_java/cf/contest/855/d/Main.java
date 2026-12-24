import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[2 * n + 1] instanceof Integer q
                && new int[n + 1] instanceof int[] head && new int[n + 1] instanceof int[] nxt && new int[n + 1] instanceof int[] ord && new int[n + 1] instanceof int[] dep && new int[n + 1] instanceof int[] z0 && new int[n + 1] instanceof int[] z1 && new int[n + 1] instanceof int[] sz && new int[n + 1] instanceof int[] tin && new int[n + 1] instanceof int[] off && new int[]{0} instanceof int[] qe
                && IntStream.rangeClosed(1, n).filter(i -> o[2 * i - 1] < 0 ? (ord[qe[0]++] = i) > 0 && (z0[i] = i) + (z1[i] = i) < 0 : (nxt[i] = head[o[2 * i - 1]]) + (head[o[2 * i - 1]] = i) < 0).count() == 0
                && IntStream.range(0, n).allMatch(i -> (Integer) ord[i] instanceof Integer v && IntStream.iterate(head[v], c -> c != 0, c -> nxt[c]).filter(c -> (ord[qe[0]++] = c) + (dep[c] = dep[v] + 1) + (z0[c] = o[2 * c] == 0 ? z0[v] : c) + (z1[c] = o[2 * c] == 1 ? z1[v] : c) < 0).count() == 0)
                && IntStream.range(0, n).filter(i -> (sz[ord[i]] += 1) < 0).count() == 0
                && IntStream.range(0, n).filter(ii -> (Integer) ord[n - 1 - ii] instanceof Integer v && o[2 * v - 1] > 0 && (sz[o[2 * v - 1]] += sz[v]) < 0).count() == 0
                && new int[]{0} instanceof int[] cur
                && IntStream.range(0, n).filter(i -> (Integer) ord[i] instanceof Integer v && ((o[2 * v - 1] < 0 ? ((tin[v] = cur[0]) + (cur[0] += sz[v])) : ((tin[v] = off[o[2 * v - 1]]) + (off[o[2 * v - 1]] += sz[v]))) + (off[v] = tin[v] + 1)) < 0).count() == 0
                && ((BiPredicate<Integer, Integer>) (a, b) -> tin[a] <= tin[b] && tin[b] < tin[a] + sz[a]) instanceof BiPredicate<Integer, Integer> anc
                ? IntStream.range(0, q).mapToObj(k -> (Integer) o[2 * n + 3 * k + 3] instanceof Integer u && (Integer) o[2 * n + 3 * k + 4] instanceof Integer v
                        && (o[2 * n + 3 * k + 2] == 1 ? u - v != 0 && anc.test(u, v) && dep[u] >= dep[z0[v]]
                            : (Integer) z0[u] instanceof Integer A && (Integer) z1[v] instanceof Integer B
                                && (A - v != 0 && anc.test(A, v) && dep[A] >= dep[B] || B - v != 0 && anc.test(B, u) && dep[B] >= dep[A])) ? "YES" : "NO").collect(Collectors.joining("\n")) : "");
    }
}
