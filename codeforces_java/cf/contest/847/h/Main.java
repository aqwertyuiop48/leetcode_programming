
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && new long[n + 2] instanceof long[] lv && new long[n + 2] instanceof long[] rv && new long[n + 2] instanceof long[] lc && new long[n + 2] instanceof long[] rc
                && IntStream.rangeClosed(1, n).allMatch(i -> (lv[i] = Math.max(o[i], lv[i - 1] + 1)) > 0 && (lc[i] = lc[i - 1] + lv[i] - o[i]) >= 0)
                && IntStream.rangeClosed(1, n).map(i -> n + 1 - i).allMatch(i -> (rv[i] = Math.max(o[i], rv[i + 1] + 1)) > 0 && (rc[i] = rc[i + 1] + rv[i] - o[i]) >= 0)
                ? IntStream.rangeClosed(1, n).mapToLong(i -> lc[i - 1] + rc[i + 1] + Math.max(o[i], Math.max(lv[i - 1], rv[i + 1]) + 1) - o[i]).min().getAsLong() : "");
    }
}
