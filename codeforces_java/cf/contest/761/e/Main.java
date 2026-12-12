import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && new ArrayList<List<Integer>>() instanceof ArrayList<List<Integer>> g
                && IntStream.rangeClosed(0, n).allMatch(i -> g.add(new ArrayList<>()))
                && IntStream.range(0, n - 1).allMatch(i -> (Integer) sc.nextInt() instanceof Integer u && (Integer) sc.nextInt() instanceof Integer v && g.get(u).add(v) && g.get(v).add(u))
                && g.stream().allMatch(x -> x.size() <= 4) && new long[n + 1][2] instanceof long[][] xy && new int[n + 1] instanceof int[] par && new int[n + 1] instanceof int[] pd && new int[n + 1] instanceof int[] dep
                && new int[n] instanceof int[] ord && new int[]{1} instanceof int[] sz && (ord[0] = 1) > 0 && (pd[1] = -1) < 0
                && IntStream.range(0, n).allMatch(i -> (Integer) ord[i] instanceof Integer u && new int[]{0} instanceof int[] dir
                        && g.get(u).stream().filter(v -> v - par[u] != 0).allMatch(v -> Stream.iterate(0, z -> dir[0] == (pd[u] ^ 2), z -> dir[0]++).count() >= 0 && (par[v] = u) > 0 && (pd[v] = dir[0]) >= 0
                            && (xy[v][0] = xy[u][0] + new int[]{1, 0, -1, 0}[dir[0]] * (1L << (30 - dep[u]))) != 0.5 && (xy[v][1] = xy[u][1] + new int[]{0, 1, 0, -1}[dir[0]] * (1L << (30 - dep[u]))) != 0.5
                            && (dep[v] = dep[u] + 1) > 0 && (ord[sz[0]++] = v) > 0 && dir[0]++ >= 0))
                ? "YES\n" + IntStream.rangeClosed(1, n).mapToObj(i -> xy[i][0] + " " + xy[i][1]).collect(Collectors.joining("\n")) : "NO");
    }
}
