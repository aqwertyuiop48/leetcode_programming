import java.math.*;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 8] instanceof long[] o && new long[4] instanceof long[] ps && new int[1] instanceof int[] pc && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[pc[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Long) o[0] instanceof Long n && (Long) (long) Math.pow(10, o[1]) instanceof Long p
                && (Long) BigInteger.valueOf(n).gcd(BigInteger.valueOf(p)).longValue() instanceof Long g
                ? (Object) (n / g * p) : "");
    }
}
