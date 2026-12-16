import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new StringTokenizer(new String(System.in.readAllBytes())) instanceof StringTokenizer tk && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer n
                && new int[n] instanceof int[] t && new long[n] instanceof long[] l && new long[n] instanceof long[] r
                && IntStream.range(0, n).allMatch(i -> (t[i] = Integer.parseInt(tk.nextToken())) >= 0 && (l[i] = Long.parseLong(tk.nextToken())) >= 0 && (r[i] = Long.parseLong(tk.nextToken())) >= 0)
                && LongStream.concat(LongStream.of(1), LongStream.concat(Arrays.stream(l), Arrays.stream(r).map(x -> x + 1))).sorted().distinct().toArray() instanceof long[] c
                && (Integer) (Integer.highestOneBit(Math.max(1, c.length - 1)) * 2) instanceof Integer N && (Integer) Integer.numberOfTrailingZeros(N) instanceof Integer LOG
                && new int[2 * N] instanceof int[] sm && new int[2 * N] instanceof int[] ln && new int[2 * N] instanceof int[] tg && new int[4] instanceof int[] lr && new StringBuilder() instanceof StringBuilder sb
                && IntStream.range(1, 2 * N).allMatch(i -> (ln[i] = N / Integer.highestOneBit(i)) > 0)
                && ((IntBinaryOperator) (i, f) -> f == 0 ? 0 : (sm[i] = f == 1 ? ln[i] : f == 2 ? 0 : ln[i] - sm[i]) * 0 + (tg[i] = f < 3 ? f : tg[i] == 0 ? 3 : tg[i] == 1 ? 2 : tg[i] == 2 ? 1 : 0) * 0) instanceof IntBinaryOperator ap
                && ((IntUnaryOperator) i -> ap.applyAsInt(2 * i, tg[i]) + ap.applyAsInt(2 * i + 1, tg[i]) + (tg[i] = 0)) instanceof IntUnaryOperator push
                && ((IntUnaryOperator) i -> (sm[i] = sm[2 * i] + sm[2 * i + 1])) instanceof IntUnaryOperator upd
                && IntStream.range(0, n).allMatch(i -> (Integer) Arrays.binarySearch(c, l[i]) instanceof Integer a && (Integer) (Arrays.binarySearch(c, r[i] + 1) - 1) instanceof Integer b && (Integer) t[i] instanceof Integer f
                        && (lr[0] = lr[2] = a + N) >= 0 && (lr[1] = lr[3] = b + 1 + N) >= 0
                        && IntStream.range(0, LOG).allMatch(j -> (Integer) (LOG - j) instanceof Integer k && (((lr[0] >> k) << k) != lr[0] ? push.applyAsInt(lr[0] >> k) : 0) + (((lr[1] >> k) << k) != lr[1] ? push.applyAsInt((lr[1] - 1) >> k) : 0) >= 0)
                        && (IntStream.range(0, LOG + 2).anyMatch(z -> lr[2] >= lr[3] || (((lr[2] & 1) == 1 ? ap.applyAsInt(lr[2]++, f) : 0) + ((lr[3] & 1) == 1 ? ap.applyAsInt(--lr[3], f) : 0) + (lr[2] >>= 1) + (lr[3] >>= 1) < 0)) || true)
                        && IntStream.range(1, LOG + 1).allMatch(k -> (((lr[0] >> k) << k) != lr[0] ? upd.applyAsInt(lr[0] >> k) : 0) + (((lr[1] >> k) << k) != lr[1] ? upd.applyAsInt((lr[1] - 1) >> k) : 0) >= 0)
                        && (lr[2] = 1) > 0 && IntStream.range(0, LOG).allMatch(j -> push.applyAsInt(lr[2]) >= 0 && (lr[2] = sm[2 * lr[2]] < ln[2 * lr[2]] ? 2 * lr[2] : 2 * lr[2] + 1) > 0)
                        && sb.append(c[lr[2] - N]).append('\n') != null)
                ? sb : "");
    }
}
