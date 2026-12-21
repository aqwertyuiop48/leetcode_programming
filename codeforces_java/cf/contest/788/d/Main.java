
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.print(new Scanner(System.in) instanceof Scanner sc && new IntBinaryOperator[1] instanceof IntBinaryOperator[] Q
                && (Q[0] = (x, y) -> System.out.printf("0 %d %d%n", x, y).checkError() ? 0
                        : (Integer) sc.nextInt() instanceof Integer v && (v >= 0 || IntStream.of(0).peek(z -> System.exit(0)).sum() >= 0) ? v : 0) != null
                && new int[20005] instanceof int[] s && new int[]{0, 0} instanceof int[] cnt && new int[200005] instanceof int[] stk
                && (Integer) (-100000000 + Q[0].applyAsInt(-100000000, -100000000)) instanceof Integer lo
                && (Integer) (100000000 - Q[0].applyAsInt(100000000, 100000000)) instanceof Integer hi
                && (s[cnt[0]++] = lo) <= 100000000 && (lo - hi == 0 || (s[cnt[0]++] = hi) <= 100000000)
                && (stk[cnt[1]++] = lo) <= 100000000 && (stk[cnt[1]++] = hi) <= 100000000
                && IntStream.iterate(0, z -> cnt[1] > 0, z -> z).allMatch(z -> (Integer) stk[--cnt[1]] instanceof Integer r && (Integer) stk[--cnt[1]] instanceof Integer l
                        && (r - l <= 1 || (Integer) (int) Math.floorDiv(l + (long) r, 2L) instanceof Integer m && (Integer) Q[0].applyAsInt(m, m) instanceof Integer d
                                && (Integer) (m - d > l ? (Q[0].applyAsInt(m - d, m - d) == 0 ? m - d : m + d < r ? m + d : -2000000000)
                                        : m + d < r ? (Q[0].applyAsInt(m + d, m + d) == 0 ? m + d : -2000000000) : -2000000000) instanceof Integer c
                                && (c == -2000000000 || (s[cnt[0]++] = c) <= 100000000 && (stk[cnt[1]++] = l) <= 100000000 && (stk[cnt[1]++] = c) <= 100000000
                                        && (stk[cnt[1]++] = c) <= 100000000 && (stk[cnt[1]++] = r) <= 100000000)))
                && Arrays.stream(s, 0, cnt[0]).sorted().toArray() instanceof int[] ss
                && new int[]{-100000000, ss[0] + 100000000} instanceof int[] best
                && (100000000 - ss[ss.length - 1] <= best[1] || (best[0] = 100000000) + (best[1] = 100000000 - ss[ss.length - 1]) >= 0)
                && IntStream.range(0, ss.length - 1).allMatch(i -> (ss[i + 1] - ss[i]) / 2 <= best[1] || (best[0] = (int) (((long) ss[i] + ss[i + 1]) / 2)) + (best[1] = (ss[i + 1] - ss[i]) / 2) >= -200000000)
                && Arrays.stream(ss).filter(v -> Q[0].applyAsInt(v, best[0]) == 0).toArray() instanceof int[] vert
                && Arrays.stream(ss).filter(v -> Q[0].applyAsInt(best[0], v) == 0).toArray() instanceof int[] horz
                ? "1 " + vert.length + " " + horz.length + "\n" + Arrays.stream(vert).mapToObj(String::valueOf).collect(Collectors.joining(" "))
                        + "\n" + Arrays.stream(horz).mapToObj(String::valueOf).collect(Collectors.joining(" ")) + "\n" : "");
    }
}
