import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && new long[n + 1] instanceof long[] dp && new int[2] instanceof int[] ptr
                ? IntStream.rangeClosed(1, n).mapToObj(i -> Stream.iterate(0, z -> o[ptr[0] + 1] <= o[i] - 90, z -> z + 1).allMatch(z -> ++ptr[0] > 0)
                        && Stream.iterate(0, z -> o[ptr[1] + 1] <= o[i] - 1440, z -> z + 1).allMatch(z -> ++ptr[1] > 0)
                        && (dp[i] = Math.min(dp[i - 1] + 20, Math.min(dp[ptr[0]] + 50, dp[ptr[1]] + 120))) >= 0 ? String.valueOf(dp[i] - dp[i - 1]) : "").collect(Collectors.joining("\n")) : "");
    }
}
