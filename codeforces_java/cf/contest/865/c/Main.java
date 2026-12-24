import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(Arrays.stream(new String(System.in.readAllBytes()).trim().split("\\s+")).mapToInt(Integer::parseInt).toArray() instanceof int[] t
                && (Integer) t[0] instanceof Integer n && (Integer) t[1] instanceof Integer R
                && new double[n + 1][R + 1] instanceof double[][] f && new double[]{0, 1e10, 0} instanceof double[] h
                && IntStream.range(0, 64).allMatch(it -> (h[2] = (h[0] + h[1]) / 2) >= 0
                        && IntStream.range(0, n).allMatch(k -> (Integer) (n - 1 - k) instanceof Integer i && (Integer) t[2 + 3 * i] instanceof Integer F && (Integer) t[3 + 3 * i] instanceof Integer S
                                && (Double) (t[4 + 3 * i] / 100.0) instanceof Double p
                                && IntStream.range(0, R + 1).filter(c -> (f[i][c] = Math.min(h[2], p * (F + (c + F <= R ? f[i + 1][c + F] : h[2])) + (1 - p) * (S + (c + S <= R ? f[i + 1][c + S] : h[2])))) >= 0).count() >= 0)
                        && (f[0][0] < h[2] ? (h[1] = h[2]) : (h[0] = h[2])) >= 0)
                ? String.format("%.10f", h[0]) : "");
    }
}
