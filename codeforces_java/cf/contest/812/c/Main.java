import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Long) (long) o[1] instanceof Long S
                && ((IntToLongFunction) k -> IntStream.rangeClosed(1, n).mapToLong(i -> o[1 + i] + (long) i * k).sorted().limit(k).sum()) instanceof IntToLongFunction cost
                && new int[]{0, n} instanceof int[] b
                && (IntStream.range(0, 40).anyMatch(z -> !(b[0] < b[1] && (cost.applyAsLong((b[0] + b[1] + 1) / 2) <= S ? (b[0] = (b[0] + b[1] + 1) / 2) >= 0 : (b[1] = (b[0] + b[1] + 1) / 2 - 1) >= 0))) || true)
                ? b[0] + " " + cost.applyAsLong(b[0]) : "");
    }
}
