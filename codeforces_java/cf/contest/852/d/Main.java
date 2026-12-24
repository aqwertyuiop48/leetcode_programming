import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 2] instanceof long[] o && new long[4] instanceof long[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) + (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[(int) st[0]++] = st[3] == 1 ? -st[1] : st[1]) + (st[1] = 0) + (st[2] = 0) + (st[3] = 0)) < 0).count() >= 0
                && (Integer) (int) o[0] instanceof Integer V && (Integer) (int) o[1] instanceof Integer E && (Integer) (int) o[2] instanceof Integer N && (Integer) (int) o[3] instanceof Integer K
                && (Integer) 1000000000 instanceof Integer INF && new int[V + 2] instanceof int[] as && new int[2 * E] instanceof int[] at && new int[2 * E] instanceof int[] aw
                && IntStream.range(0, E).allMatch(e -> (as[(int) o[4 + N + 3 * e]]++) + (as[(int) o[5 + N + 3 * e]]++) >= 0)
                && IntStream.range(1, V + 2).allMatch(i -> (as[i] += as[i - 1]) >= 0) && new int[V + 2] instanceof int[] ps && IntStream.range(0, V + 2).allMatch(i -> (ps[i] = as[i]) >= 0)
                && IntStream.range(0, E).allMatch(e -> (at[ps[(int) o[4 + N + 3 * e] - 1]] = (int) o[5 + N + 3 * e] - 1) + (aw[ps[(int) o[4 + N + 3 * e] - 1]++] = (int) o[6 + N + 3 * e]) + (at[ps[(int) o[5 + N + 3 * e] - 1]] = (int) o[4 + N + 3 * e] - 1) + (aw[ps[(int) o[5 + N + 3 * e] - 1]++] = (int) o[6 + N + 3 * e]) > 0)
                && IntStream.range(0, N).map(i -> (int) o[4 + i] - 1).distinct().toArray() instanceof int[] cs && (Integer) cs.length instanceof Integer ND
                && IntStream.range(0, N).map(i -> (int) IntStream.range(0, ND).filter(j -> cs[j] == (int) o[4 + i] - 1).findFirst().getAsInt()).toArray() instanceof int[] sI
                && new int[ND * V] instanceof int[] dist && IntStream.range(0, ND * V).allMatch(i -> (dist[i] = INF) > 0)
                && IntStream.range(0, ND).allMatch(si -> (Integer) (si * V) instanceof Integer base && (dist[base + cs[si]] = 0) == 0 && new PriorityQueue<Long>() instanceof PriorityQueue<Long> pq && pq.add((long) cs[si]) && (IntStream.range(0, 2 * E + V + 5).anyMatch(z -> pq.isEmpty() || !((Long) pq.poll() instanceof Long key && (Integer) (int) (key & 1023) instanceof Integer v && (Integer) (int) (key >> 10) instanceof Integer dv
                        && (dv > dist[base + v] || IntStream.range(as[v], as[v + 1]).filter(k -> dv + aw[k] < dist[base + at[k]]).allMatch(k -> (dist[base + at[k]] = dv + aw[k]) >= 0 && pq.add(((long) (dv + aw[k]) << 10) | at[k]))))) || true))
                && Arrays.stream(dist).filter(x -> x < INF).distinct().sorted().toArray() instanceof int[] vals
                && new int[V] instanceof int[] match && new boolean[N] instanceof boolean[] vis && new int[1] instanceof int[] tv
                && new java.util.function.IntPredicate[1] instanceof java.util.function.IntPredicate[] tr
                && (tr[0] = u -> (Integer) IntStream.range(0, V).filter(v -> dist[sI[u] * V + v] <= tv[0] && match[v] < 0).findFirst().orElse(-1) instanceof Integer f
                        ? (f >= 0 ? (match[f] = u) >= 0 : IntStream.range(0, V).filter(v -> dist[sI[u] * V + v] <= tv[0] && !vis[match[v]]).anyMatch(v -> (vis[match[v]] = true) && tr[0].test(match[v]) && (match[v] = u) >= 0)) : false) != null
                && new java.util.function.IntPredicate[1] instanceof java.util.function.IntPredicate[] chk
                && (chk[0] = T -> (tv[0] = T) >= 0 && IntStream.range(0, V).allMatch(i -> (match[i] = -1) < 0)
                        && IntStream.range(0, N).filter(u -> IntStream.range(0, N).allMatch(i -> !(vis[i] = false)) && (vis[u] = true) && tr[0].test(u)).count() >= K) != null
                && new int[]{0, vals.length - 1} instanceof int[] st2
                && IntStream.range(0, 20).allMatch(z -> st2[0] >= st2[1] || ((Integer) ((st2[0] + st2[1]) / 2) instanceof Integer mid && (chk[0].test(vals[mid]) ? (st2[1] = mid) >= 0 : (st2[0] = mid + 1) >= 0)))
                ? (chk[0].test(vals[st2[0]]) ? vals[st2[0]] : -1) : "");
    }
}
