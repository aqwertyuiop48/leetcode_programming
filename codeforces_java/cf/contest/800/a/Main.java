
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer p
                ? IntStream.range(0, n).mapToLong(i -> o[2 + 2 * i]).sum() <= p ? "-1"
                    : String.format("%.10f", IntStream.range(0, 100).mapToObj(z -> 0).reduce(new double[]{0, 1e11}, (lh, z) -> (Double) ((lh[0] + lh[1]) / 2) instanceof Double mid
                        && IntStream.range(0, n).mapToDouble(i -> Math.max(0, o[2 + 2 * i] * mid - o[3 + 2 * i])).sum() <= p * mid ? new double[]{mid, lh[1]} : new double[]{lh[0], (lh[0] + lh[1]) / 2}, (x, y) -> x)[0]) : "");
    }
}
