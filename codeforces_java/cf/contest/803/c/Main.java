import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 8] instanceof long[] o && new long[4] instanceof long[] ps && new int[2] instanceof int[] pi
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[0] = ps[0] * 10 + x - 48) | (ps[1] = 1)) < 0 : x == 45 ? (ps[2] = 1) < 0 : ps[1] == 1 && ((o[pi[0]++] = ps[2] == 1 ? -ps[0] : ps[0]) | (ps[0] = 0) | (ps[1] = 0) | (ps[2] = 0)) < 0).count() >= 0
                && (Long) o[0] instanceof Long n && (Long) o[1] instanceof Long k
                && (Long) (k > 200000 ? n + 1 : k * (k + 1) / 2) instanceof Long s && new long[1] instanceof long[] best
                && IntStream.rangeClosed(1, 100000).allMatch(i -> i * (long) i > n || n % i != 0
                        || ((n / i >= s && i > best[0] ? (best[0] = i) : 0) | (i * (long) i != n && i >= s && n / i > best[0] ? (best[0] = n / i) : 0)) >= 0)
                ? (s > n || best[0] == 0 ? "-1" : LongStream.rangeClosed(1, k).mapToObj(i -> "" + (i < k ? i * best[0] : n - best[0] * (k - 1) * k / 2)).collect(Collectors.joining(" "))) : "");
    }
}
