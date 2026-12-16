import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n
                && IntStream.range(0, 5).map(j -> (int) IntStream.range(0, n).filter(i -> o[1 + 5 * i + j] >= 0).count()).toArray() instanceof int[] sv
                && ((IntBinaryOperator) ((s, tot) -> 2 * s > tot ? 500 : 4 * s > tot ? 1000 : 8 * s > tot ? 1500 : 16 * s > tot ? 2000 : 32 * s > tot ? 2500 : 3000)) instanceof IntBinaryOperator mp
                && IntStream.rangeClosed(0, 32 * n).filter(k -> IntStream.range(0, 5).map(j -> (Integer) (mp.applyAsInt(sv[j] + (o[1 + j] >= 0 && o[6 + j] >= 0 && o[1 + j] > o[6 + j] ? k : 0), n + k) / 250) instanceof Integer m
                        ? (o[1 + j] >= 0 ? m * (250 - o[1 + j]) : 0) - (o[6 + j] >= 0 ? m * (250 - o[6 + j]) : 0) : 0).sum() > 0).findFirst() instanceof OptionalInt res
                ? (res.isPresent() ? res.getAsInt() : -1) + "\n" : "");
    }
}
