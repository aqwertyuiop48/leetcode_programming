import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer q
                && IntStream.range(0, n).map(i -> IntStream.range(0, q).filter(j -> o[2 + 4 * j] == 1 && o[3 + 4 * j] <= i + 1 && i + 1 <= o[4 + 4 * j]).map(j -> o[5 + 4 * j]).max().orElse(1)).toArray() instanceof int[] lo
                && IntStream.range(0, n).map(i -> IntStream.range(0, q).filter(j -> o[2 + 4 * j] == 2 && o[3 + 4 * j] <= i + 1 && i + 1 <= o[4 + 4 * j]).map(j -> o[5 + 4 * j]).min().orElse(n)).toArray() instanceof int[] hi
                && (Integer) (2 * n + 2) instanceof Integer V && (Integer) (n + n * n + n * n) instanceof Integer M && (Integer) (2 * M) instanceof Integer E
                && new int[E] instanceof int[] fr && new int[E] instanceof int[] to && new int[E] instanceof int[] cap && new int[E] instanceof int[] cost
                && IntStream.range(0, E).map(e -> (Integer) (e / 2) instanceof Integer id
                    ? (fr[e] = (e & 1) == 0 ? (id < n ? 0 : id < n + n * n ? (id - n) / n + 1 : n + 1 + (id - n - n * n) / n) : (id < n ? id + 1 : id < n + n * n ? n + 1 + (id - n) % n : 2 * n + 1))
                    + (to[e] = (e & 1) == 1 ? (id < n ? 0 : id < n + n * n ? (id - n) / n + 1 : n + 1 + (id - n - n * n) / n) : (id < n ? id + 1 : id < n + n * n ? n + 1 + (id - n) % n : 2 * n + 1))
                    + (cap[e] = (e & 1) == 1 ? 0 : id < n ? 1 : id < n + n * n ? (lo[(id - n) / n] <= (id - n) % n + 1 && (id - n) % n + 1 <= hi[(id - n) / n] ? 1 : 0) : 1)
                    + (cost[e] = id < n + n * n ? 0 : (e & 1) == 1 ? -(2 * ((id - n - n * n) % n) + 1) : 2 * ((id - n - n * n) % n) + 1) : 0).sum() > Integer.MIN_VALUE
                && new int[V] instanceof int[] dist && new int[V] instanceof int[] pe && new int[]{0, 0, 0} instanceof int[] acc
                && (IntStream.range(0, n).allMatch(z -> IntStream.range(0, V).map(i -> dist[i] = 1 << 20).sum() > 0 && (dist[0] = 0) == 0
                    && IntStream.range(0, V).anyMatch(r -> IntStream.range(0, E).filter(e -> cap[e] > 0 && dist[fr[e]] < 1 << 20 && dist[fr[e]] + cost[e] < dist[to[e]] && (pe[to[e]] = e) >= 0 && (dist[to[e]] = dist[fr[e]] + cost[e]) < 1 << 20).count() == 0)
                    && dist[V - 1] < 1 << 20 && (acc[1] += dist[V - 1]) + (acc[0]++) + (acc[2] = V - 1) >= 0
                    && IntStream.range(0, V).allMatch(r -> acc[2] == 0 || ((cap[pe[acc[2]]]--) + (cap[pe[acc[2]] ^ 1]++) + (acc[2] = fr[pe[acc[2]]]) > 0))) || true)
                ? acc[0] == n ? acc[1] : -1 : "");
    }
}
