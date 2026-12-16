import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n
                && (Long) IntStream.rangeClosed(1, n).filter(i -> o[i] != o[n + i]).count() instanceof Long d
                && (Integer) IntStream.rangeClosed(1, n).map(i -> o[i]).sum() instanceof Integer sa
                && ((IntUnaryOperator) i -> d == 2 ? o[n + i] : n * (n + 1) / 2 - (sa - o[i])) instanceof IntUnaryOperator val
                && (Integer) IntStream.rangeClosed(1, n).filter(i -> o[i] != o[n + i] && IntStream.rangeClosed(1, n).map(k -> k == i ? val.applyAsInt(i) : o[k]).distinct().count() == n).findFirst().getAsInt() instanceof Integer pos
                ? IntStream.rangeClosed(1, n).mapToObj(k -> String.valueOf(k == pos ? val.applyAsInt(pos) : o[k])).collect(Collectors.joining(" ")) : "");
    }
}
