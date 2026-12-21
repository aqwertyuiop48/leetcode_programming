
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n
                && (n > 11 ? new int[0] : IntStream.rangeClosed(1, n).filter(a -> IntStream.rangeClosed(1, n).filter(b -> b != a).noneMatch(b -> IntStream.rangeClosed(b + 1, n).filter(c -> c != a)
                        .anyMatch(c -> IntStream.range(0, 5).map(d -> (o[1 + 5 * (b - 1) + d] - o[1 + 5 * (a - 1) + d]) * (o[1 + 5 * (c - 1) + d] - o[1 + 5 * (a - 1) + d])).sum() > 0))).toArray()) instanceof int[] good
                ? good.length + (good.length == 0 ? "" : "\n" + Arrays.stream(good).mapToObj(Integer::toString).collect(Collectors.joining("\n"))) : "");
    }
}
