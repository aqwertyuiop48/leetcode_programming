

import java.util.*;
import java.util.concurrent.atomic.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner s
            && Long.valueOf(s.nextLong()) instanceof Long n && Long.valueOf(s.nextLong()) instanceof Long r
            && new AtomicReference<BiFunction<Long, Long, List<long[]>>>() instanceof AtomicReference<BiFunction<Long, Long, List<long[]>>> bl
            && bl.compareAndSet(null, (a, b) -> a == 0 && b == 1 ? List.<long[]>of()
                : a == 0 || b == 0 ? null
                : a < b ? a == 1 ? Stream.concat(Stream.<long[]>of(new long[]{'B', b - 1}), bl.get().apply(1L, 1L).stream()).toList()
                        : b % a == 0 ? null : bl.get().apply(a, b % a) instanceof List<long[]> rest ? Stream.concat(Stream.<long[]>of(new long[]{'B', b / a}), rest.stream()).toList() : null
                : b == 1 ? Stream.concat(Stream.<long[]>of(new long[]{'T', a}), bl.get().apply(0L, 1L).stream()).toList()
                    : a % b == 0 ? null : bl.get().apply(a % b, b) instanceof List<long[]> rest2 ? Stream.concat(Stream.<long[]>of(new long[]{'T', a / b}), rest2.stream()).toList() : null)
            && ((LongBinaryOperator) (x, q) -> x < 0 ? -1L : x + (1L << 40) + q) instanceof LongBinaryOperator ad
            && new LongBinaryOperator[1] instanceof LongBinaryOperator[] sh
            && (sh[0] = (a, b) -> a < b
                    ? a == 1 ? (2L << 40) + b : (int) b % (int) a == 0 ? -1L : ad.applyAsLong(sh[0].applyAsLong(a, (int) b % (int) a), (int) b / (int) a)
                    : b == 1 ? (1L << 40) + a : (int) a % (int) b == 0 ? -1L : ad.applyAsLong(sh[0].applyAsLong((int) a % (int) b, b), (int) a / (int) b)) instanceof LongBinaryOperator st
            && ((LongBinaryOperator) (a, b) -> Long.valueOf(st.applyAsLong(a, b)) instanceof Long x && x >= 0 && (x & ((1L << 40) - 1)) == n ? (x >> 40) * 4000000 : -1L) instanceof LongBinaryOperator ev
            && ((LongBinaryOperator) (u, w) -> u >= 0 ? u + w : -1L) instanceof LongBinaryOperator kf
            && new LongBinaryOperator[1] instanceof LongBinaryOperator[] fh
            && (fh[0] = (x, y) -> x == 1 ? y : (int) y % (int) x == 0 ? -1L : ad.applyAsLong(fh[0].applyAsLong((int) y % (int) x, x), (int) y / (int) x)) instanceof LongBinaryOperator chain
            && ((LongUnaryOperator) i -> Long.valueOf(chain.applyAsLong(i, r)) instanceof Long c && c >= 0 && (c & ((1L << 40) - 1)) == n
                ? Math.max(((c >> 40) + ((c >> 40) % 2 == 0 ? 2 : 1)) * 4000000 + i * 2, ((c >> 40) + ((c >> 40) % 2 == 0 ? 1 : 2)) * 4000000 + i * 2 + 1)
                : -1L) instanceof LongUnaryOperator fk
            ? (Long) LongStream.rangeClosed(1, r).parallel().map(i -> i < r ? fk.applyAsLong(i) : Math.max(kf.applyAsLong(ev.applyAsLong(i, r), i * 2), kf.applyAsLong(ev.applyAsLong(r, i), i * 2 + 1))).max().getAsLong() instanceof Long bestKey && bestKey >= 0
                && bl.get().apply((bestKey % 2 == 0) ? (bestKey % 4000000) / 2 : r, (bestKey % 2 == 0) ? r : (bestKey % 4000000) / 2) instanceof List<long[]> bestList
                ? (n - bestList.size()) + "\n" + IntStream.iterate(bestList.size() - 1, i -> i >= 0, i -> i - 1).mapToObj(i -> String.valueOf((char) bestList.get(i)[0]).repeat((int) bestList.get(i)[1])).collect(Collectors.joining())
                : "IMPOSSIBLE"
            : "");
    }


}



