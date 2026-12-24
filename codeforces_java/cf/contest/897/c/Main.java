import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw
            && Long.valueOf(IntStream.range(0, raw.length).filter(i -> raw[i] > 44 && (i == 0 || raw[i - 1] < 45)).count() + 1) instanceof Long tc
            && new long[tc.intValue() + 1] instanceof long[] t && new long[4] instanceof long[] st
            && IntStream.range(0, raw.length + 1).filter(i -> Integer.valueOf(i < raw.length ? raw[i] : 32) instanceof Integer c
                && (c > 47 ? (st[0] = st[0] * 10 + c - 48) + (st[1] = 1) : c == 45 ? (st[2] = 1) : st[1] == 1 ? (t[(int) st[3]++] = st[2] == 1 ? -st[0] : st[0]) + (st[0] = 0) + (st[1] = 0) + (st[2] = 0) : 0) < 0).count() >= 0
            && Integer.valueOf((int) t[0]) instanceof Integer q
            && "What are you doing at the end of the world? Are you busy? Will you save us?" instanceof String f0
            && "What are you doing while sending \"" instanceof String A && "\"? Are you busy? Will you send \"" instanceof String B && "\"?" instanceof String C
            && Long.valueOf(2000000000000000000L) instanceof Long cap && new long[100001] instanceof long[] lens && (lens[0] = f0.length()) > 0
            && IntStream.rangeClosed(1, 100000).filter(i -> (lens[i] = Math.min(cap, A.length() + B.length() + C.length() + 2 * lens[i - 1])) < 0).count() >= 0
            && new long[3] instanceof long[] s && new StringBuilder() instanceof StringBuilder sb
            && IntStream.range(0, q).filter(i -> (s[1] = t[1 + 2 * i]) + (s[0] = t[2 + 2 * i]) + (s[2] = 0) >= 0
                && IntStream.range(0, (int) s[1] + 2).anyMatch(z -> s[1] == 0 ? (s[2] = s[0] <= f0.length() ? f0.charAt((int) s[0] - 1) : '.') > 0
                    : s[0] > lens[(int) s[1]] ? (s[2] = '.') > 0
                    : s[0] <= A.length() ? (s[2] = A.charAt((int) s[0] - 1)) > 0
                    : s[0] <= A.length() + lens[(int) s[1] - 1] ? (s[0] -= A.length()) + (s[1]--) < 0
                    : s[0] <= A.length() + lens[(int) s[1] - 1] + B.length() ? (s[2] = B.charAt((int) (s[0] - A.length() - lens[(int) s[1] - 1]) - 1)) > 0
                    : s[0] <= A.length() + 2 * lens[(int) s[1] - 1] + B.length() ? (s[0] -= A.length() + lens[(int) s[1] - 1] + B.length()) + (s[1]--) < 0
                    : (s[2] = C.charAt((int) (s[0] - A.length() - 2 * lens[(int) s[1] - 1] - B.length()) - 1)) > 0)
                && sb.append((char) s[2]).length() < 0).count() >= 0
            ? sb : "");
    }
}
