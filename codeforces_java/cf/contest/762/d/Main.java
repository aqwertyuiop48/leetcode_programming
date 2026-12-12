import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && new long[3][n] instanceof long[][] a
                && IntStream.range(0, 3 * n).allMatch(z -> (a[z / n][z % n] = sc.nextLong()) > Long.MIN_VALUE) && new long[n + 1][3] instanceof long[][] dp
                && IntStream.rangeClosed(0, n).allMatch(i -> (dp[i][0] = dp[i][1] = dp[i][2] = Long.MIN_VALUE / 4) < 0) && (dp[0][0] = 0) == 0
                && IntStream.range(0, n).allMatch(i -> IntStream.range(0, 9).allMatch(z -> (dp[i + 1][z % 3] = Math.max(dp[i + 1][z % 3], dp[i][z / 3] + IntStream.rangeClosed(Math.min(z / 3, z % 3), Math.max(z / 3, z % 3)).mapToLong(r -> a[r][i]).sum())) > Long.MIN_VALUE)
                        && (i + 2 > n || (Long) (a[0][i] + a[1][i] + a[2][i] + a[0][i + 1] + a[1][i + 1] + a[2][i + 1]) instanceof Long s && (dp[i + 2][2] = Math.max(dp[i + 2][2], dp[i][0] + s)) > Long.MIN_VALUE && (dp[i + 2][0] = Math.max(dp[i + 2][0], dp[i][2] + s)) > Long.MIN_VALUE))
                ? dp[n][2] : "");
    }
}
