import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw
            && Long.valueOf(IntStream.range(0, raw.length).filter(i -> raw[i] > 44 && (i == 0 || raw[i - 1] < 45)).count() + 1) instanceof Long tc
            && new long[tc.intValue() + 1] instanceof long[] t && new long[4] instanceof long[] st
            && IntStream.range(0, raw.length + 1).filter(i -> Integer.valueOf(i < raw.length ? raw[i] : 32) instanceof Integer c
                && (c > 47 ? (st[0] = st[0] * 10 + c - 48) + (st[1] = 1) : c == 45 ? (st[2] = 1) : st[1] == 1 ? (t[(int) st[3]++] = st[2] == 1 ? -st[0] : st[0]) + (st[0] = 0) + (st[1] = 0) + (st[2] = 0) : 0) < 0).count() >= 0
            && Integer.valueOf((int) t[0]) instanceof Integer n && new long[2 * n + 1] instanceof long[] p
            && IntStream.range(0, 2 * n).filter(i -> (p[i + 1] = p[i] + t[1 + i % n]) < 0).count() >= 0
            ? IntStream.range(0, n).map(i -> IntStream.rangeClosed(0, n).map(l -> (int) Math.abs(360 - 2 * (p[i + l] - p[i]))).min().getAsInt()).min().getAsInt() : "");
    }
}
