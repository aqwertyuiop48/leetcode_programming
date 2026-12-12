import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && sc.next() instanceof String s
                && new long[n + 1][26] instanceof long[][] dp && new long[n + 1] instanceof long[] tot && (tot[0] = 1) > 0
                && s.chars().map(c -> c - 97).allMatch(c -> IntStream.iterate(n, k -> k >= 1, k -> k - 1).allMatch(k -> (Long) ((tot[k - 1] - (k == 1 ? 0 : dp[k - 1][c]) + 1000000007L) % 1000000007L) instanceof Long nv
                        && (tot[k] = (tot[k] - dp[k][c] + nv + 1000000007L) % 1000000007L) >= 0 && (dp[k][c] = nv) >= 0))
                && new long[n + 1][] instanceof long[][] C && IntStream.rangeClosed(0, n).allMatch(i -> (C[i] = new long[i + 1]) != null && IntStream.rangeClosed(0, i).allMatch(j -> (C[i][j] = j == 0 || j == i ? 1 : (C[i - 1][j - 1] + C[i - 1][j]) % 1000000007L) >= 0))
                ? IntStream.rangeClosed(1, n).mapToLong(k -> tot[k] * C[n - 1][k - 1] % 1000000007L).sum() % 1000000007L : "");
    }
}
