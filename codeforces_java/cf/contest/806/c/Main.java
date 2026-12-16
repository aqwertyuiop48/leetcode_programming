import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 8] instanceof long[] o && new long[4] instanceof long[] ps && new int[2] instanceof int[] pi
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[0] = ps[0] * 10 + x - 48) | (ps[1] = 1)) < 0 : x == 45 ? (ps[2] = 1) < 0 : ps[1] == 1 && ((o[pi[0]++] = ps[2] == 1 ? -ps[0] : ps[0]) | (ps[0] = 0) | (ps[1] = 0) | (ps[2] = 0)) < 0).count() >= 0
                && (Integer) (int) o[0] instanceof Integer n && new int[48] instanceof int[] cnt && new int[48] instanceof int[] np && new int[48] instanceof int[] al && new int[2] instanceof int[] av
                && IntStream.rangeClosed(1, n).allMatch(i -> (Long) o[i] instanceof Long x && ((x & (x - 1)) == 0 ? ++cnt[Long.numberOfTrailingZeros(x)] : ++np[64 - Long.numberOfLeadingZeros(x - 1)]) > 0)
                && ((IntPredicate) (t -> (al[0] = t) > 0 && IntStream.range(1, 44).allMatch(p -> (al[p] = Math.min(al[p - 1], cnt[p])) >= 0) && (av[0] = 0) == 0
                        && IntStream.range(0, 44).allMatch(z -> (Integer) (43 - z) instanceof Integer B && (av[0] += (B >= 1 ? al[B - 1] - al[B] : 0) - np[B] - (cnt[B] - al[B])) >= 0))) instanceof IntPredicate valid
                && IntStream.rangeClosed(1, cnt[0]).filter(valid).mapToObj(Integer::toString).collect(Collectors.joining(" ")) instanceof String r
                ? (r.isEmpty() ? "-1" : r) + "\n" : "");
    }
}
