import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t
            && Integer.valueOf(t[0]) instanceof Integer n
            && t[1].getBytes() instanceof byte[] s
            && Integer.valueOf(t[2]) instanceof Integer m
            && IntStream.rangeClosed(0, n).map(i -> i == 0 ? 0 : s[i - 1] == '?' ? 1 : 0).toArray() instanceof int[] qs
            && IntStream.rangeClosed(0, n).map(i -> i == 0 ? 0 : (s[i - 1] == 'a' && (i - 1) % 2 == 1 || s[i - 1] == 'b' && (i - 1) % 2 == 0) ? 1 : 0).toArray() instanceof int[] b0
            && IntStream.rangeClosed(0, n).map(i -> i == 0 ? 0 : (s[i - 1] == 'a' && (i - 1) % 2 == 0 || s[i - 1] == 'b' && (i - 1) % 2 == 1) ? 1 : 0).toArray() instanceof int[] b1
            && IntStream.rangeClosed(1, n).allMatch(i -> (qs[i] += qs[i - 1]) >= 0 & (b0[i] += b0[i - 1]) >= 0 & (b1[i] += b1[i - 1]) >= 0)
            && new long[n + 1] instanceof long[] dp
            && (IntStream.rangeClosed(1, n).allMatch(i -> (dp[i] = i < m ? dp[i - 1]
                : Math.max(dp[i - 1],
                    ((i - m) % 2 == 0 ? b0[i] - b0[i - m] : b1[i] - b1[i - m]) == 0
                        ? dp[i - m] + (1L << 20) - (qs[i] - qs[i - m]) : Long.MIN_VALUE / 2)) > Long.MIN_VALUE) || true)
            ? (-dp[n]) & 1048575 : "");
    }
}
