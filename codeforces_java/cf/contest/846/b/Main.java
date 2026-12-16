import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Long) sc.nextLong() instanceof Long n && (Integer) sc.nextInt() instanceof Integer k && (Long) sc.nextLong() instanceof Long M
                && IntStream.range(0, k).mapToLong(i -> sc.nextLong()).sorted().toArray() instanceof long[] t && (Long) LongStream.of(t).sum() instanceof Long S && new long[1] instanceof long[] rem
                ? LongStream.rangeClosed(0, n).filter(x -> x * S <= M).map(x -> (rem[0] = M - x * S) * 0 + x * (k + 1)
                        + IntStream.range(0, k - 1).mapToLong(j -> (Long) Math.min(n - x, rem[0] / t[j]) instanceof Long c && (rem[0] -= c * t[j]) >= 0 ? c : 0).sum()).max().getAsLong() : "");
    }
}
