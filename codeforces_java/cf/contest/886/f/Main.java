import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n
                && IntStream.range(0, n).mapToLong(i -> o[1 + 2 * i]).toArray() instanceof long[] x && IntStream.range(0, n).mapToLong(i -> o[2 + 2 * i]).toArray() instanceof long[] y
                && (Long) Arrays.stream(x).sum() instanceof Long sx && (Long) Arrays.stream(y).sum() instanceof Long sy
                && IntStream.range(0, n).mapToLong(i -> n * x[i] - sx).toArray() instanceof long[] cx && IntStream.range(0, n).mapToLong(i -> n * y[i] - sy).toArray() instanceof long[] cy
                && IntStream.range(0, n).filter(i -> IntStream.range(0, n).noneMatch(j -> cx[j] == -cx[i] && cy[j] == -cy[i])).findFirst() instanceof OptionalInt f
                ? (Object) (f.isEmpty() ? -1L : IntStream.range(0, n).mapToObj(j -> new long[]{-(cy[f.getAsInt()] + cy[j]), cx[f.getAsInt()] + cx[j]})
                        .map(u -> (Long) java.math.BigInteger.valueOf(u[0]).gcd(java.math.BigInteger.valueOf(u[1])).longValue() instanceof Long g ? new long[]{u[0] / g, u[1] / g} : u)
                        .map(u -> (u[0] < 0 || (u[0] == 0 && u[1] < 0)) ? new long[]{-u[0], -u[1]} : u)
                        .map(u -> List.of(u[0], u[1])).distinct()
                        .filter(u -> IntStream.range(0, n).mapToLong(i -> x[i] * u.get(0) + y[i] * u.get(1)).sorted().toArray() instanceof long[] v && IntStream.range(0, n).allMatch(i -> v[i] + v[n - 1 - i] == v[0] + v[n - 1])).count()) : "");
    }
}
