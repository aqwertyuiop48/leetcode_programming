import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] r0 && Arrays.copyOf(r0, r0.length + 1) instanceof byte[] raw
            && new long[raw.length / 2 + 2] instanceof long[] v && new long[]{-1, 0, 0} instanceof long[] cur
            && IntStream.range(0, raw.length).map(i -> raw[i] >= 48 ? (int) (cur[0] = (cur[0] < 0 ? 0 : cur[0]) * 10 + raw[i] - 48) : raw[i] == 45 ? (int) (cur[2] = 1) : cur[0] < 0 ? 0 : (int) (v[(int) cur[1]++] = cur[2] > 0 ? -cur[0] : cur[0]) + (int) (cur[0] = -1) + (int) (cur[2] = 0)).sum() * 0 == 0
            && Integer.valueOf((int) v[0]) instanceof Integer n && Integer.valueOf((int) v[1]) instanceof Integer m && Integer.valueOf((int) v[2]) instanceof Integer k
            && IntStream.range(0, m).mapToLong(j -> IntStream.range(0, n).filter(i -> v[3 + i * m + j] == 1).mapToLong(i -> 1000L * IntStream.range(i, Math.min(n, i + k)).filter(r -> v[3 + r * m + j] == 1).count() - IntStream.range(0, i).filter(r -> v[3 + r * m + j] == 1).count()).max().orElse(0)).toArray() instanceof long[] key
            ? Arrays.stream(key).map(x -> (x + 999) / 1000).sum() + " " + Arrays.stream(key).map(x -> (x + 999) / 1000 * 1000 - x).sum() : "");
    }
}
