import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer m && (Integer) sc.nextInt() instanceof Integer k
                && IntStream.range(0, n).mapToObj(i -> sc.next()).toArray(String[]::new) instanceof String[] g && (Integer) IntStream.range(0, n * m).filter(z -> g[z / m].charAt(z % m) == 'X').findFirst().getAsInt() instanceof Integer s
                && new int[n * m] instanceof int[] d && IntStream.of(0).peek(z -> Arrays.fill(d, -1)).sum() == 0 && (d[s] = 0) == 0 && new int[n * m] instanceof int[] qu && new int[]{0, 1} instanceof int[] qp && (qu[0] = s) >= 0
                && new int[]{1, 0, 0, -1} instanceof int[] dr && new int[]{0, -1, 1, 0} instanceof int[] dc
                && IntStream.range(0, n * m).allMatch(i -> i >= qp[1] || IntStream.range(0, 4).allMatch(t -> (Integer) (qu[i] / m + dr[t]) instanceof Integer r && (Integer) (qu[i] % m + dc[t]) instanceof Integer c
                        && (r < 0 || r >= n || c < 0 || c >= m || g[r].charAt(c) == '*' || d[r * m + c] >= 0 || (d[r * m + c] = d[qu[i]] + 1) > 0 && (qu[qp[1]++] = r * m + c) >= 0)))
                && k % 2 == 0 && new int[]{s} instanceof int[] cur && new StringBuilder() instanceof StringBuilder sb
                && IntStream.range(0, k).allMatch(step -> IntStream.range(0, 4).filter(t -> (Integer) (cur[0] / m + dr[t]) instanceof Integer r && (Integer) (cur[0] % m + dc[t]) instanceof Integer c
                        && r >= 0 && r < n && c >= 0 && c < m && g[r].charAt(c) != '*' && d[r * m + c] <= k - step - 1).findFirst() instanceof OptionalInt ot && ot.isPresent()
                        && sb.append("DLRU".charAt(ot.getAsInt())) != null && (cur[0] += dr[ot.getAsInt()] * m + dc[ot.getAsInt()]) >= 0)
                ? sb : "IMPOSSIBLE");
    }
}
