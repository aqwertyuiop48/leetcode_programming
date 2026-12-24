import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer a && (Integer) sc.nextInt() instanceof Integer b && (Integer) sc.nextInt() instanceof Integer f && (Integer) sc.nextInt() instanceof Integer k
                && new int[]{b, 0, 0} instanceof int[] s
                && (IntStream.range(0, k).allMatch(i -> (Integer) ((i & 1) == 0 ? f : a - f) instanceof Integer d1 && (Integer) (a - d1) instanceof Integer d2 && s[0] >= d1 && (s[0] -= d1) >= 0
                    && (s[0] < (i == k - 1 ? d2 : 2 * d2) ? (s[0] = b) + (s[1]++) >= 0 : s[0] >= 0) && s[0] >= d2 && (s[0] -= d2) >= 0) || (s[2] = 1) == 1)
                ? s[2] == 1 ? -1 : s[1] : "");
    }
}
