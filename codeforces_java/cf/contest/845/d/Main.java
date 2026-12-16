import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0

                && (Integer) o[0] instanceof Integer n && new int[n + 1] instanceof int[] lim
                && new int[6] instanceof int[] w
                && IntStream.range(0, n).allMatch(i -> (Integer) o[1 + w[0]] instanceof Integer ty
                        && (ty == 1 ? (w[1] = o[2 + w[0]]) > 0 && (w[0] += 2) > 0
                                && (IntStream.range(0, n + 1).anyMatch(z -> w[2] == 0 || lim[w[2] - 1] >= w[1] || (--w[2] >= 0 && ++w[4] > 0) && false) || true)
                                : ty == 3 ? (w[0] += 2) > 0 && (o[w[0]] < w[1] ? ++w[4] > 0 : (lim[w[2]++] = o[w[0]]) > 0)
                                : (w[0] += 1) > 0 && (ty == 2 ? (w[4] += w[3]) >= 0 && (w[3] = 0) == 0 : ty == 4 ? (w[3] = 0) == 0 : ty == 5 ? (w[2] = 0) == 0 : ++w[3] > 0)))
                ? w[4] : "");
    }
}
