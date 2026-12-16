import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && new long[n] instanceof long[] x && new long[n] instanceof long[] y
                && IntStream.range(0, n).allMatch(i -> (x[i] = sc.nextInt()) + (y[i] = sc.nextInt()) > -9e9)
                ? String.format("%.10f", IntStream.range(0, n).mapToDouble(i -> Math.abs((double) ((x[(i + 1) % n] - x[(i + n - 1) % n]) * (y[i] - y[(i + n - 1) % n]) - (y[(i + 1) % n] - y[(i + n - 1) % n]) * (x[i] - x[(i + n - 1) % n]))) / Math.hypot(x[(i + 1) % n] - x[(i + n - 1) % n], y[(i + 1) % n] - y[(i + n - 1) % n]) / 2).min().getAsDouble()) : "");
    }
}
