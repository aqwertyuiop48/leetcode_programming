import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && (Integer) Integer.parseInt(t[0]) instanceof Integer n
                && IntStream.range(0, 4).mapToDouble(i -> Double.parseDouble(t[1 + i])).toArray() instanceof double[] rc && new double[]{0, 1e9} instanceof double[] lr
                && IntStream.range(0, 2 * n).allMatch(z -> (Integer) (z / 2) instanceof Integer i && (Integer) (z % 2) instanceof Integer d
                        && (Double) Double.parseDouble(t[5 + 4 * i + d]) instanceof Double pp && (Double) Double.parseDouble(t[7 + 4 * i + d]) instanceof Double vv
                        && (Double) rc[d] instanceof Double lo && (Double) rc[d + 2] instanceof Double hi
                        && (Math.abs(vv) < 1e-12 ? (pp > lo && pp < hi) || (lr[0] = 1) + (lr[1] = 0) >= 0
                                : (lr[0] = Math.max(lr[0], Math.min((lo - pp) / vv, (hi - pp) / vv))) <= 1e18 && (lr[1] = Math.min(lr[1], Math.max((lo - pp) / vv, (hi - pp) / vv))) <= 1e18))
                ? (lr[0] >= lr[1] - 1e-12 ? "-1" : String.format("%.20f", lr[0])) : "");
    }
}
