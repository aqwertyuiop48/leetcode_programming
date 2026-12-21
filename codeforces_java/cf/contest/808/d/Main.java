
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0
                        : ps[2] == 1 && ((o[ps[0]++] = ps[1]) | (ps[1] = 0) | (ps[2] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Long) IntStream.rangeClosed(1, n).mapToLong(i -> o[i]).sum() instanceof Long S
                ? (S % 2 == 0 && (Long) (S / 2) instanceof Long h && new HashSet<Integer>() instanceof HashSet<Integer> f && new HashSet<Integer>() instanceof HashSet<Integer> g && new long[2] instanceof long[] pr
                        && (IntStream.range(0, 2 * n).anyMatch(z -> z < n ? (f.add(o[z + 1]) || true) && (pr[0] += o[z + 1]) > 0 && (pr[0] == h || pr[0] - h <= 1000000000L && pr[0] > h && f.contains((int) (pr[0] - h)))
                                : (z == n ? (pr[0] = 0) == 0 : true) && (g.add(o[2 * n - z]) || true) && (pr[0] += o[2 * n - z]) > 0 && (pr[0] == h || pr[0] - h <= 1000000000L && pr[0] > h && g.contains((int) (pr[0] - h))))) ? "YES" : "NO") : "");
    }
}
