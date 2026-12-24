import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] r0 && Arrays.copyOf(r0, r0.length + 1) instanceof byte[] raw
            && new long[raw.length / 2 + 2] instanceof long[] v && new long[]{-1, 0} instanceof long[] cur
            && IntStream.range(0, raw.length).map(i -> raw[i] >= 48 ? (int) (cur[0] = (cur[0] < 0 ? 0 : cur[0]) * 10 + raw[i] - 48) : cur[0] < 0 ? 0 : (int) (v[(int) cur[1]++] = cur[0]) + (int) (cur[0] = -1)).sum() * 0 == 0
            && Integer.valueOf((int) v[0]) instanceof Integer n && Integer.valueOf((int) v[1]) instanceof Integer m
            && Long.valueOf(Arrays.stream(v, 2, 2 + n).min().getAsLong()) instanceof Long ma && Long.valueOf(Arrays.stream(v, 2 + n, 2 + n + m).min().getAsLong()) instanceof Long mb
            && Integer.valueOf(IntStream.range(1, 10).filter(d -> Arrays.stream(v, 2, 2 + n).anyMatch(x -> x == d) && Arrays.stream(v, 2 + n, 2 + n + m).anyMatch(x -> x == d)).findFirst().orElse(0)) instanceof Integer c
            ? (c > 0 ? c : Math.min(ma * 10 + mb, mb * 10 + ma)) : "");
    }
}
