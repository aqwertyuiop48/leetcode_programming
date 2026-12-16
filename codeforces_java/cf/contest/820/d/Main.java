import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new StringTokenizer(new String(System.in.readAllBytes())) instanceof StringTokenizer tk && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer n
                && IntStream.range(0, n).map(i -> Integer.parseInt(tk.nextToken())).toArray() instanceof int[] p && new int[2 * n + 3] instanceof int[] cnt
                && new long[]{IntStream.range(0, n).mapToLong(i -> Math.abs(p[i] - i - 1)).sum(), IntStream.range(0, n).filter(i -> p[i] > i + 1).count(), IntStream.range(0, n).filter(i -> p[i] <= i + 1).count(), 0, 0} instanceof long[] s
                && (s[3] = s[0]) >= 0
                && IntStream.range(0, n).allMatch(i -> p[i] <= i + 1 || ++cnt[p[i] - i - 1] > 0)
                && IntStream.range(1, n).allMatch(k -> (Integer) p[n - k] instanceof Integer v
                        && (s[0] -= n - v) < Long.MIN_VALUE + 5 == false && --s[2] < Long.MIN_VALUE + 5 == false && (s[0] += s[2] - s[1]) < Long.MIN_VALUE + 5 == false
                        && (s[1] -= cnt[k]) < Long.MIN_VALUE + 5 == false && (s[2] += cnt[k]) < Long.MIN_VALUE + 5 == false
                        && (s[0] += v - 1) < Long.MIN_VALUE + 5 == false && (v > 1 ? ++s[1] > 0 && ++cnt[k + v - 1] > 0 : ++s[2] > 0)
                        && (s[0] < s[3] ? (s[3] = s[0]) >= 0 && (s[4] = k) > 0 : true))
                ? s[3] + " " + s[4] : "");
    }
}
