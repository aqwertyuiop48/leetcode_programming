import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n
                && IntStream.range(0, 2 * n).map(i -> o[1 + (i / 2) * 2 + i % 2] + i % 2).sorted().distinct().toArray() instanceof int[] pt
                && new int[pt.length + 1] instanceof int[] cv && new int[pt.length + 1] instanceof int[] pre
                && IntStream.range(0, n).map(i -> cv[Arrays.binarySearch(pt, o[1 + 2 * i])]++ - cv[Arrays.binarySearch(pt, o[2 + 2 * i] + 1)]--).asLongStream().sum() >= Long.MIN_VALUE
                && IntStream.range(1, pt.length).map(k -> cv[k] += cv[k - 1]).asLongStream().sum() >= Long.MIN_VALUE
                && IntStream.range(0, pt.length).map(k -> pre[k + 1] = pre[k] + (cv[k] == 1 ? 1 : 0)).asLongStream().sum() >= 0
                ? IntStream.range(0, n).filter(i -> pre[Arrays.binarySearch(pt, o[2 + 2 * i] + 1)] - pre[Arrays.binarySearch(pt, o[1 + 2 * i])] == 0).map(i -> i + 1).findFirst().orElse(-1) : "");
    }
}
