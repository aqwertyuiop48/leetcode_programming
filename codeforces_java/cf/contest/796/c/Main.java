import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) IntStream.range(0, n).map(i -> o[1 + i]).max().getAsInt() instanceof Integer M
                && new int[n + 1] instanceof int[] cm && new int[n + 1] instanceof int[] cm1
                && IntStream.rangeClosed(1, n).allMatch(v -> o[v] == M ? ++cm[v] > 0 : o[v] == M - 1 ? ++cm1[v] > 0 : true)
                && IntStream.range(0, n - 1).allMatch(e -> (Integer) o[n + 1 + 2 * e] instanceof Integer u && (Integer) o[n + 2 + 2 * e] instanceof Integer v
                        && (o[v] == M ? ++cm[u] > 0 : o[v] == M - 1 ? ++cm1[u] > 0 : true) && (o[u] == M ? ++cm[v] > 0 : o[u] == M - 1 ? ++cm1[v] > 0 : true))
                && (Integer) (int) IntStream.rangeClosed(1, n).filter(v -> o[v] == M).count() instanceof Integer tM
                && (Integer) (int) IntStream.rangeClosed(1, n).filter(v -> o[v] == M - 1).count() instanceof Integer tM1
                ? (IntStream.rangeClosed(1, n).anyMatch(v -> o[v] == M && tM == 1 && cm1[v] == tM1) ? M
                        : IntStream.rangeClosed(1, n).anyMatch(v -> cm[v] == tM) ? M + 1 : M + 2) : "");
    }
}
