import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && (Integer) Integer.parseInt(t[0]) instanceof Integer n && IntStream.range(0, n).mapToLong(i -> Long.parseLong(t[1 + i])).toArray() instanceof long[] a
                && new int[42] instanceof int[] c && Arrays.stream(a).filter(x -> Long.bitCount(x) == 1).allMatch(x -> ++c[Long.numberOfTrailingZeros(x)] > 0)
                && new int[42] instanceof int[] oth && Arrays.stream(a).filter(x -> Long.bitCount(x) != 1).allMatch(x -> ++oth[64 - Long.numberOfLeadingZeros(x - 1) - 1] > 0)
                && (IntPredicate) (m -> c[0] >= m && new int[42] instanceof int[] L && (L[0] = m) >= 0 && IntStream.range(1, 42).allMatch(i -> (L[i] = Math.min(L[i - 1], c[i])) >= 0)
                        && new int[43] instanceof int[] req && IntStream.range(0, 42).allMatch(i -> (req[Math.max(0, i - 1)] += c[i] - L[i]) >= 0) && IntStream.range(0, 42).allMatch(b -> (req[Math.max(0, b)] += oth[b]) >= 0)
                        && IntStream.range(0, 42).allMatch(tt -> IntStream.range(tt, 43).map(i -> req[i]).sum() <= L[tt])) instanceof IntPredicate ok
                && (Integer) (c[0] == 0 || !ok.test(c[0]) ? -1 : IntStream.iterate(1 << 17, b -> b > 0, b -> b >> 1).reduce(c[0], (x, b) -> x - b >= 1 && ok.test(x - b) ? x - b : x)) instanceof Integer lo
                ? lo < 0 ? "-1" : IntStream.rangeClosed(lo, c[0]).mapToObj(String::valueOf).collect(Collectors.joining(" ")) : "");
    }
}
