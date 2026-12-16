import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && sc.next() instanceof String str && str.toCharArray() instanceof char[] s && (Integer) s.length instanceof Integer n
                && new int[n + 2] instanceof int[] pi && new int[n + 2] instanceof int[] dp && new int[4] instanceof int[] w
                && IntStream.rangeClosed(1, n).allMatch(i -> (dp[i] = Integer.MAX_VALUE / 2) > 0)
                && IntStream.range(0, n).allMatch(j -> (dp[j + 1] = Math.min(dp[j + 1], dp[j] + 2)) > 0 && (w[0] = 1) == 1 && (w[1] = 0) == 0
                        && IntStream.range(0, 2 * (n - j)).anyMatch(z -> w[0] >= n - j
                                || (w[1] > 0 && s[j + w[1]] != s[j + w[0]]
                                        ? (w[1] = pi[w[1] - 1]) >= 0 && false
                                        : (s[j + w[1]] == s[j + w[0]] ? ++w[1] > 0 : true) && (pi[w[0]] = w[1]) >= 0
                                                && (w[2] = w[0] + 1 - w[1]) > 0
                                                && (dp[j + w[0] + 1] = Math.min(dp[j + w[0] + 1], dp[j] + ((w[0] + 1) % w[2] == 0 ? w[2] + ((w[0] + 1) / w[2] < 10 ? 1 : (w[0] + 1) / w[2] < 100 ? 2 : (w[0] + 1) / w[2] < 1000 ? 3 : 4) : w[0] + 2))) > 0 && ++w[0] > 0 && false)) || true)
                ? dp[n] : "");
    }
}
