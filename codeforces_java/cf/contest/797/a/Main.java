import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n0 && (Integer) sc.nextInt() instanceof Integer k
                && new ArrayList<Integer>() instanceof ArrayList<Integer> f && new int[]{n0} instanceof int[] n
                && IntStream.rangeClosed(2, 40000).allMatch(d -> (long) d * d > n[0] || IntStream.iterate(0, z -> n[0] % d == 0, z -> z).allMatch(z -> f.add(d) && (n[0] /= d) > 0))
                && (n[0] == 1 || f.add(n[0]))
                ? (f.size() < k ? "-1" : IntStream.range(0, k).mapToObj(i -> String.valueOf(i < k - 1 ? f.get(i) : f.subList(k - 1, f.size()).stream().mapToLong(x -> x).reduce(1L, (x, y) -> x * y))).collect(Collectors.joining(" "))) : "");
    }
}
