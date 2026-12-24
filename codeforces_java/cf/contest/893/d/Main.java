import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw
            && Long.valueOf(IntStream.range(0, raw.length).filter(i -> raw[i] > 44 && (i == 0 || raw[i - 1] < 45)).count() + 1) instanceof Long tc
            && new long[tc.intValue() + 1] instanceof long[] t && new long[4] instanceof long[] st
            && IntStream.range(0, raw.length + 1).filter(i -> Integer.valueOf(i < raw.length ? raw[i] : 32) instanceof Integer c
                && (c > 47 ? (st[0] = st[0] * 10 + c - 48) + (st[1] = 1) : c == 45 ? (st[2] = 1) : st[1] == 1 ? (t[(int) st[3]++] = st[2] == 1 ? -st[0] : st[0]) + (st[0] = 0) + (st[1] = 0) + (st[2] = 0) : 0) < 0).count() >= 0
            && Integer.valueOf((int) t[0]) instanceof Integer n && Long.valueOf(t[1]) instanceof Long d && new long[]{0, 0, 0} instanceof long[] s
            ? (IntStream.range(0, n).allMatch(i -> Long.valueOf(t[2 + i]) instanceof Long a
                && (a == 0 ? (s[1] < 0 ? (s[2]++ + (s[0] = 0) + (s[1] = d)) >= 0 : (s[0] = Math.max(s[0], 0)) >= 0)
                    : ((s[0] += a) <= d && (s[1] = Math.min(s[1] + a, d)) > Long.MIN_VALUE))) ? s[2] : -1) : "");
    }
}
