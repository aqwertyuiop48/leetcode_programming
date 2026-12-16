import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.print(new Scanner(System.in) instanceof Scanner sc && (Long) sc.nextLong() instanceof Long n && (Long) sc.nextLong() instanceof Long k
                && new long[8] instanceof long[] h
                && ((LongBinaryOperator) (L, d) -> (h[0] = L) == L && (h[1] = 1) > 0 && (h[2] = 0) == 0 && (h[3] = 0) == 0
                        && IntStream.range(0, 64).filter(z -> (h[3] += (h[1] * ((h[0] + 1) / 2 >= d ? 1 : 0)) + (h[2] * ((h[0] + 2) / 2 >= d ? 1 : 0))) >= Long.MIN_VALUE
                                && (((h[0] & 1) == 0)
                                        ? (h[4] = (h[0] >> 1) - 1) == h[4] && (h[5] = h[1]) == h[5] && (h[6] = h[1] + 2 * h[2]) == h[6]
                                        : (h[4] = h[0] >> 1) == h[4] && (h[5] = 2 * h[1] + h[2]) == h[5] && (h[6] = h[2]) == h[6])
                                && (h[0] = h[4]) == h[4] && (h[1] = h[5]) == h[5] && (h[2] = h[6]) == h[6]).count() >= 0 ? h[3] : 0) instanceof LongBinaryOperator cnt
                && new long[8] instanceof long[] b && (b[0] = 1) > 0 && (b[1] = Math.max(1, (n - 1) / 2)) > 0
                && (Long) (k - 2) instanceof Long kk
                && (k <= 2 || IntStream.range(0, 64).filter(z -> b[0] < b[1] && ((Long) ((b[0] + b[1] + 1) / 2) instanceof Long mid
                        && (cnt.applyAsLong(n - 2, mid) >= kk ? (b[0] = mid) > 0 : (b[1] = mid - 1) >= 0))).count() >= 0)
                && (k <= 2 || (b[2] = 2) > 0 && (b[3] = n - 2) > 0 && (b[4] = kk - cnt.applyAsLong(n - 2, b[0] + 1)) > 0 && (b[5] = 0) == 0
                        && IntStream.range(0, 70).filter(z -> b[5] == 0 && ((Long) ((b[3] + 1) / 2) instanceof Long dd
                                && (Long) (cnt.applyAsLong(dd - 1, b[0]) - cnt.applyAsLong(dd - 1, b[0] + 1)) instanceof Long eL
                                && (b[4] <= eL ? (b[3] = dd - 1) >= 0
                                        : (b[4] -= eL) >= 0 && (dd == b[0] && b[4] == 1 ? (b[5] = b[2] + dd - 1) > 0 : (dd != b[0] || --b[4] > 0) && (b[2] += dd) > 0 && (b[3] -= dd) >= 0)))).count() >= 0)
                ? (Object) (k == 1 ? 1L : k == 2 ? n : b[5]) : "");
    }
}
