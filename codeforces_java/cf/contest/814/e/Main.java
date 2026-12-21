
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Long) 1000000007L instanceof Long P
                && new long[52 * 52] instanceof long[] C && IntStream.range(0, 52).allMatch(i -> (C[i * 52] = 1) > 0 && IntStream.range(1, i + 1).allMatch(j -> (C[i * 52 + j] = (C[(i - 1) * 52 + j - 1] + C[(i - 1) * 52 + j]) % P) >= 0))
                && new long[52] instanceof long[] F2 && (F2[3] = 2) > 0 && IntStream.range(4, 52).allMatch(L -> (F2[L] = F2[L - 1] * (L - 1) % P) > 0)
                && new long[51 * 51 * 51] instanceof long[] G
                && IntStream.range(0, 51).allMatch(z -> IntStream.range(0, 51).allMatch(y -> IntStream.range(0, 51 - y).allMatch(x -> (G[(z * 51 + y) * 51 + x] =
                        z > 0 ? ((x > 0 ? x * G[((z - 1) * 51 + y) * 51 + x - 1] : 0) + (y > 0 ? y * G[((z - 1) * 51 + y - 1) * 51 + x + 1] : 0)) % P
                                : x > 0 ? ((x > 1 ? (x - 1) * G[y * 51 + x - 2] : 0) + (y > 0 ? y * G[(y - 1) * 51 + x] : 0)) % P
                                        : y == 0 ? 1 : IntStream.rangeClosed(3, y).mapToLong(L -> C[(y - 1) * 52 + L - 1] * F2[L] % P * (P + 1) / 2 % P * G[(y - L) * 51] % P).sum() % P) >= 0)))
                && new long[(n + 1) * (n + 1)] instanceof long[] dp && new int[n + 1] instanceof int[] c3
                && IntStream.rangeClosed(1, n).allMatch(i -> (c3[i] = c3[i - 1] + (o[i] == 3 ? 1 : 0)) >= 0)
                && (o[1] + 1 > n || (dp[(1 + o[1]) * (n + 1) + o[1]] = 1) > 0)
                && IntStream.rangeClosed(2, n).allMatch(i -> IntStream.range(1, i).allMatch(j -> dp[i * (n + 1) + j] == 0 || IntStream.rangeClosed(1, n - i).allMatch(k ->
                        (dp[(i + k) * (n + 1) + k] = (dp[(i + k) * (n + 1) + k] + dp[i * (n + 1) + j] * G[(k * 51 + c3[i] - c3[i - j]) * 51 + j - (c3[i] - c3[i - j])]) % P) >= 0)))
                ? IntStream.range(1, n).mapToLong(j -> dp[n * (n + 1) + j] * G[(c3[n] - c3[n - j]) * 51 + j - (c3[n] - c3[n - j])] % P).sum() % P : "");
    }
}
