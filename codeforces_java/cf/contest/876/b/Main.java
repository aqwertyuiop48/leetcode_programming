import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] r0 && Arrays.copyOf(r0, r0.length + 1) instanceof byte[] raw
            && new long[raw.length / 2 + 2] instanceof long[] v && new long[]{-1, 0, 0} instanceof long[] cur
            && IntStream.range(0, raw.length).map(i -> raw[i] >= 48 ? (int) (cur[0] = (cur[0] < 0 ? 0 : cur[0]) * 10 + raw[i] - 48) : raw[i] == 45 ? (int) (cur[2] = 1) : cur[0] < 0 ? 0 : (int) (v[(int) cur[1]++] = cur[2] > 0 ? -cur[0] : cur[0]) + (int) (cur[0] = -1) + (int) (cur[2] = 0)).sum() * 0 == 0
            && Integer.valueOf((int) v[0]) instanceof Integer n && Integer.valueOf((int) v[1]) instanceof Integer k && Integer.valueOf((int) v[2]) instanceof Integer m
            && new int[m] instanceof int[] c && IntStream.range(0, n).map(i -> c[(int) (v[3 + i] % m)]++).sum() * 0 == 0
            && Integer.valueOf(IntStream.range(0, m).filter(r -> c[r] >= k).findFirst().orElse(-1)) instanceof Integer r
            ? (r < 0 ? "No" : "Yes\n" + IntStream.range(0, n).filter(i -> v[3 + i] % m == r).limit(k).mapToObj(i -> String.valueOf(v[3 + i])).collect(Collectors.joining(" "))) : "");
    }
}
