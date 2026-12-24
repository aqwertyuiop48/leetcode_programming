import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 8] instanceof long[] o && new long[3] instanceof long[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : ps[2] == 1 && ((o[(int) ps[0]++] = ps[1]) | (ps[1] = 0) | (ps[2] = 0)) < 0).count() >= 0
                && (Long) o[0] instanceof Long n && (Integer) (int) o[1] instanceof Integer m && (Long) o[2] instanceof Long a && (Long) o[3] instanceof Long d && new long[]{0, -1, 1} instanceof long[] st
                && IntStream.rangeClosed(0, m).allMatch(i -> (Long) (i < m ? o[4 + i] : Long.MAX_VALUE) instanceof Long t && (Long) Math.min(n, t / a) instanceof Long K && (Long) Math.max(st[2], st[1] / a + 1) instanceof Long k1 && (Long) (d / a + 1) instanceof Long step
                        && (k1 > K || ((st[0] += (K - k1) / step + 1) > 0 && (st[1] = a * (k1 + (K - k1) / step * step) + d) > 0)) && (st[2] = Math.max(st[2], K + 1)) > 0
                        && (i >= m || t <= st[1] || ((st[0] += 1) > 0 && (st[1] = t + d) > 0)))
                ? st[0] : "");
    }
}
