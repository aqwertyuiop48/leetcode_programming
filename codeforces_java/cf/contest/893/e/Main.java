import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw
            && Long.valueOf(IntStream.range(0, raw.length).filter(i -> raw[i] > 44 && (i == 0 || raw[i - 1] < 45)).count() + 1) instanceof Long tc
            && new long[tc.intValue() + 1] instanceof long[] t && new long[4] instanceof long[] st
            && IntStream.range(0, raw.length + 1).filter(i -> Integer.valueOf(i < raw.length ? raw[i] : 32) instanceof Integer c
                && (c > 47 ? (st[0] = st[0] * 10 + c - 48) + (st[1] = 1) : c == 45 ? (st[2] = 1) : st[1] == 1 ? (t[(int) st[3]++] = st[2] == 1 ? -st[0] : st[0]) + (st[0] = 0) + (st[1] = 0) + (st[2] = 0) : 0) < 0).count() >= 0
            && Integer.valueOf((int) t[0]) instanceof Integer q && Integer.valueOf(1000010) instanceof Integer N && new int[N] instanceof int[] spf
            && IntStream.rangeClosed(2, 1000).filter(i -> spf[i] == 0 && IntStream.range(0, (N - 1 - i * i) / i + 1).filter(k -> spf[i * i + k * i] == 0 && (spf[i * i + k * i] = i) > 0).count() >= 0).count() >= 0
            && IntStream.range(2, N).filter(i -> spf[i] == 0 && (spf[i] = i) < 0).count() >= 0
            && new long[N] instanceof long[] pow2 && (pow2[0] = 1) > 0 && IntStream.range(1, N).filter(i -> (pow2[i] = pow2[i - 1] * 2 % 1000000007L) < 0).count() >= 0
            && IntStream.rangeClosed(0, 22).mapToLong(k -> k == 0 ? 0 : java.math.BigInteger.valueOf(k).modInverse(java.math.BigInteger.valueOf(1000000007L)).longValue()).toArray() instanceof long[] inv
            && new long[4] instanceof long[] s && new StringBuilder() instanceof StringBuilder sb
            && IntStream.range(0, q).filter(i -> Integer.valueOf((int) t[1 + 2 * i]) instanceof Integer x && Integer.valueOf((int) t[2 + 2 * i]) instanceof Integer y
                && (s[0] = x) + (s[1] = pow2[y - 1]) + (s[2] = 0) + (s[3] = 0) > 0
                && IntStream.range(0, 21).anyMatch(z -> s[0] == 1 || (Integer.valueOf(spf[(int) s[0]]) instanceof Integer p
                    && (s[3] = p == s[2] ? s[3] + 1 : 0) >= 0 && (s[2] = p) > 0
                    && (s[1] = s[1] * (y + s[3]) % 1000000007L * inv[(int) s[3] + 1] % 1000000007L) >= 0 && (s[0] /= p) > 0 && false)) | true
                && sb.append(s[1]).append('\n').length() < 0).count() >= 0
            ? sb : "");
    }
}
