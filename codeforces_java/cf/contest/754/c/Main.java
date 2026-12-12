import java.io.*;
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new BufferedReader(new InputStreamReader(System.in)).lines().toList() instanceof List<String> L && new int[]{1} instanceof int[] p
                ? IntStream.range(0, Integer.parseInt(L.get(0).trim())).mapToObj(tc -> (Integer) Integer.parseInt(L.get(p[0]++).trim()) instanceof Integer n && L.get(p[0]++).trim().split("\\s+") instanceof String[] us
                        && (Integer) Integer.parseInt(L.get(p[0]++).trim()) instanceof Integer m && L.subList(p[0], p[0] += m) instanceof List<String> ms
                        && ms.stream().map(s -> new HashSet<>(Arrays.asList(s.substring(s.indexOf(':') + 1).split("[^A-Za-z0-9]+"))) instanceof HashSet<String> w && s.substring(0, s.indexOf(':')) instanceof String who
                            ? IntStream.range(0, n).mapToObj(u -> who.equals("?") ? !w.contains(us[u]) : who.equals(us[u])).toArray(Boolean[]::new) : null).toArray(Boolean[][]::new) instanceof Boolean[][] ok
                        && new boolean[m][n] instanceof boolean[][] dp
                        && IntStream.range(0, m).allMatch(i -> (Integer) (i == 0 ? 0 : (int) IntStream.range(0, n).filter(v -> dp[i - 1][v]).count()) instanceof Integer cnt
                            && IntStream.range(0, n).allMatch(u -> (dp[i][u] = ok[i][u] && (i == 0 || cnt >= 2 || cnt == 1 && !dp[i - 1][u])) || true))
                        && new int[m + 1] instanceof int[] res && (res[m] = -1) < 0
                        && IntStream.iterate(m - 1, i -> i >= 0, i -> i - 1).allMatch(i -> (res[i] = IntStream.range(0, n).filter(v -> dp[i][v] && v != res[i + 1]).findFirst().orElse(-1)) >= 0)
                        ? IntStream.range(0, m).mapToObj(i -> us[res[i]] + ms.get(i).substring(ms.get(i).indexOf(':'))).collect(Collectors.joining("\n")) : "Impossible").collect(Collectors.joining("\n")) : "");
    }
}
