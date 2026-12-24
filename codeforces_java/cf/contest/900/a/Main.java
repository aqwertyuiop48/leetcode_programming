import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(Arrays.stream(new String(System.in.readAllBytes()).trim().split("\\s+")).mapToInt(Integer::parseInt).toArray() instanceof int[] v
            && Integer.valueOf(v[0]) instanceof Integer n
            && Long.valueOf(IntStream.range(0, n).filter(i -> v[1 + 2 * i] > 0).count()) instanceof Long p
            ? p <= 1 || n - p <= 1 ? "Yes" : "No" : "");
    }
}
