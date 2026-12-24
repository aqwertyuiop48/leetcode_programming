import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(Arrays.stream(new String(System.in.readAllBytes()).trim().split("\\s+")).mapToInt(Integer::parseInt).toArray() instanceof int[] v
            && Arrays.stream(v, 2, 2 + v[0]).toArray() instanceof int[] a
            && Arrays.stream(v, 2 + v[0], 2 + v[0] + v[1]).toArray() instanceof int[] b
            ? String.valueOf(IntStream.rangeClosed(1, 9).filter(d -> Arrays.stream(a).anyMatch(x -> x == d) && Arrays.stream(b).anyMatch(x -> x == d)).findFirst().orElse(
                Math.min(Arrays.stream(a).min().getAsInt() * 10 + Arrays.stream(b).min().getAsInt(), Arrays.stream(b).min().getAsInt() * 10 + Arrays.stream(a).min().getAsInt())))
            : "");
    }
}
