import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && sc.next() instanceof String s && (Integer) s.length() instanceof Integer n
                && new byte[(n + 1) * n] instanceof byte[] lv && new int[n + 3] instanceof int[] c && s.toCharArray() instanceof char[] a
                && IntStream.rangeClosed(1, n).allMatch(len -> IntStream.range(0, n - len + 1).allMatch(i -> a[i] != a[i + len - 1] || len > 2 && lv[(len - 2) * n + i + 1] == 0
                        || (lv[len * n + i] = (byte) (len == 1 ? 1 : lv[(len / 2) * n + i] + 1)) > 0 && ++c[lv[len * n + i]] > 0))
                && IntStream.range(0, n).allMatch(t -> (c[n - t] += c[n - t + 1]) >= 0)
                ? IntStream.rangeClosed(1, n).mapToObj(k -> c[k] + "").collect(Collectors.joining(" ")) : "");
    }
}
