import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.print(new Scanner(System.in) instanceof Scanner sc && (Long) sc.nextLong() instanceof Long x && (Long) sc.nextLong() instanceof Long y && (Long) sc.nextLong() instanceof Long l && (Long) sc.nextLong() instanceof Long r
                && new long[61] instanceof long[] px && new long[61] instanceof long[] py && (px[0] = 1) > 0 && (py[0] = 1) > 0
                && IntStream.range(1, 61).allMatch(i -> (px[i] = px[i - 1] > r / x ? 2000000000000000000L : px[i - 1] * x) > 0 && (py[i] = py[i - 1] > r / y ? 2000000000000000000L : py[i - 1] * y) > 0)
                && LongStream.concat(IntStream.range(0, 3721).mapToLong(k -> px[k / 61] + py[k % 61]).filter(v -> v >= l && v <= r), LongStream.of(l - 1, r + 1)).sorted().toArray() instanceof long[] s
                ? IntStream.range(1, s.length).mapToLong(i -> s[i] - s[i - 1] - 1).max().getAsLong() : "");
    }
}
