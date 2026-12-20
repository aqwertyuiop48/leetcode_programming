import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && sc.next() instanceof String s
                && IntStream.range(0, n).filter(i -> s.charAt(i) == 'V').toArray() instanceof int[] V && IntStream.range(0, n).filter(i -> s.charAt(i) == 'K').toArray() instanceof int[] K && IntStream.range(0, n).filter(i -> s.charAt(i) != 'V' && s.charAt(i) != 'K').toArray() instanceof int[] X
                && IntStream.rangeClosed(0, n).map(p -> (int) Arrays.stream(V).filter(q -> q < p).count()).toArray() instanceof int[] cv && IntStream.rangeClosed(0, n).map(p -> (int) Arrays.stream(K).filter(q -> q < p).count()).toArray() instanceof int[] ck
                && IntStream.rangeClosed(0, n).map(p -> (int) Arrays.stream(X).filter(q -> q < p).count()).toArray() instanceof int[] cx
                && (Integer) V.length instanceof Integer a && (Integer) K.length instanceof Integer b && (Integer) X.length instanceof Integer c
                && new int[a + 1][b + 1][c + 1][2] instanceof int[][][][] dp && IntStream.range(0, (a + 1) * (b + 1) * (c + 1) * 2).allMatch(z -> (dp[z / 2 / (c + 1) / (b + 1)][z / 2 / (c + 1) % (b + 1)][z / 2 % (c + 1)][z % 2] = 1 << 29) > 0) && (dp[0][0][0][0] = 0) == 0
                && IntStream.range(0, (a + 1) * (b + 1) * (c + 1) * 2).allMatch(z -> (Integer) (z / 2 / (c + 1) / (b + 1)) instanceof Integer i && (Integer) (z / 2 / (c + 1) % (b + 1)) instanceof Integer j && (Integer) (z / 2 % (c + 1)) instanceof Integer l && (Integer) (z % 2) instanceof Integer f
                        && (Integer) dp[i][j][l][f] instanceof Integer cur && (cur >= 1 << 29
                            || (i - a == 0 || (dp[i + 1][j][l][1] = Math.min(dp[i + 1][j][l][1], cur + Math.max(0, ck[V[i]] - j) + Math.max(0, cx[V[i]] - l))) >= 0)
                            && (j - b == 0 || f == 1 || (dp[i][j + 1][l][0] = Math.min(dp[i][j + 1][l][0], cur + Math.max(0, cv[K[j]] - i) + Math.max(0, cx[K[j]] - l))) >= 0)
                            && (l - c == 0 || (dp[i][j][l + 1][0] = Math.min(dp[i][j][l + 1][0], cur + Math.max(0, cv[X[l]] - i) + Math.max(0, ck[X[l]] - j))) >= 0)))
                ? Math.min(dp[a][b][c][0], dp[a][b][c][1]) : "");
    }
}
