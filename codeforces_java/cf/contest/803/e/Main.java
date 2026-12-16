import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] tk && (Integer) Integer.parseInt(tk[0]) instanceof Integer n
                && (Integer) Integer.parseInt(tk[1]) instanceof Integer k && tk[2].toCharArray() instanceof char[] s
                && (Integer) (2 * k + 1) instanceof Integer w && new boolean[(n + 1) * w] instanceof boolean[] f
                && (f[n * w] = true) && (f[n * w + w - 1] = true)
                && IntStream.range(0, n).allMatch(t -> (Integer) (n - 1 - t) instanceof Integer i
                        && IntStream.range(1, w - 1).allMatch(d -> (f[i * w + d] = (s[i] == 'W' || s[i] == '?') && f[(i + 1) * w + d + 1] || (s[i] == 'L' || s[i] == '?') && f[(i + 1) * w + d - 1] || (s[i] == 'D' || s[i] == '?') && f[(i + 1) * w + d]) || true))
                && new int[]{k} instanceof int[] cur && new char[n] instanceof char[] res
                && f[k]
                && IntStream.range(0, n).allMatch(i -> (s[i] == 'W' || s[i] == '?') && f[(i + 1) * w + cur[0] + 1] ? (res[i] = 'W') == 'W' && ++cur[0] > 0
                        : (s[i] == 'L' || s[i] == '?') && f[(i + 1) * w + cur[0] - 1] ? (res[i] = 'L') == 'L' && --cur[0] > 0 || true
                        : (res[i] = 'D') == 'D')
                ? new String(res) : "NO");
    }
}
