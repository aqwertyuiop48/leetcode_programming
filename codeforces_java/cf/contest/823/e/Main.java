import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer k && (Long) 1000000007L instanceof Long M
                && (Integer) (k + 4) instanceof Integer W && new long[(k + 1) * W] instanceof long[] dp && (dp[0] = 1) == 1 && new long[W] instanceof long[] tmp
                && IntStream.rangeClosed(1, k).allMatch(i -> IntStream.rangeClosed(0, k - i + 2).allMatch(j -> (tmp[j] = IntStream.rangeClosed(0, j).mapToLong(a -> dp[(i - 1) * W + a] * dp[(i - 1) * W + j - a] % M).reduce(0, (x, y) -> (x + y) % M)) >= 0)
                        && IntStream.rangeClosed(0, k - i + 1).allMatch(j -> (dp[i * W + j] = (tmp[j] + (j >= 1 ? tmp[j - 1] : 0) + tmp[j] * 2 * j % M + tmp[j + 1] * (j + 1) % M * j) % M) >= 0))
                ? dp[k * W + 1] : "");
    }
}
