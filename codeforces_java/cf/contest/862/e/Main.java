import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && (Integer) o[2] instanceof Integer q
                && new long[m + 1] instanceof long[] p
                && IntStream.rangeClosed(1, m).mapToLong(t -> p[t] = p[t - 1] + ((t & 1) == 1 ? -1 : 1) * o[2 + n + t]).sum() >= Long.MIN_VALUE
                && IntStream.rangeClosed(0, m - n).mapToLong(j -> ((j & 1) == 0 ? 1 : -1) * (p[j + n] - p[j])).sorted().toArray() instanceof long[] b
                && new long[]{IntStream.rangeClosed(1, n).mapToLong(i -> ((i & 1) == 1 ? -1L : 1L) * o[2 + i]).sum()} instanceof long[] cum
                && ((LongUnaryOperator) a -> (Integer) Arrays.binarySearch(b, a) instanceof Integer pos ? pos >= 0 ? 0 : Math.min(-pos - 1 < b.length ? b[-pos - 1] - a : Long.MAX_VALUE, -pos - 1 > 0 ? a - b[-pos - 2] : Long.MAX_VALUE) : 0) instanceof LongUnaryOperator f
                ? IntStream.rangeClosed(0, q).mapToObj(t -> Long.toString(f.applyAsLong(t == 0 ? cum[0]
                    : (cum[0] += ((o[3 + n + m + 3 * (t - 1) + 1] - o[3 + n + m + 3 * (t - 1)]) % 2 == 0 ? ((o[3 + n + m + 3 * (t - 1)] & 1) == 1 ? -1L : 1L) * o[3 + n + m + 3 * (t - 1) + 2] : 0))))).collect(Collectors.joining("\n")) : "");
    }
}
