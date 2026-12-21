
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && new String(raw).trim().split("\\s+") instanceof String[] tk
                && IntStream.rangeClosed(1, n).mapToObj(i -> tk[i].split("-")).toArray(String[][]::new) instanceof String[][] pr
                && LongStream.rangeClosed(0, n).map(x -> (x + 1) * 0x9E3779B97F4A7C15L).map(z -> (z ^ (z >>> 30)) * 0xBF58476D1CE4E5B9L).map(z -> (z ^ (z >>> 27)) * 0x94D049BB133111EBL).map(z -> z ^ (z >>> 31)).toArray() instanceof long[] ks
                && (Long) LongStream.rangeClosed(1, n).map(i -> ks[(int) i]).sum() instanceof Long total
                && new int[n + 1][n + 1] instanceof int[][] bl && new long[n + 1][] instanceof long[][] lh
                && IntStream.rangeClosed(1, n).allMatch(u -> (lh[u] = new long[pr[u - 1].length]) != null
                        && IntStream.range(0, pr[u - 1].length).allMatch(j -> (lh[u][j] = Arrays.stream(pr[u - 1][j].split(":")[1].split(",")).mapToInt(Integer::parseInt).mapToLong(id -> (bl[u][id] = j + 1) > 0 ? ks[id] : 0).sum()) != 0 || true))
                && new HashMap<Long, List<Integer>>() instanceof HashMap<Long, List<Integer>> mp
                && IntStream.rangeClosed(1, n).allMatch(v -> IntStream.range(0, lh[v].length).allMatch(j -> mp.computeIfAbsent(lh[v][j], kk -> new ArrayList<>()).add(v * 1024 + j)))
                && new ArrayList<int[]>() instanceof ArrayList<int[]> ed
                && IntStream.rangeClosed(1, n).allMatch(u -> IntStream.range(0, lh[u].length).allMatch(j -> mp.getOrDefault(total - lh[u][j], List.of()).stream()
                        .filter(c -> u < c / 1024 && bl[u][c / 1024] == j + 1 && bl[c / 1024][u] == c % 1024 + 1).allMatch(c -> ed.add(new int[]{u, c / 1024}))))
                && ed.size() == n - 1
                && new int[n + 1] instanceof int[] first && new int[2 * n + 2] instanceof int[] nxt && new int[2 * n + 2] instanceof int[] to && new int[n + 1] instanceof int[] deg
                && new int[n + 1] instanceof int[] par && new int[n + 1] instanceof int[] qu && new boolean[n + 1] instanceof boolean[] vis && new int[4] instanceof int[] h
                && IntStream.range(0, n + 1).allMatch(i -> (first[i] = -1) < 0)
                && ed.stream().allMatch(e -> (to[h[0]] = e[1]) > 0 && (nxt[h[0]] = first[e[0]]) > -5 && (first[e[0]] = h[0]++) >= 0 && ++deg[e[0]] > 0
                        && (to[h[0]] = e[0]) > 0 && (nxt[h[0]] = first[e[1]]) > -5 && (first[e[1]] = h[0]++) >= 0 && ++deg[e[1]] > 0)
                && (qu[0] = 1) > 0 && (vis[1] = true) && (h[1] = 1) > 0
                && (IntStream.range(0, n).anyMatch(z -> z >= h[1] || ((h[2] = qu[z]) > 0 && IntStream.range(0, deg[h[2]]).allMatch(t -> (h[3] = t == 0 ? first[h[2]] : nxt[h[3]]) >= 0 && (vis[to[h[3]]] || ((vis[to[h[3]]] = true) && (par[to[h[3]]] = h[2]) > 0 && (qu[h[1]++] = to[h[3]]) > 0 || true))) && false)) || true)
                && h[1] == n
                && new long[n + 1] instanceof long[] sh && new long[n + 1][] instanceof long[][] dh
                && IntStream.rangeClosed(1, n).allMatch(i -> (sh[i] = ks[i]) != 0 && (dh[i] = new long[deg[i]]) != null)
                && IntStream.range(1, n).map(z -> n - z).allMatch(z -> (sh[par[qu[z]]] += sh[qu[z]]) != 0 || true)
                && new int[n + 1] instanceof int[] dc
                && IntStream.range(1, n).allMatch(z -> (dh[par[qu[z]]][dc[par[qu[z]]]++] = sh[qu[z]]) != 0 | (dh[qu[z]][dc[qu[z]]++] = total - sh[qu[z]]) != 0 || true)
                && IntStream.rangeClosed(1, n).allMatch(i -> lh[i].length == deg[i] && Arrays.equals(Arrays.stream(lh[i]).sorted().toArray(), Arrays.stream(dh[i]).sorted().toArray()))
                ? (n - 1) + "\n" + ed.stream().map(e -> e[0] + " " + e[1]).collect(Collectors.joining("\n")) : "-1");
    }
}
