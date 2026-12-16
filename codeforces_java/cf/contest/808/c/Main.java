import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.print(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer w
                && new int[n] instanceof int[] a && IntStream.range(0, n).allMatch(i -> (a[i] = sc.nextInt()) > 0) && new int[n] instanceof int[] x
                && IntStream.range(0, n).allMatch(i -> (x[i] = (a[i] + 1) / 2) > 0) && new int[]{w - IntStream.of(x).sum()} instanceof int[] rem
                && (Integer) IntStream.of(a).sum() instanceof Integer cap
                ? (rem[0] < 0 || cap < w ? "-1"
                        : IntStream.range(0, n).boxed().sorted((p, q) -> a[q] - a[p]).allMatch(i -> (x[i] += Math.min(rem[0], a[i] - x[i])) > 0 && (rem[0] -= x[i] - (a[i] + 1) / 2) >= 0)
                                && IntStream.of(x).mapToObj(String::valueOf).collect(Collectors.joining(" ")) instanceof String res ? res : "")
                : "");
    }
}
