
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer N && (Integer) o[1] instanceof Integer M && (Long) 1000000007L instanceof Long p
                && (Integer) (N + 2) instanceof Integer C && new long[N + 1][C + 1] instanceof long[][] D && new long[60] instanceof long[] inv && new long[2] instanceof long[] hw && (D[0][0] = 1) == 1 && (inv[1] = 1) == 1
                && IntStream.range(2, 60).allMatch(i -> (inv[i] = (p - (p / i) * inv[(int) (p % i)] % p) % p) > 0)
                && ((IntBinaryOperator) ((a, c) -> (int) (IntStream.rangeClosed(c, C).mapToLong(cc -> D[a][cc - 1]).sum() % p))) instanceof IntBinaryOperator ge
                && IntStream.rangeClosed(1, N).allMatch(nn -> IntStream.range(1, C).allMatch(c -> (Long) (IntStream.range(0, nn).mapToLong(a -> ((long) ge.applyAsInt(a, c) * ge.applyAsInt(nn - 1 - a, c) - (long) ge.applyAsInt(a, c + 1) * ge.applyAsInt(nn - 1 - a, c + 1)) % p + p).sum() % p) instanceof Long K
                        && (K == 0 || new long[N + 1][C + 1] instanceof long[][] nd && IntStream.rangeClosed(0, N).allMatch(r -> (nd[r] = D[r].clone()) != null) && (hw[0] = 1) == 1
                                && IntStream.rangeClosed(1, N / nn).allMatch(k -> k * c > C - 1 || (hw[0] = hw[0] * ((K + k - 1) % p) % p * inv[k] % p) >= 0
                                        && IntStream.rangeClosed(0, N - k * nn).allMatch(sz -> IntStream.rangeClosed(0, C - 1 - k * c).allMatch(cs -> (nd[sz + k * nn][cs + k * c] = (nd[sz + k * nn][cs + k * c] + D[sz][cs] * hw[0]) % p) >= 0)))
                                && IntStream.rangeClosed(0, N).allMatch(r -> (D[r] = nd[r]) != null))))
                ? D[N][M - 1] : "");
    }
}
