import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer k
                && new int[n + 1] instanceof int[] hd && new int[2 * n] instanceof int[] nx && new int[2 * n] instanceof int[] to
                && IntStream.rangeClosed(0, n).allMatch(i -> (hd[i] = -1) < 0)
                && IntStream.range(0, 2 * (n - 1)).allMatch(e -> (to[e] = o[2 + (e ^ 1)]) >= 0 && (nx[e] = hd[o[2 + e]]) > -2 && (hd[o[2 + e]] = e) >= 0)
                && new int[n + 1] instanceof int[] cnt && new int[n + 1] instanceof int[] par && new int[n] instanceof int[] ord && new int[]{1} instanceof int[] sz
                && IntStream.range(0, 2 * k).allMatch(i -> ++cnt[o[2 * n + i]] > 0)
                && (ord[0] = 1) > 0
                && IntStream.range(0, n).allMatch(i -> Stream.iterate(hd[ord[i]], e -> e >= 0, e -> nx[e]).allMatch(e -> to[e] == par[ord[i]] || (par[to[e]] = ord[i]) + (ord[sz[0]++] = to[e]) > 0))
                && IntStream.iterate(n - 1, i -> i > 0, i -> i - 1).allMatch(i -> (cnt[par[ord[i]]] += cnt[ord[i]]) >= 0)
                && (Integer) IntStream.iterate(n - 1, i -> i >= 0, i -> i - 1).map(i -> ord[i]).filter(v -> cnt[v] >= k).findFirst().getAsInt() instanceof Integer c
                && new boolean[n + 1] instanceof boolean[] vis && new ArrayDeque<Integer>() instanceof ArrayDeque<Integer> stk && stk.add(c) && (vis[c] = true)
                && new int[2 * k] instanceof int[] tm && new int[1] instanceof int[] tc
                && new boolean[n + 1] instanceof boolean[] isT && IntStream.range(0, 2 * k).allMatch(i -> isT[o[2 * n + i]] = true)
                && Stream.generate(stk::pollLast).takeWhile(Objects::nonNull).allMatch(v -> (isT[v] ? (tm[tc[0]++] = v) : 0) >= 0
                        && Stream.iterate(hd[v], e -> e >= 0, e -> nx[e]).allMatch(e -> vis[to[e]] || (vis[to[e]] = true) && stk.add(to[e])))
                ? "1\n" + c + "\n" + IntStream.range(0, k).mapToObj(i -> tm[i] + " " + tm[i + k] + " " + c).collect(Collectors.joining("\n")) : "");
    }
}
