import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Long) sc.nextLong() instanceof Long k && (Integer) sc.nextInt() instanceof Integer a0 && (Integer) sc.nextInt() instanceof Integer b0
                && IntStream.range(0, 18).map(i -> sc.nextInt()).toArray() instanceof int[] t
                && new int[14] instanceof int[] sa && new int[14] instanceof int[] sb && new long[15] instanceof long[] ca && new long[15] instanceof long[] cb && (sa[0] = a0) + (sb[0] = b0) > 0
                && IntStream.range(0, 13).map(i -> (sa[i + 1] = t[3 * (sa[i] - 1) + sb[i] - 1]) + (sb[i + 1] = t[9 + 3 * (sa[i] - 1) + sb[i] - 1])
                    + (int) ((ca[i + 1] = ca[i] + ((sa[i] == 3 && sb[i] == 2) || (sa[i] == 2 && sb[i] == 1) || (sa[i] == 1 && sb[i] == 3) ? 1 : 0))
                    + (cb[i + 1] = cb[i] + ((sb[i] == 3 && sa[i] == 2) || (sb[i] == 2 && sa[i] == 1) || (sb[i] == 1 && sa[i] == 3) ? 1 : 0)))).sum() >= 0
                && (Integer) IntStream.range(1, 13).filter(x -> IntStream.range(0, x).anyMatch(u -> sa[u] == sa[x] && sb[u] == sb[x])).findFirst().getAsInt() instanceof Integer t2
                && (Integer) IntStream.range(0, t2).filter(u -> sa[u] == sa[t2] && sb[u] == sb[t2]).findFirst().getAsInt() instanceof Integer c
                ? k <= t2 ? ca[(int) (long) k] + " " + cb[(int) (long) k]
                : (ca[c] + (k - c) / (t2 - c) * (ca[t2] - ca[c]) + ca[c + (int) ((k - c) % (t2 - c))] - ca[c]) + " " + (cb[c] + (k - c) / (t2 - c) * (cb[t2] - cb[c]) + cb[c + (int) ((k - c) % (t2 - c))] - cb[c]) : "");
    }
}
