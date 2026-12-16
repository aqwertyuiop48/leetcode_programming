import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m
                && new int[n + 1] instanceof int[] vo && new int[]{2} instanceof int[] pp
                && IntStream.range(0, n).allMatch(v -> (vo[v] = pp[0]) > 0 && (pp[0] += o[pp[0]] + 1) > 0) && (vo[n] = pp[0]) > 0
                && (Integer) IntStream.range(0, n).map(v -> o[vo[v]]).max().getAsInt() instanceof Integer mx && (Integer) Math.max(1, mx) instanceof Integer c
                && new int[n + 2] instanceof int[] deg && new int[n + 2] instanceof int[] ad
                && IntStream.range(0, n - 1).allMatch(e -> ++deg[o[pp[0] + 2 * e] - 1] > 0 && ++deg[o[pp[0] + 2 * e + 1] - 1] > 0)
                && IntStream.range(0, n).allMatch(v -> (ad[v + 1] = ad[v] + deg[v]) >= 0)
                && new int[2 * n + 2] instanceof int[] to && new int[n + 1] instanceof int[] fill
                && IntStream.range(0, n - 1).allMatch(e -> (Integer) (o[pp[0] + 2 * e] - 1) instanceof Integer a && (Integer) (o[pp[0] + 2 * e + 1] - 1) instanceof Integer b
                        && (to[ad[a] + fill[a]++] = b) >= 0 && (to[ad[b] + fill[b]++] = a) >= 0)
                && new int[n] instanceof int[] qu && new boolean[n] instanceof boolean[] vis && new int[m + 1] instanceof int[] col && new int[c + 3] instanceof int[] mk
                && new int[]{1, 0} instanceof int[] qs && (vis[0] = true)
                && IntStream.range(0, n).allMatch(h -> (Integer) qu[h] instanceof Integer v && (Integer) (v + 1) instanceof Integer stamp
                        && IntStream.range(0, o[vo[v]]).allMatch(i -> col[o[vo[v] + 1 + i]] == 0 || (mk[col[o[vo[v] + 1 + i]]] = stamp) > 0)
                        && (qs[1] = 1) == 1
                        && IntStream.range(0, o[vo[v]]).allMatch(i -> (Integer) o[vo[v] + 1 + i] instanceof Integer t
                                && (col[t] != 0 || IntStream.range(0, c + 2).anyMatch(z -> mk[qs[1]] != stamp || ++qs[1] < 0) | (col[t] = qs[1]++) > 0))
                        && IntStream.range(ad[v], ad[v + 1]).allMatch(e -> vis[to[e]] || (vis[to[e]] = true) && (qu[qs[0]++] = to[e]) >= 0))
                ? c + "\n" + IntStream.rangeClosed(1, m).mapToObj(t -> "" + Math.max(1, col[t])).collect(Collectors.joining(" ")) + "\n" : "");
    }
}
