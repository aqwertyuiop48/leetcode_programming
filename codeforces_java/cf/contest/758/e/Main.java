import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && new int[n + 1] instanceof int[] hd && new int[n] instanceof int[] nx
                && IntStream.rangeClosed(0, n).allMatch(i -> (hd[i] = -1) < 0) && IntStream.range(0, n - 1).allMatch(e -> (nx[e] = hd[o[1 + 4 * e]]) > -2 && (hd[o[1 + 4 * e]] = e) >= 0)
                && new int[n] instanceof int[] ord && new int[]{1} instanceof int[] sz && (ord[0] = 1) > 0
                && IntStream.range(0, n).allMatch(i -> Stream.iterate(hd[ord[i]], e -> e >= 0, e -> nx[e]).allMatch(e -> (ord[sz[0]++] = o[2 + 4 * e]) > 0))
                && new long[n + 1] instanceof long[] mn && new long[n + 1] instanceof long[] cap && new long[n] instanceof long[] d && new boolean[1] instanceof boolean[] bad
                && IntStream.iterate(n - 1, i -> i >= 0, i -> i - 1).allMatch(i -> Stream.iterate(hd[ord[i]], e -> e >= 0, e -> nx[e]).allMatch(e -> (Integer) o[2 + 4 * e] instanceof Integer v && (Long) (long) o[3 + 4 * e] instanceof Long w && (Long) (long) o[4 + 4 * e] instanceof Long p
                        && (p >= mn[v] || (bad[0] = true)) && (d[e] = Math.min(w - 1, p - mn[v])) > -1e18 && (mn[ord[i]] += mn[v] + w - d[e]) > -1e18 && (cap[ord[i]] += d[e] + Math.max(0, Math.min(cap[v], p - mn[v]))) > -1e18))
                && !bad[0] && new long[n + 1] instanceof long[] bud && (bud[1] = Long.MAX_VALUE / 4) > 0 && new long[n] instanceof long[] add
                && IntStream.range(0, n).allMatch(i -> Stream.iterate(hd[ord[i]], e -> e >= 0, e -> nx[e]).allMatch(e -> (Integer) o[2 + 4 * e] instanceof Integer v
                        && (add[e] = Math.min(bud[ord[i]], d[e])) >= 0 && (bud[ord[i]] -= add[e]) >= 0
                        && (bud[v] = Math.max(0, Math.min(bud[ord[i]], Math.min(cap[v], o[4 + 4 * e] - d[e] + add[e] - mn[v])))) >= 0 && (bud[ord[i]] -= bud[v]) >= 0))
                ? n + "\n" + IntStream.range(0, n - 1).mapToObj(e -> o[1 + 4 * e] + " " + o[2 + 4 * e] + " " + (o[3 + 4 * e] - d[e] + add[e]) + " " + (o[4 + 4 * e] - d[e] + add[e])).collect(Collectors.joining("\n")) : "-1");
    }
}
