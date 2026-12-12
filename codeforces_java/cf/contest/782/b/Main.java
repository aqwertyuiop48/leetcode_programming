import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && (Integer) Integer.parseInt(t[0]) instanceof Integer n
                && IntStream.range(0, n).mapToDouble(i -> Double.parseDouble(t[1 + i])).toArray() instanceof double[] x && IntStream.range(0, n).mapToDouble(i -> Double.parseDouble(t[1 + n + i])).toArray() instanceof double[] v
                && new double[]{0, 2e9} instanceof double[] lr
                && IntStream.range(0, 100).allMatch(z -> (Double) ((lr[0] + lr[1]) / 2) instanceof Double m && (IntStream.range(0, n).mapToDouble(i -> x[i] - v[i] * m).max().getAsDouble() <= IntStream.range(0, n).mapToDouble(i -> x[i] + v[i] * m).min().getAsDouble() ? (lr[1] = m) : (lr[0] = m)) >= 0)
                ? String.format("%.12f", lr[1]) : "");
    }
}
