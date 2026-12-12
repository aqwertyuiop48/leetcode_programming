import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && new int[m] instanceof int[] run && new int[n + 1] instanceof int[] best
                && IntStream.range(0, n).allMatch(i -> (best[i + 1] = IntStream.range(0, m).map(j -> run[j] = i > 0 && o[2 + i * m + j] >= o[2 + (i - 1) * m + j] ? run[j] : i + 1).min().getAsInt()) > 0)
                ? IntStream.range(0, o[2 + n * m]).mapToObj(k -> best[o[4 + n * m + 2 * k]] <= o[3 + n * m + 2 * k] ? "Yes" : "No").collect(Collectors.joining("\n")) : "");
    }
}
