import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && IntStream.range(0, 5 * n).map(i -> sc.nextInt()).toArray() instanceof int[] a
                && IntStream.range(0, 5).map(j -> (int) IntStream.range(0, n).filter(i -> a[5 * i + j] >= 0).count()).toArray() instanceof int[] sol
                && (IntBinaryOperator) ((s, T) -> 2 * s > T ? 500 : 4 * s > T ? 1000 : 8 * s > T ? 1500 : 16 * s > T ? 2000 : 32 * s > T ? 2500 : 3000) instanceof IntBinaryOperator val
                ? IntStream.rangeClosed(0, 6000).filter(k -> IntStream.range(0, 5).map(j -> (Integer) val.applyAsInt(sol[j] + (a[j] >= 0 && a[5 + j] >= 0 && a[j] > a[5 + j] ? k : 0), n + k) instanceof Integer v
                        ? (a[j] >= 0 ? v * (250 - a[j]) : 0) - (a[5 + j] >= 0 ? v * (250 - a[5 + j]) : 0) : 0).sum() > 0).findFirst().orElse(-1) : "");
    }
}
