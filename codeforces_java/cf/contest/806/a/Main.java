import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 8] instanceof long[] o && new long[4] instanceof long[] ps && new int[2] instanceof int[] pi
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[0] = ps[0] * 10 + x - 48) | (ps[1] = 1)) < 0 : x == 45 ? (ps[2] = 1) < 0 : ps[1] == 1 && ((o[pi[0]++] = ps[2] == 1 ? -ps[0] : ps[0]) | (ps[0] = 0) | (ps[1] = 0) | (ps[2] = 0)) < 0).count() >= 0
                ? IntStream.range(0, (int) o[0]).mapToObj(i -> (Long) o[1 + 4 * i] instanceof Long x && (Long) o[2 + 4 * i] instanceof Long y && (Long) o[3 + 4 * i] instanceof Long p && (Long) o[4 + 4 * i] instanceof Long q
                        ? "" + (p == 0 ? (x == 0 ? 0 : -1) : p - q == 0 ? (x - y == 0 ? 0 : -1)
                                : Math.max((x + p - 1) / p, (y - x + q - p - 1) / (q - p)) * q - y) : "").collect(Collectors.joining("\n")) + "\n" : "");
    }
}
