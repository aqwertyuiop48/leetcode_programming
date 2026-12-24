import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 && x <= 57 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : (ps[2] == 1 && ((o[ps[0]++] = ps[1]) | (ps[1] = 0) | (ps[2] = 0)) < 0) | ((x == 103 ? (o[ps[0]++] = -1) : x == 112 ? (o[ps[0]++] = -2) : 0) < 0)).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) (n <= 1 ? 1 : Integer.highestOneBit(n - 1) << 1) instanceof Integer N
                && new int[n + 2] instanceof int[] sz && new int[n + 2] instanceof int[] tin && new int[n + 2] instanceof int[] nxt && new int[2 * N + 2] instanceof int[] cnt && new int[2 * N + 2] instanceof int[] fl && new int[3] instanceof int[] qr && new IntUnaryOperator[1] instanceof IntUnaryOperator[] F
                && IntStream.rangeClosed(1, n).allMatch(i -> (sz[i] = 1) > 0)
                && IntStream.range(0, n - 1).allMatch(z -> (sz[o[n - z - 1 + 0]] += sz[n - z]) > 0)
                && (nxt[1] = 1) > 0
                && IntStream.rangeClosed(2, n).allMatch(i -> (tin[i] = nxt[o[i - 1]]) >= 0 && (nxt[o[i - 1]] += sz[i]) > 0 && (nxt[i] = tin[i] + 1) > 0)
                && IntStream.rangeClosed(1, n).allMatch(i -> (cnt[N + tin[i]] = o[n - 1 + i]) >= 0)
                && IntStream.range(1, N).map(i -> N - i).allMatch(p -> (cnt[p] = cnt[2 * p] + cnt[2 * p + 1]) >= 0)
                && (F[0] = p -> (N / Integer.highestOneBit(p) + (p - Integer.highestOneBit(p)) * (N / Integer.highestOneBit(p)) <= qr[0] || (p - Integer.highestOneBit(p)) * (N / Integer.highestOneBit(p)) >= qr[1]) ? 0
                        : qr[0] <= (p - Integer.highestOneBit(p)) * (N / Integer.highestOneBit(p)) && (p - Integer.highestOneBit(p)) * (N / Integer.highestOneBit(p)) + N / Integer.highestOneBit(p) <= qr[1]
                                ? ((qr[2] == 1 ? (cnt[p] = N / Integer.highestOneBit(p) - cnt[p]) + (fl[p] ^= 1) : 0) >= 0 ? cnt[p] : 0)
                                : (fl[p] == 1 ? (cnt[2 * p] = N / Integer.highestOneBit(p) / 2 - cnt[2 * p]) + (fl[2 * p] ^= 1) + (cnt[2 * p + 1] = N / Integer.highestOneBit(p) / 2 - cnt[2 * p + 1]) + (fl[2 * p + 1] ^= 1) + (fl[p] = 0) : 0) >= 0
                                        ? F[0].applyAsInt(2 * p) + F[0].applyAsInt(2 * p + 1) + 0 * (cnt[p] = cnt[2 * p] + cnt[2 * p + 1]) : 0) != null
                && new StringBuilder() instanceof StringBuilder sb
                && IntStream.range(0, o[2 * n]).allMatch(i -> (Integer) o[2 * n + 2 + 2 * i] instanceof Integer v && (qr[0] = tin[v]) >= 0 && (qr[1] = tin[v] + sz[v]) > 0 && (qr[2] = o[2 * n + 1 + 2 * i] == -1 ? 0 : 1) >= 0
                        && (o[2 * n + 1 + 2 * i] == -1 ? sb.append(F[0].applyAsInt(1)).append('\n') : (Object) F[0].applyAsInt(1)) != null)
                ? sb : "");
    }
}
