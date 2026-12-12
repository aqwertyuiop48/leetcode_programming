import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Long) sc.nextLong() instanceof Long n && (Long) sc.nextLong() instanceof Long l && (Long) sc.nextLong() instanceof Long r
                && new LongUnaryOperator[1] instanceof LongUnaryOperator[] len && (len[0] = x -> x <= 1 ? 1 : 2 * len[0].applyAsLong(x / 2) + 1) != null
                ? LongStream.rangeClosed(l, r).filter(p -> new long[]{n, p} instanceof long[] s && Stream.iterate(0, z -> s[0] > 1 && s[1] != len[0].applyAsLong(s[0] / 2) + 1, z -> z)
                        .allMatch(z -> (Long) (len[0].applyAsLong(s[0] / 2) + 1) instanceof Long mid && (s[1] > mid ? (s[1] -= mid) : 0) >= 0 && (s[0] /= 2) >= 0) && s[0] % 2 == 1).count() : "");
    }
}
