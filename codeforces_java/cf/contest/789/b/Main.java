import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && (Long) Long.parseLong(t[0]) instanceof Long b && (Long) Long.parseLong(t[1]) instanceof Long q
                && (Long) Long.parseLong(t[2]) instanceof Long l && (Integer) Integer.parseInt(t[3]) instanceof Integer m
                && IntStream.range(0, m).mapToObj(i -> Long.parseLong(t[4 + i])).collect(Collectors.toSet()) instanceof Set<Long> bad
                && new long[]{b, 0, 0, 0} instanceof long[] s
                && (IntStream.range(0, 200).allMatch(i -> Math.abs(s[0]) > l ? (s[3] = 1) > 0 && false
                        : (bad.contains(s[0]) ? true : (s[1] += i < 100 ? 1 : 0) + (s[2] += i >= 100 ? 1 : 0) >= 0) && (s[0] *= q) <= Long.MAX_VALUE || true) || true)
                ? (s[3] == 1 ? s[1] + s[2] : s[2] > 0 ? "inf" : s[1]) : "");
    }
}
