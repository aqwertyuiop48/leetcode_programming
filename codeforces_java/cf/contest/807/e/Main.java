import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 8] instanceof long[] o && new long[3] instanceof long[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0
                        : ps[2] == 1 && ((o[(int) ps[0]++] = ps[1]) | (ps[1] = 0) | (ps[2] = 0)) < 0).count() >= 0
                && (Integer) (int) o[0] instanceof Integer n && new int[44] instanceof int[] c && new int[44] instanceof int[] nd && new int[44] instanceof int[] ch
                && new int[44] instanceof int[] dd && new int[2] instanceof int[] av
                && IntStream.rangeClosed(1, n).allMatch(i -> (o[i] & (o[i] - 1)) == 0 ? ++c[Long.numberOfTrailingZeros(o[i])] > 0 : ++nd[63 - Long.numberOfLeadingZeros(o[i] - 1)] > 0)
                && IntStream.rangeClosed(1, c[0]).filter(t -> IntStream.range(0, 43).allMatch(i -> (ch[i] = i == 0 ? t : Math.min(ch[i - 1], c[i])) >= 0)
                        && IntStream.range(0, 44).allMatch(j -> (dd[j] = nd[j]) >= 0)
                        && IntStream.range(0, 43).allMatch(i -> (dd[Math.max(0, i - 1)] += c[i] - ch[i]) >= 0) && (av[0] = 0) == 0
                        && IntStream.range(0, 43).map(j -> 42 - j).allMatch(j -> (av[0] += ch[j] - ch[j + 1] - dd[j]) >= 0)).mapToObj(Integer::toString).collect(Collectors.joining(" ")) instanceof String res
                ? (res.isEmpty() ? "-1" : res) : "");
    }
}
