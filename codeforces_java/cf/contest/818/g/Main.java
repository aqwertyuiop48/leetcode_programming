import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new StringTokenizer(new String(System.in.readAllBytes())) instanceof StringTokenizer tk && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer n
                && IntStream.range(0, n).map(i -> Integer.parseInt(tk.nextToken())).toArray() instanceof int[] a
                && (Integer) (4 * n + 3) instanceof Integer V && (Integer) (4 * n) instanceof Integer S && (Integer) (4 * n + 1) instanceof Integer T
                && IntStream.range(0, V).map(i -> -1).toArray() instanceof int[] head && new int[20 * n + 10] instanceof int[] to && new int[20 * n + 10] instanceof int[] cap && new int[20 * n + 10] instanceof int[] cost && new int[20 * n + 10] instanceof int[] nxt && new int[1] instanceof int[] ec
                && ((IntBinaryOperator) (uv, w) -> (Integer) (uv >> 14) instanceof Integer u && (Integer) (uv & 16383) instanceof Integer v
                ? (to[ec[0]] = v) + (cap[ec[0]] = w == 0 ? 4 : 1) + (cost[ec[0]] = w == 2 ? -1 : 0) + (nxt[ec[0]] = head[u]) + (head[u] = ec[0]++)
                + (to[ec[0]] = u) + (cap[ec[0]] = 0) + (cost[ec[0]] = w == 2 ? 1 : 0) + (nxt[ec[0]] = head[v]) + (head[v] = ec[0]++) : 0) instanceof IntBinaryOperator add
                && IntStream.range(0, 7).map(i -> -1).toArray() instanceof int[] lm && IntStream.range(0, 100005).map(i -> -1).toArray() instanceof int[] lv
                && IntStream.range(0, n).allMatch(t -> (Integer) (n - 1 - t) instanceof Integer i && (Integer) a[i] instanceof Integer x
                        && add.applyAsInt(i * 16384 + n + i, 2) + add.applyAsInt(S * 16384 + i, 1) + add.applyAsInt((n + i) * 16384 + T, 1) + add.applyAsInt((2 * n + i) * 16384 + i, 0) + add.applyAsInt((3 * n + i) * 16384 + i, 0)
                        + (lm[x % 7] >= 0 ? add.applyAsInt((2 * n + i) * 16384 + 2 * n + lm[x % 7], 0) + add.applyAsInt((n + i) * 16384 + 2 * n + lm[x % 7], 0) : 0)
                        + (lv[x] >= 0 ? add.applyAsInt((3 * n + i) * 16384 + 3 * n + lv[x], 0) : 0)
                        + (lv[x + 1] >= 0 ? add.applyAsInt((n + i) * 16384 + 3 * n + lv[x + 1], 0) : 0)
                        + (lv[x - 1] >= 0 ? add.applyAsInt((n + i) * 16384 + 3 * n + lv[x - 1], 0) : 0) >= 0
                        && (lm[x % 7] = i) >= 0 && (lv[x] = i) >= 0)
                && new int[V] instanceof int[] d && new int[V] instanceof int[] h && new int[V] instanceof int[] pe && new int[V] instanceof int[] rk && new int[5] instanceof int[] s && new PriorityQueue<Long>() instanceof PriorityQueue<Long> pq
                && (rk[S] = 0) == 0 && (rk[T] = 4 * n + 5) > 0 && IntStream.range(0, n).allMatch(i -> (rk[2 * n + i] = 1 + 4 * i) > 0 && (rk[3 * n + i] = 2 + 4 * i) > 0 && (rk[i] = 3 + 4 * i) > 0 && (rk[n + i] = 4 + 4 * i) > 0)
                && IntStream.range(0, ec[0]).mapToLong(e -> ((long) rk[to[e ^ 1]] << 20) | e).sorted().mapToInt(x -> (int) (x & 1048575)).toArray() instanceof int[] oe
                && IntStream.range(0, V).allMatch(i -> (h[i] = 1000000000) > 0) && (h[S] = 0) == 0
                && IntStream.range(0, oe.length).allMatch(t -> cap[oe[t]] > 0 && h[to[oe[t] ^ 1]] < 500000000 && h[to[oe[t] ^ 1]] + cost[oe[t]] < h[to[oe[t]]] ? (h[to[oe[t]]] = h[to[oe[t] ^ 1]] + cost[oe[t]]) > -1000000000 : true)
                && IntStream.range(0, 4).allMatch(r -> IntStream.range(0, V).allMatch(i -> (d[i] = 1000000000) > 0) && (d[S] = 0) == 0 && pq.add((long) S)
                        && (IntStream.range(0, 100000000).anyMatch(z -> pq.isEmpty() || ((Long) pq.poll() instanceof Long k && (Integer) (int) (k & 1048575) instanceof Integer u && (k >> 20) == d[u] && (s[1] = head[u]) > -5
                        && (IntStream.range(0, 100000).anyMatch(zz -> s[1] < 0 || ((cap[s[1]] > 0 && d[u] + cost[s[1]] + h[u] - h[to[s[1]]] < d[to[s[1]]]
                        ? (d[to[s[1]]] = d[u] + cost[s[1]] + h[u] - h[to[s[1]]]) * 0 + (pe[to[s[1]]] = s[1]) * 0 + (pq.add(((long) d[to[s[1]]] << 20) | to[s[1]]) ? 0 : 1) : 0) < -5 || (s[1] = nxt[s[1]]) < -5)) || true) && false)) || true)
                        && d[T] < 500000000 && IntStream.range(0, V).allMatch(i -> d[i] >= 500000000 || (h[i] += d[i]) > -1000000000) && (s[4] += h[T]) < 1000000000 && (s[0] = T) == T
                        && (IntStream.range(0, V).anyMatch(z -> s[0] == S || ((cap[pe[s[0]]]-- < -100) || (cap[pe[s[0]] ^ 1]++ < -100) || (s[0] = to[pe[s[0]] ^ 1]) < -5)) || true))
                ? -s[4] : "");
    }
}
