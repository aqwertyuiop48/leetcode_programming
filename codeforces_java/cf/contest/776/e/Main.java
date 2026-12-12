import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Long) sc.nextLong() instanceof Long n && (Long) sc.nextLong() instanceof Long k
                && (LongUnaryOperator) (x -> new long[]{x, x} instanceof long[] s && LongStream.iterate(2, d -> d * d <= s[0], d -> d + 1).allMatch(d -> s[0] % d != 0 || (s[1] = s[1] / d * (d - 1)) >= 0 && LongStream.iterate(0, z -> s[0] % d == 0, z -> z).allMatch(z -> (s[0] /= d) > 0))
                        ? (s[0] > 1 ? s[1] / s[0] * (s[0] - 1) : s[1]) : 0) instanceof LongUnaryOperator phi
                ? LongStream.iterate(n, x -> phi.applyAsLong(x)).limit(Math.min(100, (k + 1) / 2) + 1).reduce((a, b) -> b).getAsLong() % 1000000007L : "");
    }
}
