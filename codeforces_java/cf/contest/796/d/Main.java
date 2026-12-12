import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer k
                && new int[n + 1] instanceof int[] hd && new int[2 * n] instanceof int[] nx && new int[2 * n] instanceof int[] to
                && IntStream.of(0).peek(z -> Arrays.fill(hd, -1)).sum() == 0
                && IntStream.range(0, 2 * (n - 1)).allMatch(e -> (Integer) o[3 + k + 2 * (e / 2) + e % 2] instanceof Integer u && (Integer) o[4 + k - e % 2 + 2 * (e / 2)] instanceof Integer v
                        && (to[e] = v) > 0 && (nx[e] = hd[u]) >= -1 && (hd[u] = e) >= 0)
                && new boolean[n + 1] instanceof boolean[] vis && new boolean[n] instanceof boolean[] used && new int[n] instanceof int[] qu && new int[]{0, 0} instanceof int[] qp
                && IntStream.range(0, k).filter(i -> !vis[o[3 + i]]).allMatch(i -> (vis[o[3 + i]] = true) && (qu[qp[1]++] = o[3 + i]) >= 0)
                && IntStream.iterate(0, z -> qp[0] < qp[1], z -> z).allMatch(z -> (Integer) qu[qp[0]++] instanceof Integer u
                        && IntStream.iterate(hd[u], e -> e != -1, e -> nx[e]).filter(e -> !vis[to[e]]).allMatch(e -> (vis[to[e]] = true) && (used[e / 2] = true) && (qu[qp[1]++] = to[e]) >= 0))
                ? IntStream.range(0, n - 1).filter(e -> !used[e]).count() + "\n"
                        + IntStream.range(0, n - 1).filter(e -> !used[e]).mapToObj(e -> String.valueOf(e + 1)).collect(Collectors.joining(" ")) + "\n" : "");
    }
}
