import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer m && (Long) sc.nextLong() instanceof Long k
                && (Integer) sc.nextInt() instanceof Integer x && (Integer) sc.nextInt() instanceof Integer y
                && (Long) (long) (n == 1 ? m : (2 * n - 2) * m) instanceof Long per && new long[n][m] instanceof long[][] c
                && IntStream.range(0, n * m).allMatch(z -> (c[z / m][z % m] = k / per * (z / m == 0 || z / m == n - 1 ? 1 : 2)) >= 0)
                && (n == 1 ? IntStream.range(0, n) : IntStream.concat(IntStream.range(0, n), IntStream.iterate(n - 2, r -> r >= 1, r -> r - 1))).flatMap(r -> IntStream.range(0, m).map(j -> r * m + j)).limit(k % per).allMatch(z -> ++c[z / m][z % m] > 0)
                ? Arrays.stream(c).flatMapToLong(Arrays::stream).max().getAsLong() + " " + Arrays.stream(c).flatMapToLong(Arrays::stream).min().getAsLong() + " " + c[x - 1][y - 1] : "");
    }
}
