import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && new int[n + 2] instanceof int[] hd && new int[2 * n] instanceof int[] adj && new int[n + 2] instanceof int[] pos
                && new int[n + 2] instanceof int[] col && new int[n + 2] instanceof int[] q && new int[]{1} instanceof int[] tl
                && IntStream.range(0, n - 1).map(i -> (hd[o[1 + 2 * i] + 1]++) + (hd[o[2 + 2 * i] + 1]++)).asLongStream().sum() >= 0
                && IntStream.rangeClosed(1, n).map(i -> hd[i + 1] += hd[i]).asLongStream().sum() >= 0
                && IntStream.rangeClosed(1, n).map(v -> pos[v] = hd[v]).asLongStream().sum() >= 0
                && IntStream.range(0, n - 1).map(i -> (adj[pos[o[1 + 2 * i]]++] = o[2 + 2 * i]) + (adj[pos[o[2 + 2 * i]]++] = o[1 + 2 * i])).asLongStream().sum() >= 0
                && (q[0] = 1) + (col[1] = 1) > 0
                && IntStream.range(0, n).mapToLong(qi -> IntStream.range(hd[q[qi]], hd[q[qi] + 1]).filter(e -> col[adj[e]] == 0 && (col[adj[e]] = 3 - col[q[qi]]) > 0 && (q[tl[0]++] = adj[e]) > 0).count()).sum() >= 0
                && (Long) IntStream.rangeClosed(1, n).filter(v -> col[v] == 1).count() instanceof Long c1
                ? c1 * (n - c1) - (n - 1) : "");
    }
}
