import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Long) sc.nextLong() instanceof Long k
                && IntStream.range(0, n).mapToLong(i -> sc.nextLong()).sorted().toArray() instanceof long[] a && new long[]{k, 0} instanceof long[] st
                && Arrays.stream(a).allMatch(x -> IntStream.range(0, 40).anyMatch(z -> !(2 * st[0] < x && (st[0] *= 2) > 0 && ++st[1] > 0)) && (st[0] = Math.max(st[0], x)) > 0)
                ? st[1] : "");
    }
}
