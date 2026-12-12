import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[2] instanceof Integer K
                && (Integer) Math.min(o[1], 2 * ((n + K - 1) / K)) instanceof Integer P
                && new int[n + 2] instanceof int[] ha && new int[n + 2] instanceof int[] hb
                && IntStream.range(0, o[3]).allMatch(t -> (ha[o[4 + t]] = 1) > 0)
                && IntStream.range(0, o[4 + o[3]]).allMatch(t -> (hb[o[5 + o[3] + t]] = 1) > 0)
                && (Integer) ((P + 1) * (K + 1) * (K + 1)) instanceof Integer TOT
                && new int[TOT] instanceof int[] dp && new int[TOT] instanceof int[] nx && new int[4] instanceof int[] st
                && IntStream.of(0).peek(z -> Arrays.fill(dp, -1)).sum() == 0 && (dp[0] = 0) == 0
                && IntStream.rangeClosed(1, n).allMatch(i -> (Integer) ha[i] instanceof Integer av && (Integer) hb[i] instanceof Integer bv
                        && (Integer) Math.min(P, 2 * ((i + K - 1) / K)) instanceof Integer JM
                        && IntStream.range(0, JM).allMatch(j -> IntStream.rangeClosed(0, K).allMatch(x ->
                                (dp[j * (K + 1) * (K + 1) + x] < 0
                                        || (dp[((j + 1) * (K + 1) + K) * (K + 1) + x] = Math.max(dp[((j + 1) * (K + 1) + K) * (K + 1) + x], dp[j * (K + 1) * (K + 1) + x])) >= 0)
                                && (dp[(j * (K + 1) + x) * (K + 1)] < 0
                                        || (dp[((j + 1) * (K + 1) + x) * (K + 1) + K] = Math.max(dp[((j + 1) * (K + 1) + x) * (K + 1) + K], dp[(j * (K + 1) + x) * (K + 1)])) >= 0)))
                        && IntStream.of(0).peek(z -> Arrays.fill(nx, -1)).sum() == 0
                        && (st[0] = 0) == 0 && (st[1] = 0) == 0 && (st[2] = 0) == 0
                        && IntStream.range(0, (JM + 1) * (K + 1) * (K + 1)).map(qq -> (dp[qq] < 0 ? 0
                                : (Integer) (qq - (st[1] > 0 ? K + 1 : 0) - (st[2] > 0 ? 1 : 0)) instanceof Integer tg
                                        && (nx[tg] = Math.max(nx[tg], dp[qq] + (st[1] > 0 && av == 1 || st[2] > 0 && bv == 1 ? 1 : 0))) >= 0 ? 0 : 0)
                                + ((st[2] = st[2] == K ? 0 : st[2] + 1) == 0
                                        ? ((st[1] = st[1] == K ? 0 : st[1] + 1) == 0 ? (st[0] = st[0] + 1) * 0 : 0) : 0)).sum() >= 0
                        && IntStream.of(0).peek(z -> System.arraycopy(nx, 0, dp, 0, TOT)).sum() == 0)
                ? Arrays.stream(dp).max().getAsInt() : "");
    }
}
