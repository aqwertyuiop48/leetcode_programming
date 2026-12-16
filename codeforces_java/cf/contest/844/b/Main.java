import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer m
                && IntStream.range(0, n * m).map(i -> sc.nextInt()).toArray() instanceof int[] g
                && new long[1] instanceof long[] r
                && IntStream.range(0, n).allMatch(i -> (Integer) IntStream.range(0, m).map(j -> g[i * m + j]).sum() instanceof Integer b
                        && (r[0] += (1L << b) + (1L << (m - b)) - 2) > 0)
                && IntStream.range(0, m).allMatch(j -> (Integer) IntStream.range(0, n).map(i -> g[i * m + j]).sum() instanceof Integer b
                        && (r[0] += (1L << b) + (1L << (n - b)) - 2) > 0)
                ? r[0] - (long) n * m : "");
    }
}
