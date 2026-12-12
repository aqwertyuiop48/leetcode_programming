import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && new long[]{0, 0, 0} instanceof long[] s
                ? IntStream.range(0, n - 1).mapToLong(i -> (Integer) Math.abs(o[2 + i] - o[1 + i]) instanceof Integer d
                        && (s[0] = Math.max(0, s[1]) + d) >= 0 && (s[1] = Math.max(0, s[2]) - d) <= Long.MAX_VALUE && (s[2] = s[0]) >= 0 ? Math.max(s[0], s[1]) : 0).max().orElse(0) : "");
    }
}
