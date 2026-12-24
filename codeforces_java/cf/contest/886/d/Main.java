import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new String(raw).trim().split("\\s+") instanceof String[] tk && (Integer) Integer.parseInt(tk[0]) instanceof Integer n
                && new int[26] instanceof int[] nx && new int[26] instanceof int[] pv && new int[26] instanceof int[] used && new int[1] instanceof int[] bad && new StringBuilder() instanceof StringBuilder sb
                && IntStream.range(0, 26).map(i -> (nx[i] = -1) + (pv[i] = -1)).sum() < 0
                && ((IntBinaryOperator) (a, b) -> ((nx[a] != -1 && nx[a] != b) || (pv[b] != -1 && pv[b] != a)) ? (bad[0] = 1) : ((nx[a] = b) + (pv[b] = a))) instanceof IntBinaryOperator edge
                && IntStream.rangeClosed(1, n).map(s -> IntStream.range(0, tk[s].length()).map(i -> (used[tk[s].charAt(i) - 97] = 1) + (i + 1 < tk[s].length() ? edge.applyAsInt(tk[s].charAt(i) - 97, tk[s].charAt(i + 1) - 97) : 0)).sum()).sum() >= 0
                && bad[0] == 0
                && IntStream.range(0, 26).filter(h -> used[h] == 1 && pv[h] == -1).map(h -> IntStream.iterate(h, x -> x >= 0, x -> nx[x]).map(x -> sb.append((char) (97 + x)).length()).sum()).sum() >= 0
                && sb.length() == IntStream.of(used).sum()
                ? sb : "NO");
    }
}
