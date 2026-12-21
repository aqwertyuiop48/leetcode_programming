
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer a && (Integer) sc.nextInt() instanceof Integer b && (Integer) sc.nextInt() instanceof Integer l && (Integer) sc.nextInt() instanceof Integer r
                && (Integer) (2 * (a + b)) instanceof Integer P && new int[a + P] instanceof int[] s
                && IntStream.range(0, a + P).allMatch(p -> p < a ? (s[p] = p) >= 0
                        : true
 && ((p - a) % (a + b) < b ? (s[p] = s[a + (p - a) / (a + b) * (a + b) - 1]) >= 0
                                        : (s[p] = IntStream.range(0, 64).filter(v -> IntStream.range(p - (p - a) % (a + b) + b - a, p - (p - a) % (a + b) + b).noneMatch(i -> s[i] == v)).skip((p - a) % (a + b) - b).findFirst().getAsInt()) >= 0))
                ? IntStream.rangeClosed(l - 1, Math.min(r - 1, Math.max(l - 1, a) + P - 1)).map(p -> s[p < a ? p : a + (p - a) % P]).distinct().count() : "");
    }
}
