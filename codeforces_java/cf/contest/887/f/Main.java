import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer k && new int[n + 2] instanceof int[] rec && new int[]{Integer.MAX_VALUE, 0} instanceof int[] ms
                && IntStream.range(0, n).filter(i -> o[2 + i] < ms[0] && (ms[0] = o[2 + i]) >= 0 && (rec[ms[1]++] = i) >= 0).count() >= 0
                && (rec[ms[1]++] = n) >= 0
                && IntStream.range(0, ms[1] - 1).filter(g -> rec[g + 1] - rec[g] > k).toArray() instanceof int[] bg
                ? (bg.length == 0 ? "YES" : bg.length > 1 || rec[bg[0] + 1] == n ? "NO"
                        : (Integer) rec[bg[0]] instanceof Integer mt && (Integer) rec[bg[0] + 1] instanceof Integer mn
                        && (Integer) IntStream.range(mn, n).filter(j -> o[2 + j] < o[2 + mt]).map(j -> o[2 + j]).max().getAsInt() instanceof Integer y
                        && (Integer) IntStream.rangeClosed(0, n).filter(q -> (q == n ? 0 : o[2 + q]) < y).findFirst().getAsInt() instanceof Integer q
                        ? (q <= mt + 2 * k ? "YES" : "NO") : "NO") : "");
    }
}
