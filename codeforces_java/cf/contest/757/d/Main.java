
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && sc.next() instanceof String s
                && new int[6][1 << 20] instanceof int[][] dp && new int[1 << 20] instanceof int[] acc && new long[1] instanceof long[] ans
                && IntStream.rangeClosed(0, n).allMatch(i -> dp[i % 6] instanceof int[] cur
                        && (i == 0 || (ans[0] += IntStream.rangeClosed(1, 20).mapToLong(k -> cur[(1 << k) - 1]).sum()) >= 0)
                        && (i == n || (cur[0] = (cur[0] + 1) % 1000000007) >= 0
                            && (s.charAt(i) == '0' || IntStream.range(0, 1 << 20).filter(m -> acc[m] != 0).peek(m -> cur[m] = cur[m] + acc[m] >= 1000000007 ? cur[m] + acc[m] - 1000000007 : cur[m] + acc[m]).count() >= 0 && IntStream.range(0, 1 << 20).filter(m -> acc[m] != 0).peek(m -> acc[m] = 0).count() >= 0) && (IntStream.rangeClosed(1, Math.min(5, n - i)).filter(len -> s.charAt(i) == '0' ? len == 1 : Integer.parseInt(s.substring(i, i + len), 2) <= 20).toArray() instanceof int[] L
                                && Arrays.stream(L).map(len -> s.charAt(i) == '0' ? 0 : 1 << (Integer.parseInt(s.substring(i, i + len), 2) - 1)).toArray() instanceof int[] Bt
                                && Arrays.stream(L).map(len -> (i + len) % 6).toArray() instanceof int[] Jt
                                && IntStream.range(0, L.length).allMatch(k -> (s.charAt(i) == '0' ? acc : dp[Jt[k]]) instanceof int[] tg && (Integer) Bt[k] instanceof Integer bk
                                    && (bk == 0 ? IntStream.range(0, 1 << 20).allMatch(m -> (tg[m] = tg[m] + cur[m] >= 1000000007 ? tg[m] + cur[m] - 1000000007 : tg[m] + cur[m]) >= 0)
                                        : IntStream.range(0, 1 << 19).allMatch(x -> (tg[((((x - (x & (bk - 1))) << 1) | (x & (bk - 1)))) + bk] = (int) (((long) tg[((((x - (x & (bk - 1))) << 1) | (x & (bk - 1)))) + bk] + cur[((((x - (x & (bk - 1))) << 1) | (x & (bk - 1))))] + cur[((((x - (x & (bk - 1))) << 1) | (x & (bk - 1)))) + bk]) % 1000000007)) >= 0)))))
                        && IntStream.of(0).peek(z -> Arrays.fill(cur, 0)).sum() == 0)
                ? ans[0] % 1000000007L : "");
    }
}
