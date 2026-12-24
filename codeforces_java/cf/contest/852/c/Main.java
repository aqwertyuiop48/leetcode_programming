import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 2] instanceof long[] o && new long[4] instanceof long[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) + (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[(int) st[0]++] = st[3] == 1 ? -st[1] : st[1]) + (st[1] = 0) + (st[2] = 0) + (st[3] = 0)) < 0).count() >= 0
                && (Integer) (int) o[0] instanceof Integer n
                && IntStream.range(0, n).boxed().sorted(Comparator.comparingLong(k -> o[1 + k] + o[1 + (k + 1) % n])).mapToInt(k -> k).toArray() instanceof int[] idx
                && new int[n] instanceof int[] r && IntStream.range(0, n).allMatch(k -> (r[idx[k]] = k) >= 0)
                ? Arrays.stream(r).mapToObj(String::valueOf).collect(Collectors.joining(" ")) : "");
    }
}
