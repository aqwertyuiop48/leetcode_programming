import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] stt
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((stt[1] = stt[1] * 10 + x - 48) | (stt[2] = 1)) < 0 : x == 45 ? (stt[3] = 1) < 0 : stt[2] == 1 && ((o[stt[0]++] = stt[3] == 1 ? -stt[1] : stt[1]) | (stt[1] = 0) | (stt[2] = 0) | (stt[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m
                && new Random(987654321L) instanceof Random rnd && IntStream.rangeClosed(0, n).mapToLong(i -> rnd.nextLong()).toArray() instanceof long[] rv
                && new long[n + 1] instanceof long[] hs && IntStream.rangeClosed(1, n).allMatch(v -> (hs[v] = rv[v]) != 1)
                && IntStream.range(0, m).allMatch(e -> (hs[o[2 + 2 * e]] += rv[o[3 + 2 * e]]) != 1 && (hs[o[3 + 2 * e]] += rv[o[2 + 2 * e]]) != 1)
                && new HashMap<Long, Integer>() instanceof HashMap<Long, Integer> mp && new int[n + 1] instanceof int[] cls
                && IntStream.rangeClosed(1, n).allMatch(v -> (cls[v] = mp.computeIfAbsent(hs[v], z -> mp.size())) >= 0)
                && (Integer) mp.size() instanceof Integer K && new int[K] instanceof int[] sz && IntStream.rangeClosed(1, n).allMatch(v -> ++sz[cls[v]] > 0)
                && IntStream.range(0, m).filter(e -> cls[o[2 + 2 * e]] != cls[o[3 + 2 * e]]).mapToLong(e -> (long) Math.min(cls[o[2 + 2 * e]], cls[o[3 + 2 * e]]) * K + Math.max(cls[o[2 + 2 * e]], cls[o[3 + 2 * e]])).distinct().toArray() instanceof long[] qe
                && new int[2 * K] instanceof int[] qadj && new int[K] instanceof int[] qd
                && Arrays.stream(qe).allMatch(x -> (Integer) (int) (x / K) instanceof Integer a && (Integer) (int) (x % K) instanceof Integer b
                        && qd[a] < 2 && qd[b] < 2 && (qadj[2 * a + qd[a]++] = b) >= 0 && (qadj[2 * b + qd[b]++] = a) >= 0)
                && new int[K] instanceof int[] lab && new int[]{0, 0} instanceof int[] cur
                && IntStream.range(0, K).filter(c -> qd[c] <= 1).allMatch(c -> lab[c] > 0 || (cur[0] += cur[0] == 0 ? 1 : 2) > 0 && (lab[c] = cur[0]) > 0 && (cur[1] = c) >= 0
                        && IntStream.iterate(0, z -> cur[1] >= 0, z -> z).allMatch(z -> (Integer) cur[1] instanceof Integer u
                                && (Integer) IntStream.range(0, qd[u]).map(j -> qadj[2 * u + j]).filter(w -> lab[w] == 0).findFirst().orElse(-1) instanceof Integer nxt
                                && (nxt < 0 ? (cur[1] = -1) < 0 : (cur[1] = nxt) >= 0 && (lab[nxt] = ++cur[0]) > 0)))
                && IntStream.range(0, K).allMatch(c -> lab[c] > 0)
                && (Long) (IntStream.range(0, K).mapToLong(c -> (long) sz[c] * (sz[c] - 1) / 2).sum()
                        + Arrays.stream(qe).map(x -> (long) sz[(int) (x / K)] * sz[(int) (x % K)]).sum()) instanceof Long need
                ? (need - m == 0 && cur[0] <= n ? "YES\n" + IntStream.rangeClosed(1, n).mapToObj(v -> String.valueOf(lab[cls[v]])).collect(Collectors.joining(" ")) + "\n" : "NO\n") : "NO\n");
    }
}
