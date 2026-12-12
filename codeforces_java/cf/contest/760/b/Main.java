import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Long) sc.nextLong() instanceof Long n && (Long) sc.nextLong() instanceof Long m && (Long) sc.nextLong() instanceof Long k
                && (LongBinaryOperator) ((h, len) -> h > len ? len * (2 * h - len + 1) / 2 : h * (h + 1) / 2 + (len - h)) instanceof LongBinaryOperator f
                ? LongStream.iterate(1L << 30, b -> b > 0, b -> b / 2).reduce(0L, (x, b) -> f.applyAsLong(x + b, k) + f.applyAsLong(x + b, n - k + 1) - (x + b) <= m ? x + b : x) : "");
    }
}
