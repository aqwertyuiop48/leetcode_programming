import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && (Integer) (n / 2) instanceof Integer h1 && (Integer) (n - n / 2) instanceof Integer h2
                && new long[1 << h1] instanceof long[] sa && new long[1 << h2] instanceof long[] sb
                && IntStream.range(0, h1).mapToLong(e -> IntStream.range(0, 1 << e).mapToLong(i -> sa[(1 << e) + i] = (sa[i] + o[2 + e]) % m).sum()).sum() >= 0
                && IntStream.range(0, h2).mapToLong(e -> IntStream.range(0, 1 << e).mapToLong(i -> sb[(1 << e) + i] = (sb[i] + o[2 + h1 + e]) % m).sum()).sum() >= 0
                && Arrays.stream(sb).sorted().toArray() instanceof long[] bs
                ? (Object) Arrays.stream(sa).map(x -> Math.max((x + bs[bs.length - 1]) % m, (Integer) Arrays.binarySearch(bs, m - 1 - x) instanceof Integer ix ? x + bs[ix >= 0 ? ix : -ix - 2] : 0)).max().getAsLong() : "");
    }
}
