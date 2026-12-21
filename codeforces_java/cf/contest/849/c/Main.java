
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && new int[1] instanceof int[] h && (h[0] = n) >= 0
                ? n == 0 ? "a" : IntStream.range(0, 26).mapToObj(L -> h[0] <= 0 ? "" : (Integer) IntStream.rangeClosed(1, 450).filter(c -> c * (c - 1) / 2 <= h[0]).max().getAsInt() instanceof Integer c && (h[0] -= c * (c - 1) / 2) >= 0
                        ? String.valueOf((char) ('a' + L)).repeat(c) : "").collect(Collectors.joining()) : "");
    }
}
