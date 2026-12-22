import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && sc.next() instanceof String s
                && (Integer) Integer.numberOfTrailingZeros(~IntStream.range(0, n).filter(i -> s.charAt(i) == '1').flatMap(i -> IntStream.rangeClosed(1, Math.min(5, n - i)).map(len -> Integer.parseInt(s.substring(i, i + len), 2)).filter(v -> v <= 20).map(v -> 1 << (v - 1))).reduce(0, (a, b) -> a | b)) instanceof Integer K
                && (Integer) (1 << Math.max(K, 10)) instanceof Integer sz && (Integer) (sz >> 1) instanceof Integer hc
                && new int[6][sz] instanceof int[][] dp && new int[6][sz >> 9] instanceof int[][] fl && new int[sz] instanceof int[] acc && new int[sz >> 9] instanceof int[] af && new long[1] instanceof long[] ans
                && IntStream.rangeClosed(0, n).allMatch(i -> dp[i % 6] instanceof int[] cur && fl[i % 6] instanceof int[] cf
                        && (i == 0 || (ans[0] += IntStream.rangeClosed(1, K).mapToLong(k -> cur[(1 << k) - 1]).sum()) >= 0)
                        && (i == n || (cur[0] = (cur[0] + 1) % 1000000007) >= 0 && (cf[0] = 1) > 0
                            && (s.charAt(i) == '0' ? IntStream.range(0, sz >> 9).map(c -> cf[c] != 0 ? (((af[c] = 1) + (cf[c] = 0) + IntStream.range(c << 9, (c + 1) << 9).map(m -> (acc[m] = (acc[m] + cur[m] >= 1000000007 ? acc[m] + cur[m] - 1000000007 : acc[m] + cur[m])) & 0 | (cur[m] = 0)).sum()) & 0) : 0).sum() == 0
                                : (i == 0 || s.charAt(i - 1) == '1' || IntStream.range(0, sz >> 9).map(c -> af[c] != 0 ? (((cf[c] = 1) + (af[c] = 0) + IntStream.range(c << 9, (c + 1) << 9).map(m -> (cur[m] = (cur[m] + acc[m] >= 1000000007 ? cur[m] + acc[m] - 1000000007 : cur[m] + acc[m])) & 0 | (acc[m] = 0)).sum()) & 0) : 0).sum() == 0)
                                && IntStream.rangeClosed(1, Math.min(5, n - i)).filter(len -> Integer.parseInt(s.substring(i, i + len), 2) <= K).toArray() instanceof int[] L
                                && IntStream.range(0, L.length).allMatch(k -> dp[(i + L[k]) % 6] instanceof int[] tg && fl[(i + L[k]) % 6] instanceof int[] tf && (Integer) (1 << (Integer.parseInt(s.substring(i, i + L[k]), 2) - 1)) instanceof Integer bk
                                    && IntStream.range(0, hc >> 9).map(c -> (cf[(((((c << 9) ^ ((c << 9) & (bk - 1))) << 1) | ((c << 9) & (bk - 1))) >> 9)] | cf[((((((c << 9) ^ ((c << 9) & (bk - 1))) << 1) | ((c << 9) & (bk - 1))) + bk) >> 9)] | (bk < 512 ? cf[(((((c << 9) ^ ((c << 9) & (bk - 1))) << 1) | ((c << 9) & (bk - 1))) >> 9) + 1] : 0)) != 0 ? ((tf[((((((c << 9) ^ ((c << 9) & (bk - 1))) << 1) | ((c << 9) & (bk - 1))) + bk) >> 9)] = 1) + (bk < 512 ? (tf[((((((c << 9) ^ ((c << 9) & (bk - 1))) << 1) | ((c << 9) & (bk - 1))) + bk) >> 9) + 1] = 1) : 0) + IntStream.range(c << 9, (c + 1) << 9).map(x -> (tg[((((x ^ (x & (bk - 1))) << 1) | (x & (bk - 1))) + bk)] = ((((tg[((((x ^ (x & (bk - 1))) << 1) | (x & (bk - 1))) + bk)] + cur[(((x ^ (x & (bk - 1))) << 1) | (x & (bk - 1)))]) - 1000000007 + (((tg[((((x ^ (x & (bk - 1))) << 1) | (x & (bk - 1))) + bk)] + cur[(((x ^ (x & (bk - 1))) << 1) | (x & (bk - 1)))]) - 1000000007 >> 31) & 1000000007)) + cur[((((x ^ (x & (bk - 1))) << 1) | (x & (bk - 1))) + bk)] - 1000000007) + (((((tg[((((x ^ (x & (bk - 1))) << 1) | (x & (bk - 1))) + bk)] + cur[(((x ^ (x & (bk - 1))) << 1) | (x & (bk - 1)))]) - 1000000007 + (((tg[((((x ^ (x & (bk - 1))) << 1) | (x & (bk - 1))) + bk)] + cur[(((x ^ (x & (bk - 1))) << 1) | (x & (bk - 1)))]) - 1000000007 >> 31) & 1000000007)) + cur[((((x ^ (x & (bk - 1))) << 1) | (x & (bk - 1))) + bk)] - 1000000007) >> 31) & 1000000007))) & 0).sum()) & 0 : 0).sum() == 0)))
                        && IntStream.of(0).peek(z -> Arrays.fill(cur, 0)).peek(z -> Arrays.fill(cf, 0)).sum() == 0)
                ? ans[0] % 1000000007L : "");
    }
}
