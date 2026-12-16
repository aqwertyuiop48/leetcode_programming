import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.print(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && new int[5 * n] instanceof int[] a
                && IntStream.range(0, 5 * n).allMatch(i -> (a[i] = sc.nextInt()) > -5) && new int[5] instanceof int[] s
                && IntStream.range(0, 5 * n).allMatch(i -> a[i] < 0 || ++s[i % 5] > 0)
                && ((IntBinaryOperator) ((sv, tot) -> 500 * (1 + (int) IntStream.of(2, 4, 8, 16, 32).filter(c -> c * sv <= tot).count()))) instanceof IntBinaryOperator mp
                && ((IntBinaryOperator) ((r, k) -> IntStream.range(0, 5).filter(j -> a[5 * r + j] >= 0)
                        .map(j -> mp.applyAsInt(s[j] + (a[j] >= 0 && a[5 + j] >= 0 && a[j] > a[5 + j] ? k : 0), n + k) / 250 * (250 - a[5 * r + j])).sum())) instanceof IntBinaryOperator sco
                ? IntStream.rangeClosed(0, 32 * n).filter(k -> sco.applyAsInt(0, k) > sco.applyAsInt(1, k)).findFirst().orElse(-1) : "");
    }
}
