import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer k && new long[16384] instanceof long[] c && IntStream.range(0, n).allMatch(i -> ++c[o[2 + i]] > 0)
                && IntStream.range(0, 16384).filter(x -> Integer.bitCount(x) == k).toArray() instanceof int[] ms
                ? k == 0 ? Arrays.stream(c).map(x -> x * (x - 1) / 2).sum() : IntStream.range(0, 16384).filter(v -> c[v] > 0).mapToLong(v -> Arrays.stream(ms).mapToLong(mk -> c[v ^ mk]).sum() * c[v]).sum() / 2 : "");
    }
}
