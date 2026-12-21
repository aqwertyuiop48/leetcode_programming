
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && IntStream.range(0, 2 * n).mapToLong(i -> sc.nextLong()).toArray() instanceof long[] p
                ? String.format("%.10f", IntStream.range(0, n).mapToDouble(i -> (Integer) ((i + n - 1) % n) instanceof Integer a && (Integer) ((i + 1) % n) instanceof Integer b
                        ? Math.abs((double) ((p[2 * b] - p[2 * a]) * (p[2 * i + 1] - p[2 * a + 1]) - (p[2 * b + 1] - p[2 * a + 1]) * (p[2 * i] - p[2 * a]))) / Math.hypot(p[2 * b] - p[2 * a], p[2 * b + 1] - p[2 * a + 1]) / 2 : 0).min().getAsDouble()) : "");
    }
}
