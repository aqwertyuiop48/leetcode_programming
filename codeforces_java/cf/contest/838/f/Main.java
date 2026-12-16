import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Double) (sc.nextInt() / 1e6) instanceof Double c
                && new double[2 * (n + 2)] instanceof double[] q && new double[2 * (n + 2)] instanceof double[] v
                && IntStream.rangeClosed(0, n).allMatch(r -> (q[(n & 1) * (n + 2) + r] = sc.nextInt() / 1e6) >= 0)
                && IntStream.range(0, n).allMatch(z -> (Integer) (n - 1 - z) instanceof Integer t && (Integer) ((t & 1) * (n + 2)) instanceof Integer cb && (Integer) (((t + 1) & 1) * (n + 2)) instanceof Integer nb
                        && (Double) (1.0 / (t + 1)) instanceof Double iv
                        && IntStream.rangeClosed(0, t).map(r -> (q[cb + r] = (q[nb + r] * (t + 1 - r) + q[nb + r + 1] * (r + 1)) * iv) >= 0 && (q[cb + r] >= 1e-200 || (q[cb + r] = 0) == 0)
                                && (v[cb + r] = q[cb + r] == 0 ? 0 : Math.max(0, v[nb + r] - c + q[nb + r + 1] * (r + 1) / (q[cb + r] * (t + 1)) * (1 + v[nb + r + 1] - v[nb + r]))) >= 0 ? 1 : 0).sum() >= 0)
                ? String.format("%.10f", v[0]) : "");
    }
}
