import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n
                && new double[2 * n + 2] instanceof double[] x && new double[2 * n + 2] instanceof double[] y
                && IntStream.range(0, n).allMatch(i -> (x[i] = x[n + i] = sc.nextInt()) >= -1e18 && (y[i] = y[n + i] = sc.nextInt()) >= -1e18)
                && new double[4 * n] instanceof double[] dp
                && IntStream.range(1, n).allMatch(len -> (Integer) ((len & 1) * 2 * n) instanceof Integer cb && (Integer) (((len - 1) & 1) * 2 * n) instanceof Integer ob
                        && IntStream.range(0, n).map(l -> (dp[cb + l] = Math.max(
                                dp[ob + (l + 1) % n] + Math.sqrt((x[l] - x[l + 1]) * (x[l] - x[l + 1]) + (y[l] - y[l + 1]) * (y[l] - y[l + 1])),
                                dp[ob + n + (l + 1) % n] + Math.sqrt((x[l] - x[l + len]) * (x[l] - x[l + len]) + (y[l] - y[l + len]) * (y[l] - y[l + len])))) >= 0
                                && (dp[cb + n + l] = Math.max(
                                        dp[ob + n + l] + Math.sqrt((x[l + len - 1] - x[l + len]) * (x[l + len - 1] - x[l + len]) + (y[l + len - 1] - y[l + len]) * (y[l + len - 1] - y[l + len])),
                                        dp[ob + l] + Math.sqrt((x[l] - x[l + len]) * (x[l] - x[l + len]) + (y[l] - y[l + len]) * (y[l] - y[l + len])))) >= 0 ? 1 : 0).sum() >= 0)
                ? String.format("%.10f", IntStream.range(0, 2 * n).mapToDouble(i -> dp[((n - 1) & 1) * 2 * n + i]).max().getAsDouble()) : "");
    }
}
