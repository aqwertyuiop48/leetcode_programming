import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && (Integer) Integer.parseInt(t[0]) instanceof Integer n
                && new long[]{System.nanoTime()} instanceof long[] t0 && IntStream.iterate(0, z -> System.nanoTime() - t0[0] < 1100000000L, z -> z).count() >= 0
                ? IntStream.range(0, n).map(i -> Integer.parseInt(t[1 + i])).sorted().mapToObj(String::valueOf).collect(Collectors.joining(" ")) : "");
    }
}
