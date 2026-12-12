import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println((Integer) new Scanner(System.in).nextInt() instanceof Integer a && new IntUnaryOperator[2] instanceof IntUnaryOperator[] F
                && (F[0] = x -> IntStream.iterate(x, y -> y > 0, y -> y / 10).map(y -> y % 10).sum()) != null
                && (F[1] = x -> x < 2 ? 0 : IntStream.rangeClosed(2, x).filter(d -> x % d == 0).limit(1).map(p -> F[0].applyAsInt(p) + F[1].applyAsInt(x / p)).sum()) != null
                ? IntStream.iterate(4, n -> n + 1).filter(n -> IntStream.rangeClosed(2, n - 1).anyMatch(d -> n % d == 0) && F[0].applyAsInt(n) == F[1].applyAsInt(n)).skip(a - 1).findFirst().getAsInt() : "");
    }
}
