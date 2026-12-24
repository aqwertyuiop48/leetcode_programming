import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 && x <= 57 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : (ps[2] == 1 && ((o[ps[0]++] = ps[1]) | (ps[1] = 0) | (ps[2] = 0)) < 0) | ((x == 38 ? (o[ps[0]++] = -1) : x == 124 ? (o[ps[0]++] = -2) : x == 94 ? (o[ps[0]++] = -3) : 0) < 0)).count() >= 0
                && (Integer) o[0] instanceof Integer n && new int[]{0, 1023} instanceof int[] v
                && IntStream.range(0, n).allMatch(i -> (v[0] = o[1 + 2 * i] == -1 ? v[0] & o[2 + 2 * i] : o[1 + 2 * i] == -2 ? v[0] | o[2 + 2 * i] : v[0] ^ o[2 + 2 * i]) >= 0 && (v[1] = o[1 + 2 * i] == -1 ? v[1] & o[2 + 2 * i] : o[1 + 2 * i] == -2 ? v[1] | o[2 + 2 * i] : v[1] ^ o[2 + 2 * i]) >= 0)
                ? "3\n& " + ((v[0] ^ v[1]) & 1023) + "\n| " + (v[0] & v[1]) + "\n^ " + (v[0] & ~v[1] & 1023) : "");
    }
}
