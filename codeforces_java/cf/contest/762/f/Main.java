import java.math.BigInteger;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc
                && (Function<Integer, List<List<Integer>>>) (sz -> new ArrayList<List<Integer>>() instanceof ArrayList<List<Integer>> g && IntStream.range(0, sz).allMatch(i -> g.add(new ArrayList<>()))
                        && IntStream.range(0, sz - 1).allMatch(i -> (Integer) (sc.nextInt() - 1) instanceof Integer u && (Integer) (sc.nextInt() - 1) instanceof Integer v && g.get(u).add(v) && g.get(v).add(u)) ? g : null) instanceof Function<Integer, List<List<Integer>>> rd
                && (BiFunction<List<List<Integer>>, Integer, int[][]>) ((g, root) -> new int[g.size()] instanceof int[] ord && new int[g.size()] instanceof int[] par && new int[]{1} instanceof int[] c && (par[root] = -1) < 0 && (ord[0] = root) >= 0
                        && IntStream.range(0, g.size()).allMatch(i -> g.get(ord[i]).stream().allMatch(v -> v - par[ord[i]] == 0 || (par[v] = ord[i]) + (ord[c[0]++] = v) > -9)) ? new int[][]{ord, par} : null) instanceof BiFunction<List<List<Integer>>, Integer, int[][]> bfs
                && (BiFunction<List<List<Integer>>, Integer, String[]>) ((T, t0) -> bfs.apply(T, t0) instanceof int[][] tc && new String[T.size()] instanceof String[] cs
                        && IntStream.iterate(T.size() - 1, i -> i >= 0, i -> i - 1).allMatch(i -> (cs[tc[0][i]] = "(" + T.get(tc[0][i]).stream().filter(w -> w - tc[1][tc[0][i]] != 0).map(w -> cs[w]).sorted().collect(Collectors.joining()) + ")") != null) ? cs : null) instanceof BiFunction<List<List<Integer>>, Integer, String[]> canon
                && (BiFunction<List<List<Integer>>, List<List<Integer>>, Long>) ((S, T) -> bfs.apply(S, 0) instanceof int[][] so && (Integer) S.size() instanceof Integer ns && (Integer) T.size() instanceof Integer nt
                        && IntStream.range(0, ns).mapToObj(v -> S.get(v).stream().filter(w -> w - so[1][v] != 0).mapToInt(w -> w).toArray()).toArray(int[][]::new) instanceof int[][] sch
                        ? IntStream.range(0, nt).boxed().collect(Collectors.groupingBy(t0 -> canon.apply(T, t0)[t0])).values().stream().mapToLong(grp -> (Integer) grp.get(0) instanceof Integer t && bfs.apply(T, t) instanceof int[][] to && canon.apply(T, t) instanceof String[] cs
                            && IntStream.range(0, nt).mapToObj(u -> T.get(u).stream().filter(w -> w - to[1][u] != 0).collect(Collectors.groupingBy(w -> cs[w])).values().stream().map(l -> new int[]{l.get(0), l.size()}).toArray(int[][]::new)).toArray(int[][][]::new) instanceof int[][][] cl
                            && IntStream.range(0, nt).mapToObj(u -> IntStream.rangeClosed(0, cl[u].length).map(c -> IntStream.range(0, c).map(q -> cl[u][q][1] + 1).reduce(1, (a, b) -> a * b)).toArray()).toArray(int[][]::new) instanceof int[][] rad
                            && IntStream.range(0, nt).mapToLong(u -> Arrays.stream(cl[u]).mapToLong(x -> LongStream.rangeClosed(1, x[1]).reduce(1L, (a, b) -> a * b)).reduce(1L, (a, b) -> a * b % 1000000007L)).toArray() instanceof long[] mul
                            && new long[ns][nt] instanceof long[][] f
                            && IntStream.iterate(ns - 1, i -> i >= 0, i -> i - 1).allMatch(i -> (Integer) so[0][i] instanceof Integer v && sch[v] instanceof int[] vch
                                && IntStream.range(0, nt).allMatch(u -> (Integer) cl[u].length instanceof Integer C && (Integer) rad[u][C] instanceof Integer NS && new long[NS] instanceof long[] dp && (dp[0] = 1) > 0
                                    && Arrays.stream(vch).allMatch(cc -> IntStream.range(0, C).mapToLong(q -> f[cc][cl[u][q][0]]).toArray() instanceof long[] fv && Arrays.stream(fv).anyMatch(x -> x != 0)
                                        ? IntStream.iterate(NS * C - 1, z -> z >= 0, z -> z - 1).allMatch(z -> dp[z / C] == 0 || fv[z % C] == 0 || z / C / rad[u][z % C] % (cl[u][z % C][1] + 1) == cl[u][z % C][1]
                                            || (dp[z / C + rad[u][z % C]] = (dp[z / C + rad[u][z % C]] + dp[z / C] * fv[z % C]) % 1000000007L) >= 0) : true)
                                    && (f[v][u] = dp[NS - 1] * mul[u] % 1000000007L) >= 0))
                            ? IntStream.range(0, ns).mapToLong(v -> f[v][t]).sum() % 1000000007L * grp.size() % 1000000007L : 0L).sum() % 1000000007L : 0L) instanceof BiFunction<List<List<Integer>>, List<List<Integer>>, Long> E
                && rd.apply(sc.nextInt()) instanceof List<List<Integer>> S && rd.apply(sc.nextInt()) instanceof List<List<Integer>> T
                ? E.apply(S, T) * BigInteger.valueOf(E.apply(T, T)).modInverse(BigInteger.valueOf(1000000007L)).longValue() % 1000000007L : "");
    }
}
