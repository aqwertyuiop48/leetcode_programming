import java.math.BigInteger;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && (Long) Long.parseLong(t[0]) instanceof Long m && (Integer) Integer.parseInt(t[1]) instanceof Integer n0
                && IntStream.range(0, n0).mapToLong(i -> Long.parseLong(t[2 + i])).toArray() instanceof long[] a0
                ? n0 - m == 0 ? a0[0] + " 1" : n0 == 1 ? a0[0] + " 0"
                : (2L * n0 > m ? Arrays.stream(a0).boxed().collect(Collectors.toSet()) instanceof Set<Long> s0 ? LongStream.range(0, m).filter(x -> !s0.contains(x)).toArray() : null : a0) instanceof long[] a
                    && (Integer) a.length instanceof Integer n && Arrays.stream(a).boxed().collect(Collectors.toSet()) instanceof Set<Long> s
                    && (Long) (n == 1 ? 1L : (a[1] - a[0] + m) % m) instanceof Long c && (Long) Arrays.stream(a).filter(x -> s.contains((x + c) % m)).count() instanceof Long k
                    && (Long) (n - k) instanceof Long j && j > 0
                    && (Long) (c * BigInteger.valueOf(j).modInverse(BigInteger.valueOf(m)).longValue() % m) instanceof Long d
                    && Arrays.stream(a).filter(x -> !s.contains((x - d % m + m) % m)).findFirst() instanceof OptionalLong ox && ox.isPresent()
                    && LongStream.range(0, n).allMatch(i -> s.contains((ox.getAsLong() + i * d) % m))
                    ? (2L * n0 > m ? (ox.getAsLong() + n * d) % m : ox.getAsLong()) + " " + d : "-1" : "");
    }
}
