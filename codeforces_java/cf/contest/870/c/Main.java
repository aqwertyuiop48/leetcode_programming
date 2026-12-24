import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(Arrays.stream(new String(System.in.readAllBytes()).trim().split("\\s+")).mapToLong(Long::parseLong).toArray() instanceof long[] v
            ? IntStream.range(1, 1 + (int) v[0]).mapToObj(i -> v[i] % 4 == 0 ? v[i] / 4
                : v[i] % 4 == 1 ? (v[i] < 9 ? -1 : (v[i] - 9) / 4 + 1)
                : v[i] % 4 == 2 ? (v[i] < 6 ? -1 : (v[i] - 6) / 4 + 1)
                : (v[i] < 15 ? -1 : (v[i] - 15) / 4 + 2)).map(String::valueOf).collect(Collectors.joining("\n"))
            : "");
    }
}
