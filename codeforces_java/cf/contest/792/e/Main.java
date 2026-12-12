import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && (Integer) Integer.parseInt(t[0]) instanceof Integer n
                && IntStream.range(0, n).mapToLong(i -> Long.parseLong(t[1 + i])).toArray() instanceof long[] a && (Long) Arrays.stream(a).min().getAsLong() instanceof Long A
                ? LongStream.rangeClosed(1, (long) Math.sqrt(A) + 1).flatMap(d -> LongStream.of(d, A / d, A / d + 1, A / d - 1)).filter(k -> k >= 1).distinct()
                        .map(k -> new long[]{0} instanceof long[] s && Arrays.stream(a).allMatch(x -> k * ((x + k) / (k + 1)) <= x && (s[0] += (x + k) / (k + 1)) >= 0) ? s[0] : Long.MAX_VALUE)
                        .min().getAsLong() : "");
    }
}
