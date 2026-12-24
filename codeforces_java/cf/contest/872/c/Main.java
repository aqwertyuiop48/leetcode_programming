import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] r0 && Arrays.copyOf(r0, r0.length + 1) instanceof byte[] raw
            && new long[raw.length / 2 + 2] instanceof long[] v && new long[]{-1, 0, 0} instanceof long[] cur
            && IntStream.range(0, raw.length).map(i -> raw[i] >= 48 ? (int) (cur[0] = (cur[0] < 0 ? 0 : cur[0]) * 10 + raw[i] - 48) : raw[i] == 45 ? (int) (cur[2] = 1) : cur[0] < 0 ? 0 : (int) (v[(int) cur[1]++] = cur[2] > 0 ? -cur[0] : cur[0]) + (int) (cur[0] = -1) + (int) (cur[2] = 0)).sum() * 0 == 0
            && Integer.valueOf((int) v[0]) instanceof Integer q
            ? Arrays.stream(v, 1, 1 + q).mapToObj(n -> n % 4 == 0 ? n / 4 : n % 4 == 1 ? (n >= 9 ? (n - 9) / 4 + 1 : -1) : n % 4 == 2 ? (n >= 6 ? (n - 6) / 4 + 1 : -1) : (n >= 15 ? (n - 15) / 4 + 2 : -1)).map(String::valueOf).collect(Collectors.joining("\n")) : "");
    }
}
