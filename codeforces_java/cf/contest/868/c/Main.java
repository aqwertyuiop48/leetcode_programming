import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(Arrays.stream(new String(System.in.readAllBytes()).trim().split("\\s+")).mapToInt(Integer::parseInt).toArray() instanceof int[] d
            && new boolean[16] instanceof boolean[] has
            && IntStream.range(0, d[0]).filter(i -> has[IntStream.range(0, d[1]).map(j -> d[2 + i * d[1] + j] << j).sum()] = true).count() >= 0
            ? (IntStream.range(0, 16).anyMatch(x -> has[x] && IntStream.range(0, 16).anyMatch(y -> has[y] && (x & y) == 0)) ? "YES" : "NO")
            : "");
    }
}
