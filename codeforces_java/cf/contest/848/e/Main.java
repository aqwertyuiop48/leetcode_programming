
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && new long[Math.max(n, 30)] instanceof long[] s && new long[]{24L,4L,240L,204L,1316L,2988L,6720L,26200L,50248L,174280L,436904L,1140888L,3436404L,8348748L,24631232L,64575924L} instanceof long[] ini
                && IntStream.range(0, 16).allMatch(k -> (s[k] = ini[k]) >= 0)
                && IntStream.range(16, Math.max(n, 30)).allMatch(k -> (s[k] = (((4L) * s[k - 2] + (8L) * s[k - 3] + (-1L) * s[k - 4] + (16L) * s[k - 5] + (-10L) * s[k - 6] + (4L) * s[k - 7] + (-12L) * s[k - 8] + (-48L) * s[k - 9] + (26L) * s[k - 10] + (-44L) * s[k - 11] + (15L) * s[k - 12] + (-16L) * s[k - 13] + (-4L) * s[k - 14] + (-4L) * s[k - 15] + (-1L) * s[k - 16]) % 998244353L + 998244353L) % 998244353L) >= 0)
                ? (n < 3 ? 0L : s[n - 3]) : "");
    }
}
