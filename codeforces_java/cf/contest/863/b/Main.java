import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n
                && IntStream.range(0, 2 * n).map(i -> sc.nextInt()).sorted().toArray() instanceof int[] a
                ? IntStream.range(0, 2 * n).mapToLong(i -> IntStream.range(i + 1, 2 * n).mapToLong(j -> IntStream.range(0, 2 * n).filter(k -> k != i && k != j).toArray() instanceof int[] r
                    ? IntStream.range(0, n - 1).mapToLong(t -> a[r[2 * t + 1]] - a[r[2 * t]]).sum() : 0).min().orElse(Long.MAX_VALUE)).min().getAsLong() : "");
    }
}
