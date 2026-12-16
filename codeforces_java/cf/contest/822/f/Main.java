import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n
                && new int[n + 2] instanceof int[] st
                && IntStream.range(0, n - 1).allMatch(i -> ++st[o[1 + 2 * i] + 1] > 0 && ++st[o[2 + 2 * i] + 1] > 0)
                && IntStream.rangeClosed(1, n).allMatch(v -> (st[v + 1] += st[v]) >= 0)
                && new int[n + 2] instanceof int[] pt && IntStream.rangeClosed(0, n + 1).allMatch(v -> (pt[v] = st[v]) >= 0)
                && new int[2 * n] instanceof int[] adj && new int[2 * n] instanceof int[] aei
                && IntStream.range(0, n - 1).allMatch(i -> (adj[pt[o[1 + 2 * i]]] = o[2 + 2 * i]) > 0 && (aei[pt[o[1 + 2 * i]]++] = i) >= 0
                        && (adj[pt[o[2 + 2 * i]]] = o[1 + 2 * i]) > 0 && (aei[pt[o[2 + 2 * i]]++] = i) >= 0)
                && new int[n + 1] instanceof int[] par && new int[n + 1] instanceof int[] qu && new double[n + 1] instanceof double[] tv && new String[n] instanceof String[] lines
                && ((java.util.function.DoubleFunction<String>) (x -> (Long) Math.round(x * 1e9) instanceof Long q ? (q / 1000000000) + "." + String.valueOf(1000000000 + q % 1000000000).substring(1) : "")) instanceof java.util.function.DoubleFunction<String> fmt
                && (qu[0] = 1) > 0 && new int[]{1} instanceof int[] qc
                && IntStream.range(0, n).allMatch(z -> (Integer) qu[z] instanceof Integer v && (Integer) (st[v + 1] - st[v]) instanceof Integer d && new int[]{v == 1 ? 0 : 1} instanceof int[] cnt
                        && IntStream.range(st[v], st[v + 1]).allMatch(e -> adj[e] == par[v]
                                || (Double) ((tv[v] + cnt[0]++ * 2.0 / d) % 2.0) instanceof Double T && (par[adj[e]] = v) > 0 && (tv[adj[e]] = (T + 1) % 2.0) >= 0 && (qu[qc[0]++] = adj[e]) > 0
                                        && (lines[aei[e]] = T <= 1 ? "1 " + (aei[e] + 1) + " " + adj[e] + " " + v + " " + fmt.apply(1 - T)
                                                : "1 " + (aei[e] + 1) + " " + v + " " + adj[e] + " " + fmt.apply(2 - T)) != null))
                ? (n - 1) + "\n" + IntStream.range(0, n - 1).mapToObj(i -> lines[i] + "\n").collect(Collectors.joining()) : "");
    }
}
