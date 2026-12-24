import java.math.BigInteger;
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 2] instanceof long[] o && new long[4] instanceof long[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) + (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[(int) st[0]++] = st[3] == 1 ? -st[1] : st[1]) + (st[1] = 0) + (st[2] = 0) + (st[3] = 0)) < 0).count() >= 0
                && Integer.valueOf((int) o[0]) instanceof Integer n && Long.valueOf(LongStream.range(0, n).map(i -> o[(int) (2 * i + 1)]).sum()) instanceof Long sx && Long.valueOf(LongStream.range(0, n).map(i -> o[(int) (2 * i + 2)]).sum()) instanceof Long sy
                && LongStream.range(0, n).map(i -> o[(int) (2 * i + 1)]).toArray() instanceof long[] X && LongStream.range(0, n).map(i -> o[(int) (2 * i + 2)]).toArray() instanceof long[] Y
                && new HashMap<List<Long>, Integer>() instanceof HashMap<List<Long>, Integer> mp
                && IntStream.range(0, n).filter(i -> (n * X[i] != sx || n * Y[i] != sy) && (mp.getOrDefault(List.of(sx - n * X[i], sy - n * Y[i]), 0) > 0 ? mp.merge(List.of(sx - n * X[i], sy - n * Y[i]), -1, Integer::sum) : mp.merge(List.of(n * X[i] - sx, n * Y[i] - sy), 1, Integer::sum)) != null).count() >= 0
                && mp.entrySet().stream().flatMap(e -> Collections.nCopies(e.getValue(), e.getKey()).stream()).toList() instanceof List<List<Long>> R
                ? R.isEmpty() ? "-1" : R.stream().map(q -> Long.valueOf(R.get(0).get(0) + q.get(0)) instanceof Long vx && Long.valueOf(R.get(0).get(1) + q.get(1)) instanceof Long vy && Long.valueOf(BigInteger.valueOf(vx).gcd(BigInteger.valueOf(vy)).longValue()) instanceof Long g
                        ? List.of((vy > 0 || (vy == 0 && vx < 0) ? -1 : 1) * -vy / g, (vy > 0 || (vy == 0 && vx < 0) ? -1 : 1) * vx / g) : null).distinct()
                        .filter(d -> d.get(0) instanceof Long dx && d.get(1) instanceof Long dy && LongStream.range(0, n).map(i -> X[(int) i] * dx + Y[(int) i] * dy).summaryStatistics() instanceof LongSummaryStatistics ss && Long.valueOf(ss.getMin() + ss.getMax()) instanceof Long cc
                        && LongStream.range(0, n).map(i -> (Long.rotateLeft((X[(int) i] * dx + Y[(int) i] * dy) * 0x9E3779B97F4A7C15L, 32) ^ ((X[(int) i] * dx + Y[(int) i] * dy) * 0x9E3779B97F4A7C15L)) * 0xD6E8FEB86659FD93L - (Long.rotateLeft((cc - X[(int) i] * dx - Y[(int) i] * dy) * 0x9E3779B97F4A7C15L, 32) ^ ((cc - X[(int) i] * dx - Y[(int) i] * dy) * 0x9E3779B97F4A7C15L)) * 0xD6E8FEB86659FD93L).sum() == 0
                        && LongStream.range(0, n).map(i -> X[(int) i] * dx + Y[(int) i] * dy).sorted().toArray() instanceof long[] s && IntStream.range(0, n).allMatch(i -> s[i] + s[n - 1 - i] == s[0] + s[n - 1])).count() : "");
    }
}
