import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && n % 4 < 2
                && (Integer) (n / 4) instanceof Integer g && (Integer) (n % 4 == 1 ? 10 : 6) instanceof Integer T
                && new int[]{0, 0, 1, 0, 1, 0, 1, 2, 2, 3} instanceof int[] iex && new int[]{4, 1, 4, 2, 3, 3, 2, 4, 3, 4} instanceof int[] iey
                && new int[]{0, 0, 1, 0, 1, 2} instanceof int[] inx && new int[]{1, 2, 3, 3, 2, 3} instanceof int[] iny
                && new int[]{0, 1, 0, 1} instanceof int[] cx && new int[]{0, 1, 1, 0} instanceof int[] cy
                && new StringBuilder("YES\n") instanceof StringBuilder sb
                && IntStream.range(0, g).allMatch(gi -> IntStream.range(0, T).allMatch(t -> (Integer) (T == 10 ? iex[t] : inx[t]) instanceof Integer x && (Integer) (T == 10 ? iey[t] : iny[t]) instanceof Integer y
                        && sb.append(4 * gi + 1 + x).append(' ').append(y == 4 ? n : 4 * gi + 1 + y).append('\n') != null))
                && IntStream.range(0, g).allMatch(gi -> IntStream.range(gi + 1, g).allMatch(gj -> IntStream.range(0, 16).allMatch(t -> (Integer) (t / 4) instanceof Integer s && (Integer) (t % 4) instanceof Integer w
                        && sb.append(4 * gi + 1 + 2 * (s / 2) + cx[w]).append(' ').append(4 * gj + 1 + 2 * (s % 2) + cy[w]).append('\n') != null)))
                ? sb.toString() : "NO\n");
    }
}
