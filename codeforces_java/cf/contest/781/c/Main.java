import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && (Integer) o[2] instanceof Integer k
                && new int[n + 1] instanceof int[] hd && new int[2 * m + 1] instanceof int[] nx && new int[2 * m + 1] instanceof int[] to
                && IntStream.range(0, 2 * m).allMatch(e -> (to[e + 1] = o[4 + 2 * (e / 2) - e % 2]) + (nx[e + 1] = hd[o[3 + 2 * (e / 2) + e % 2]]) + (hd[o[3 + 2 * (e / 2) + e % 2]] = e + 1) > 0)
                && new boolean[n + 1] instanceof boolean[] vis && new int[n + 1] instanceof int[] stk && new int[2 * n] instanceof int[] tour && new int[]{1, 1} instanceof int[] sp
                && (stk[0] = 1) > 0 && (tour[0] = 1) > 0 && (vis[1] = true)
                && IntStream.iterate(0, z -> sp[0] > 0, z -> z).allMatch(z -> (Integer) stk[sp[0] - 1] instanceof Integer u
                        && IntStream.iterate(0, y -> hd[u] != 0 && vis[to[hd[u]]], y -> y).allMatch(y -> (hd[u] = nx[hd[u]]) >= 0)
                        && (hd[u] != 0 ? (vis[to[hd[u]]] = true) && (stk[sp[0]++] = tour[sp[1]++] = to[hd[u]]) > 0 : --sp[0] == 0 || (tour[sp[1]++] = stk[sp[0] - 1]) > 0))
                && (Integer) ((2 * n + k - 1) / k) instanceof Integer len
                ? IntStream.range(0, k).mapToObj(i -> i * len >= sp[1] ? "1 1" : (Math.min(sp[1], (i + 1) * len) - i * len) + " " + Arrays.stream(tour, i * len, Math.min(sp[1], (i + 1) * len)).mapToObj(String::valueOf).collect(Collectors.joining(" "))).collect(Collectors.joining("\n")) : "");
    }
}
