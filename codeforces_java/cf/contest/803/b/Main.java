import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && new int[n] instanceof int[] d
                && IntStream.range(0, n).allMatch(i -> (d[i] = o[1 + i] == 0 ? 0 : i > 0 ? d[i - 1] + 1 : 1 << 28) >= 0)
                && IntStream.range(0, n).allMatch(t -> (Integer) (n - 1 - t) instanceof Integer i && (d[i] = Math.min(d[i], t > 0 ? d[i + 1] + 1 : 1 << 28)) >= 0)
                ? Arrays.stream(d).mapToObj(Integer::toString).collect(Collectors.joining(" ")) : "");
    }
}
