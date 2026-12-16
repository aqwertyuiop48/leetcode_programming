import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.print(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer k
                && (Long) IntStream.rangeClosed(1, n).mapToLong(i -> (long) sc.nextInt() * Math.min(Math.min(i, k), Math.min(n - k + 1, n - i + 1))).sum() instanceof Long s
                ? String.format("%.10f", (double) s / (n - k + 1)) : "");
    }
}
