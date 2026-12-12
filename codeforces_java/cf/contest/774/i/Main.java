import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && IntStream.range(0, sc.nextInt()).mapToObj(i -> sc.next()).toList() instanceof List<String> L && sc.next() instanceof String t && (Integer) t.length() instanceof Integer m
                && new int[m + 1] instanceof int[] dp && IntStream.rangeClosed(1, m).allMatch(i -> (dp[i] = 1 << 20) > 0)
                && IntStream.range(0, m).allMatch(i -> dp[i] >= 1 << 20 || L.stream().allMatch(w -> new int[]{i} instanceof int[] p && w.chars().allMatch(ch -> p[0] >= m || ch != t.charAt(p[0]) || ++p[0] > 0)
                        && (dp[p[0]] = Math.min(dp[p[0]], dp[i] + 1)) >= 0))
                ? dp[m] >= 1 << 20 ? -1 : dp[m] : "");
    }
}
