import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0
                        : ps[2] == 1 && ((o[ps[0]++] = ps[1]) | (ps[1] = 0) | (ps[2] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer a && (Integer) o[1] instanceof Integer b
                && (Integer) IntStream.rangeClosed(1, 40000).filter(m -> a < m * m || b < m * (m + 1)).findFirst().getAsInt() instanceof Integer m
                ? (a < m * m ? "Vladik" : "Valera") : "");
    }
}
