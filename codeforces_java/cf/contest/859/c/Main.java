import java.math.*;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0 && (Integer) o[0] instanceof Integer n && new long[n + 2] instanceof long[] dp
                && IntStream.range(0, n).filter(k -> (Integer) (n - 1 - k) instanceof Integer i
                        && (dp[i] = Math.max(o[1 + i] + IntStream.range(i + 1, n).map(j -> o[1 + j]).sum() - dp[i + 1], dp[i + 1])) >= 0).count() >= 0
                ? IntStream.range(0, n).map(i -> o[1 + i]).sum() - dp[0] + " " + dp[0] : "");
    }
}
