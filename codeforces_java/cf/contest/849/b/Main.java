
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n
                ? IntStream.range(0, 3).anyMatch(c -> (Integer) (c == 2 ? 2 : 1) instanceof Integer i && (Integer) (c == 0 ? 2 : 3) instanceof Integer j
                        && (Long) (long) (j - i) instanceof Long q && (Long) (long) (o[j] - o[i]) instanceof Long p
                        && IntStream.rangeClosed(1, n).mapToLong(k -> o[k] * q - p * k).distinct().count() == 2) ? "Yes" : "No" : "");
    }
}
