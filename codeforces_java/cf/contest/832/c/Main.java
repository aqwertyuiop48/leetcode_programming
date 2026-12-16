import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] w && (Integer) Integer.parseInt(w[0]) instanceof Integer n && (Integer) Integer.parseInt(w[1]) instanceof Integer s
                && IntStream.range(0, 3 * n).map(i -> Integer.parseInt(w[i + 2])).toArray() instanceof int[] p
                && new double[]{0, 1e6} instanceof double[] r
                && IntStream.range(0, 50).allMatch(it -> (Double) ((r[0] + r[1]) / 2) instanceof Double T && new int[1000003] instanceof int[] d1 && new int[1000003] instanceof int[] d2
                        && IntStream.range(0, n).allMatch(i -> (Integer) p[3 * i] instanceof Integer x && (Integer) p[3 * i + 1] instanceof Integer v && (p[3 * i + 2] == 1 ? d1 : d2) instanceof int[] d
                                && (Double) (p[3 * i + 2] == 1 ? x : 1e6 - x) instanceof Double dist && (Double) ((s - v) * (T * (s + v) - dist) / s) instanceof Double ext
                                && (dist / v <= T ? (d[0]++ | 1) != 0 && (d[1000001]-- | 1) != 0
                                : T < dist / (s + v) || ((Integer) (p[3 * i + 2] == 1 ? x : (int) Math.max(0, Math.ceil(x - ext))) instanceof Integer l
                                && (Integer) (p[3 * i + 2] == 1 ? (int) Math.min(1e6, Math.floor(x + ext)) : x) instanceof Integer rr && (d[l]++ | 1) != 0 && (d[rr + 1]-- | 1) != 0)))
                        && new int[2] instanceof int[] c
                        && (IntStream.rangeClosed(0, 1000000).anyMatch(b -> ((c[0] += d1[b]) > 0) & ((c[1] += d2[b]) > 0)) ? (r[1] = T) : (r[0] = T)) > -1)
                ? String.format("%.9f", r[1]) : "");
    }
}
