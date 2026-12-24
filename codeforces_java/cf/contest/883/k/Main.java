import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && new long[n] instanceof long[] hi
                && IntStream.range(0, n).allMatch(i -> (hi[i] = (long) o[1 + 2 * i] + o[2 + 2 * i]) > 0)
                && IntStream.range(1, n).allMatch(i -> (hi[i] = Math.min(hi[i], hi[i - 1] + 1)) > 0)
                && IntStream.range(1, n).allMatch(z -> (hi[n - 1 - z] = Math.min(hi[n - 1 - z], hi[n - z] + 1)) > 0)
                && IntStream.range(0, n).allMatch(i -> hi[i] >= o[1 + 2 * i])
                ? IntStream.range(0, n).mapToLong(i -> hi[i] - o[1 + 2 * i]).sum() + "\n" + Arrays.stream(hi).mapToObj(Long::toString).collect(Collectors.joining(" ")) : "-1");
    }
}
