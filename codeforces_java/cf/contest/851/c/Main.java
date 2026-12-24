import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 2] instanceof long[] o && new long[4] instanceof long[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) + (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[(int) st[0]++] = st[3] == 1 ? -st[1] : st[1]) + (st[1] = 0) + (st[2] = 0) + (st[3] = 0)) < 0).count() >= 0
                && (Integer) (int) o[0] instanceof Integer n
                && (n > 11 ? new int[0] : IntStream.range(0, n).filter(i -> IntStream.range(0, n).filter(j -> j != i).allMatch(j -> IntStream.range(j + 1, n).filter(k -> k != i).allMatch(k -> IntStream.range(0, 5).mapToLong(d -> (o[1 + 5 * j + d] - o[1 + 5 * i + d]) * (o[1 + 5 * k + d] - o[1 + 5 * i + d])).sum() <= 0))).toArray()) instanceof int[] g
                ? g.length + "\n" + Arrays.stream(g).mapToObj(i -> "" + (i + 1)).collect(Collectors.joining("\n")) : "");
    }
}
