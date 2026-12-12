import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && Arrays.stream(t).mapToLong(Long::parseLong).toArray() instanceof long[] v
                && (Long) v[0] instanceof Long ts && (Long) v[1] instanceof Long tf && (Long) v[2] instanceof Long tt && (Integer) (int) v[3] instanceof Integer n
                && new long[]{ts, Long.MAX_VALUE, -1} instanceof long[] s
                ? IntStream.range(0, n).allMatch(i -> (Long) v[4 + i] instanceof Long a && (a > s[0] ? (s[0] + tt <= tf && (s[2] = s[0]) >= 0) && false
                        : (s[0] + tt > tf || s[0] - (a - 1) >= s[1] || (s[1] = s[0] - (a - 1)) >= 0 && (s[2] = a - 1) >= 0 || true) && (s[0] = Math.max(s[0], a) + tt) > 0))
                    ? (s[0] + tt <= tf ? s[0] : s[2]) : s[2] : "");
    }
}
