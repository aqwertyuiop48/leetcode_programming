import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n
                ? IntStream.rangeClosed(1, n).boxed().min(Comparator.comparingLong(i -> n % 7 == 0 ? (i % 7 == 0 ? Long.MAX_VALUE : i + (long) (o[i] - 1) * n)
                        : (Long) ((long) (o[i] - 1) / 6) instanceof Long w && new long[]{o[i] - w * 6, 7 * w} instanceof long[] s
                            && LongStream.range(0, 8).takeWhile(z -> s[0] > 0).allMatch(z -> ((i + s[1] * n) % 7 != 0 ? --s[0] : 0) >= 0 && (s[0] == 0 || ++s[1] > 0)) ? i + s[1] * n : 0)).get() : "");
    }
}
