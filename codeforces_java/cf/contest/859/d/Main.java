import java.math.*;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0 && (Integer) o[0] instanceof Integer n && (Integer) (1 << n) instanceof Integer m
                && new double[n + 1][m] instanceof double[][] pr && new double[n + 1][m] instanceof double[][] f
                && IntStream.range(0, m).filter(i -> (pr[0][i] = 1) > 0).count() >= 0
                && IntStream.rangeClosed(1, n).filter(r -> IntStream.range(0, m).filter(i -> (Integer) (((i >> (r - 1)) ^ 1) << (r - 1)) instanceof Integer lo
                        && (pr[r][i] = pr[r - 1][i] * IntStream.range(lo, lo + (1 << (r - 1))).mapToDouble(j -> pr[r - 1][j] * o[1 + i * m + j] / 100.0).sum()) >= 0
                        && (f[r][i] = pr[r][i] * (1 << (r - 1)) + f[r - 1][i] + IntStream.range(lo, lo + (1 << (r - 1))).mapToDouble(j -> f[r - 1][j]).max().getAsDouble()) >= 0).count() >= 0).count() >= 0
                ? String.format("%.10f", Arrays.stream(f[n]).max().getAsDouble()) : "");
    }
}
