import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[1]) | (ps[1] = 0) | (ps[2] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer k && Arrays.stream(o, 2, 2 + n).sorted().toArray() instanceof int[] a && new int[n + 1] instanceof int[] dp && new int[3] instanceof int[] st
                && ((IntPredicate) (D -> (dp[0] = 1) == 1 && (st[0] = -1) < 0 && IntStream.rangeClosed(1, n).allMatch(i -> (i - k < 0 || dp[i - k] == 0 || (st[0] = i - k) >= 0) && (dp[i] = st[0] >= 0 && a[i - 1] - a[st[0]] <= D ? 1 : 0) >= 0) && dp[n] == 1)) instanceof IntPredicate ok
                && (st[1] = 0) == 0 && (st[2] = a[n - 1] - a[0]) >= 0
                && IntStream.range(0, 32).allMatch(z -> st[1] >= st[2] || ((Integer) ((st[1] + st[2]) >>> 1) instanceof Integer mid && (ok.test(mid) ? (st[2] = mid) >= 0 : (st[1] = mid + 1) > 0)))
                ? st[1] : "");
    }
}
