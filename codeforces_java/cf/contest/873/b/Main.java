import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] r0 && Arrays.copyOf(r0, r0.length + 1) instanceof byte[] raw
            && new long[raw.length / 2 + 2] instanceof long[] v && new long[]{-1, 0, 0} instanceof long[] cur
            && IntStream.range(0, raw.length).map(i -> raw[i] >= 48 ? (int) (cur[0] = (cur[0] < 0 ? 0 : cur[0]) * 10 + raw[i] - 48) : raw[i] == 45 ? (int) (cur[2] = 1) : cur[0] < 0 ? 0 : (int) (v[(int) cur[1]++] = cur[2] > 0 ? -cur[0] : cur[0]) + (int) (cur[0] = -1) + (int) (cur[2] = 0)).sum() * 0 == 0
            && Integer.valueOf((int) v[0]) instanceof Integer n
            && Integer.valueOf(IntStream.range(0, raw.length).filter(i -> raw[i] == 10).findFirst().getAsInt() + 1) instanceof Integer s
            && IntStream.range(0, 2 * n + 1).map(i -> -1).toArray() instanceof int[] first && (first[n] = 0) == 0 && new int[2] instanceof int[] st
            && IntStream.rangeClosed(1, n).map(i -> ((st[0] += (raw[s + i - 1] == 49 ? 1 : -1)) * 0 + (first[st[0] + n] < 0 ? (first[st[0] + n] = i) : (st[1] = Math.max(st[1], i - first[st[0] + n])))) * 0).sum() == 0
            ? st[1] : "");
    }
}
