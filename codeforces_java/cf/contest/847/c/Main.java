
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 8] instanceof long[] o && new int[4] instanceof int[] ps && new long[1] instanceof long[] vv
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((vv[0] = vv[0] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = vv[0]) | (vv[0] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) (int) o[0] instanceof Integer n && (Long) o[1] instanceof Long k
                ? k > (long) n * (n - 1) / 2 ? "Impossible"
                        : (Integer) (int) LongStream.rangeClosed(1, n).filter(m -> m * (m - 1) / 2 <= k).max().getAsLong() instanceof Integer m
                                && (Integer) (int) (k - (long) m * (m - 1) / 2) instanceof Integer rem
                                ? "()".repeat(n - m - (rem > 0 ? 1 : 0)) + "(".repeat(rem) + (rem > 0 ? "()" : "") + "(".repeat(m - rem) + ")".repeat(m) : ""
                : "");
    }
}
