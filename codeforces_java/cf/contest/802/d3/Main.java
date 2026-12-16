import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new double[6000] instanceof double[] lf && IntStream.range(1, 6000).allMatch(i -> (lf[i] = lf[i - 1] + Math.log(i)) >= 0)
                ? new String(System.in.readAllBytes()).lines().skip(1).filter(l -> !l.isBlank()).map(l -> Arrays.stream(l.trim().split("\\s+")).filter(s -> s.matches("-?\\d+")).mapToInt(Integer::parseInt).toArray() instanceof int[] x && x.length > 0
                        && (Integer) Arrays.stream(x).map(Math::abs).max().getAsInt() instanceof Integer mx && (Integer) Arrays.stream(x).min().getAsInt() instanceof Integer mn
                        && (Double) (-x.length * Math.log(2.0 * Math.max(1, mx) + 1)) instanceof Double uni
                        && (Double) IntStream.rangeClosed(Math.max(1, -mn), 1000).mapToDouble(p -> IntStream.range(0, x.length).mapToDouble(i -> (x[i] + p) * Math.log(p) - lf[x[i] + p]).sum() - (double) x.length * p).max().orElse(-1e18) instanceof Double poi
                                ? poi >= uni ? "poisson" : "uniform" : "uniform").collect(Collectors.joining("\n")) : "");
    }
}
