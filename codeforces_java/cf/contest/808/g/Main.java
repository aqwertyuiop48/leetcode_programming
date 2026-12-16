import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.print(new Scanner(System.in) instanceof Scanner sc && sc.next().toCharArray() instanceof char[] s && sc.next().toCharArray() instanceof char[] t
                && (Integer) s.length instanceof Integer n && (Integer) t.length instanceof Integer m && new int[m] instanceof int[] pi && new int[1] instanceof int[] kk
                && IntStream.range(1, m).allMatch(i -> (IntStream.range(0, m).anyMatch(z -> !(kk[0] > 0 && t[i] != t[kk[0]] && (kk[0] = pi[kk[0] - 1]) >= 0)) || true)
                        && (kk[0] += t[i] == t[kk[0]] ? 1 : 0) >= 0 && (pi[i] = kk[0]) >= 0)
                && new int[m + 1] instanceof int[] bd && new int[1] instanceof int[] nb && new int[]{pi[m - 1]} instanceof int[] cur
                && (IntStream.range(0, m).anyMatch(z -> !(cur[0] > 0 && (bd[nb[0]++] = m - cur[0]) > 0 && (cur[0] = pi[cur[0] - 1]) >= 0)) || true)
                && new int[n] instanceof int[] dp && new int[n] instanceof int[] pre
                && IntStream.range(0, n).allMatch(e -> (dp[e] = e >= m - 1 && IntStream.range(0, m).allMatch(j -> s[e - m + 1 + j] == '?' || s[e - m + 1 + j] == t[j])
                        ? 1 + Math.max(e >= m ? pre[e - m] : 0, IntStream.range(0, nb[0]).map(q -> dp[e - bd[q]]).max().orElse(0)) : 0) >= 0
                        && (pre[e] = Math.max(e > 0 ? pre[e - 1] : 0, dp[e])) >= 0)
                ? pre[n - 1] : "");
    }
}
