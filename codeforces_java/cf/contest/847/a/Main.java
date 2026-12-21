
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && new int[n + 2] instanceof int[] l && new int[n + 2] instanceof int[] r && new int[2] instanceof int[] t
                && IntStream.rangeClosed(1, n).allMatch(i -> (l[i] = o[2 * i - 1]) >= 0 && (r[i] = o[2 * i]) >= 0)
                && IntStream.rangeClosed(1, n).allMatch(i -> l[i] != 0 || (t[1] = i) > 0
                        && (IntStream.range(0, n).anyMatch(z -> !(r[t[1]] != 0 && (t[1] = r[t[1]]) > 0)) || true)
                        && (t[0] == 0 || (r[t[0]] = i) > 0 && (l[i] = t[0]) > 0) && (t[0] = t[1]) > 0)
                ? IntStream.rangeClosed(1, n).mapToObj(i -> l[i] + " " + r[i]).collect(Collectors.joining("\n")) : "");
    }
}
