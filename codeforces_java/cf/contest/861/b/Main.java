import java.math.*;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 8] instanceof long[] o && new long[4] instanceof long[] ps && new int[1] instanceof int[] pc && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[pc[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) (int) o[0] instanceof Integer n && (Integer) (int) o[1] instanceof Integer m
                && IntStream.rangeClosed(1, 100).filter(x -> IntStream.range(0, m).allMatch(i -> (o[2 + 2 * i] - 1) / x + 1 == o[3 + 2 * i]))
                        .map(x -> (n - 1) / x + 1).distinct().toArray() instanceof int[] r
                ? (Object) (r.length == 1 ? r[0] : -1) : "");
    }
}
