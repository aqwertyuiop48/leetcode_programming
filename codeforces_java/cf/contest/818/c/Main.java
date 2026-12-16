import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new StringTokenizer(new String(System.in.readAllBytes())) instanceof StringTokenizer tk && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer d && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer n && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer m
                && new int[d][4] instanceof int[][] s
                && IntStream.range(0, d).allMatch(i -> (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer x1 && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer y1 && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer x2 && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer y2
                        && (s[i][0] = Math.min(x1, x2)) > -1 && (s[i][1] = Math.max(x1, x2)) > -1 && (s[i][2] = Math.min(y1, y2)) > -1 && (s[i][3] = Math.max(y1, y2)) > -1)
                && IntStream.range(0, 4).mapToObj(c -> new int[Math.max(n, m) + 2]).toArray(int[][]::new) instanceof int[][] pc
                && IntStream.range(0, d).allMatch(i -> IntStream.range(0, 4).allMatch(c -> ++pc[c][s[i][c]] > 0))
                && IntStream.range(0, 4).allMatch(c -> IntStream.range(1, Math.max(n, m) + 2).allMatch(i -> (pc[c][i] += pc[c][i - 1]) >= 0))
                && IntStream.range(0, 4).map(c -> Integer.parseInt(tk.nextToken())).toArray() instanceof int[] w
                ? IntStream.range(0, d).filter(i -> pc[0][s[i][1] - 1] - (s[i][0] < s[i][1] ? 1 : 0) == w[0] && d - pc[1][s[i][0]] - (s[i][0] < s[i][1] ? 1 : 0) == w[1]
                        && pc[2][s[i][3] - 1] - (s[i][2] < s[i][3] ? 1 : 0) == w[2] && d - pc[3][s[i][2]] - (s[i][2] < s[i][3] ? 1 : 0) == w[3]).findFirst().orElse(-2) + 1 : "");
    }
}
