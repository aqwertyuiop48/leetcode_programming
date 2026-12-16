import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) 100000 instanceof Integer M
                && new int[M + 2] instanceof int[] c && new int[M + 2] instanceof int[] cm && new int[M + 2] instanceof int[] mu && new long[M + 2] instanceof long[] p2 && new long[1] instanceof long[] ans
                && IntStream.rangeClosed(1, n).allMatch(i -> ++c[o[i]] > 0)
                && (p2[0] = 1) == 1 && IntStream.rangeClosed(1, M).allMatch(i -> (p2[i] = p2[i - 1] * 2 % 1000000007L) > 0)
                && (mu[1] = 1) == 1 && IntStream.rangeClosed(1, M).allMatch(i -> IntStream.rangeClosed(1, M / i).allMatch(q -> (Integer) (q * i) instanceof Integer j && (q == 1 || (mu[j] -= mu[i]) > -1000000) && (cm[i] += c[j]) >= 0))
                && IntStream.rangeClosed(1, M).allMatch(d -> (ans[0] = ((ans[0] + mu[d] * (p2[cm[d]] - 1)) % 1000000007L + 1000000007L) % 1000000007L) >= 0)
                ? ans[0] + "\n" : "");
    }
}
