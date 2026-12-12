import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 8] instanceof long[] o && new long[4] instanceof long[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[(int) (ps[0]++)] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) (int) o[0] instanceof Integer q && (Long) o[1] instanceof Long m
                && new TreeMap<Long, Long>() instanceof TreeMap<Long, Long> hl && hl.put(0L, 0L) == null
                && new long[]{0} instanceof long[] jv && new StringBuilder() instanceof StringBuilder sb
                && IntStream.rangeClosed(1, q).allMatch(i -> (Integer) (int) o[2 + 3 * (i - 1)] instanceof Integer kk
                        && (Long) (((o[3 + 3 * (i - 1)] + jv[0]) % 1000000) + 1) instanceof Long u
                        && (Long) (((o[4 + 3 * (i - 1)] + jv[0]) % 1000000) + 1) instanceof Long v
                        && (kk == 1
                                ? (hl.floorEntry(v) instanceof Map.Entry<Long, Long> P
                                        && (P.getKey().longValue() == v ? P.getValue() >= u
                                                : hl.higherEntry(P.getKey()) instanceof Map.Entry<Long, Long> Q
                                                        ? (u - P.getValue()) * (Q.getKey() - P.getKey()) <= (Q.getValue() - P.getValue()) * (v - P.getKey())
                                                        : P.getValue() >= u))
                                        || (hl.put(v, u) != null || true)
                                                && (IntStream.range(0, q + 2).anyMatch(z -> !(hl.lowerEntry(v) instanceof Map.Entry<Long, Long> B
                                                        && hl.lowerEntry(B.getKey()) instanceof Map.Entry<Long, Long> A
                                                        && (B.getValue() - A.getValue()) * (v - A.getKey()) <= (u - A.getValue()) * (B.getKey() - A.getKey())
                                                        && hl.remove(B.getKey()) != null)) || true)
                                                && (IntStream.range(0, q + 2).anyMatch(z -> !(hl.higherEntry(v) instanceof Map.Entry<Long, Long> C
                                                        && (C.getValue() <= u
                                                                || hl.higherEntry(C.getKey()) instanceof Map.Entry<Long, Long> D
                                                                        && (C.getValue() - u) * (D.getKey() - v) <= (D.getValue() - u) * (C.getKey() - v))
                                                        && hl.remove(C.getKey()) != null)) || true)
                                : hl.floorEntry(m / u) instanceof Map.Entry<Long, Long> P
                                        && (Boolean) (hl.higherEntry(P.getKey()) instanceof Map.Entry<Long, Long> Q
                                                ? (u * P.getValue() - v) * (Q.getKey() - P.getKey()) + (Q.getValue() - P.getValue()) * (m - u * P.getKey()) >= 0
                                                : u * P.getValue() >= v) instanceof Boolean win
                                        && sb.append(win ? "YES" : "NO").append('\n') != null
                                        && (!win || (jv[0] = i) > 0)))
                ? sb.toString() : "");
    }
}
