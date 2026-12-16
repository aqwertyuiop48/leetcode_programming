import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n
                ? String.format(Locale.US, "%.8f", Math.PI * IntStream.range(0, n).mapToLong(i -> (Long) IntStream.range(0, n).filter(j -> o[3 + 3 * j] > o[3 + 3 * i] && (long) (o[1 + 3 * j] - o[1 + 3 * i]) * (o[1 + 3 * j] - o[1 + 3 * i]) + (long) (o[2 + 3 * j] - o[2 + 3 * i]) * (o[2 + 3 * j] - o[2 + 3 * i]) <= (long) (o[3 + 3 * j] - o[3 + 3 * i]) * (o[3 + 3 * j] - o[3 + 3 * i])).count() instanceof Long dp
                        ? (dp == 0 || (dp & 1) == 1 ? 1L : -1L) * o[3 + 3 * i] * o[3 + 3 * i] : 0L).sum()) : "");
    }
}
