import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.print(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer m
                && IntStream.range(0, n).mapToObj(i -> sc.next()).collect(Collectors.joining()).toCharArray() instanceof char[] g
                && new int[]{4, 4} instanceof int[] dummy && new int[]{-1, 1, 0, 0} instanceof int[] dr && new int[]{0, 0, -1, 1} instanceof int[] dc
                && new int[n * m] instanceof int[] dist && IntStream.range(0, n * m).allMatch(i -> (dist[i] = -1) < 0) && new int[n * m] instanceof int[] qu && new int[4] instanceof int[] bf
                && (Integer) IntStream.range(0, n * m).filter(i -> g[i] == 'F').findFirst().getAsInt() instanceof Integer fin
                && (dist[fin] = 0) == 0 && (qu[0] = fin) >= 0 && (bf[1] = 1) > 0
                && IntStream.range(0, n * m + 1).allMatch(z -> bf[0] >= bf[1] || (Integer) qu[bf[0]++] instanceof Integer v
                        && IntStream.range(0, 4).allMatch(d -> (Integer) (v / m + dr[d]) instanceof Integer r && (Integer) (v % m + dc[d]) instanceof Integer c
                                && (r < 0 || r >= n || c < 0 || c >= m || g[r * m + c] == '*' || dist[r * m + c] >= 0 || (dist[r * m + c] = dist[v] + 1) > 0 && (qu[bf[1]++] = r * m + c) >= 0)))
                && new int[]{0, 0, 0, 0} instanceof int[] p && new int[2] instanceof int[] sw
                && (IntStream.range(0, 200000).anyMatch(z -> p[0] * m + p[1] == fin || (Integer) IntStream.range(0, 4).filter(d -> p[0] + dr[d] >= 0 && p[0] + dr[d] < n && p[1] + dc[d] >= 0 && p[1] + dc[d] < m
                        && dist[(p[0] + dr[d]) * m + p[1] + dc[d]] == dist[p[0] * m + p[1]] - 1 && dist[(p[0] + dr[d]) * m + p[1] + dc[d]] >= 0).findFirst().getAsInt() instanceof Integer d
                        && System.out.printf("%s\n", "UDLR".charAt(sw[d / 2] == 1 ? d ^ 1 : d)) != null && (Integer) (sc.nextInt() - 1) instanceof Integer nr && (Integer) (sc.nextInt() - 1) instanceof Integer nc
                        && (nr == p[0] + dr[d] && nc == p[1] + dc[d] || (sw[d / 2] ^= 1) >= 0) && (p[0] = nr) >= -1 && (p[1] = nc) >= -1 && false) || true)
                ? "" : "");
    }
}
