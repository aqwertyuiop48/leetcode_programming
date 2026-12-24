import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer q && (Long) 1000000007L instanceof Long M && (Long) 2000000000L instanceof Long INF
                && new long[n + 2] instanceof long[] P2 && new long[n + 2] instanceof long[] IP && new long[n + 2] instanceof long[] S && new int[n + 2] instanceof int[] start && new long[n + 2] instanceof long[] val && new long[n + 2] instanceof long[] pre
                && new int[n + 2] instanceof int[] head && new int[q] instanceof int[] nxt && new long[q] instanceof long[] ans && new int[1] instanceof int[] top
                && (P2[0] = 1) > 0 && (IP[0] = 1) > 0
                && IntStream.rangeClosed(1, n).allMatch(i -> (P2[i] = P2[i - 1] * 2 % M) > 0 && (IP[i] = IP[i - 1] * 500000004L % M) > 0 && (S[i] = (S[i - 1] + ((o[1 + i] % M + M) % M) * P2[i]) % M) >= 0 && (head[i] = -1) < 0)
                && IntStream.range(0, q).allMatch(j -> (nxt[j] = head[o[3 + n + 2 * j]]) >= -1 && (head[o[3 + n + 2 * j]] = j) >= 0)
                && IntStream.rangeClosed(1, n).allMatch(r -> (start[++top[0]] = r) > 0 && (val[top[0]] = o[1 + r]) > Long.MIN_VALUE
                        && (IntStream.range(0, n).anyMatch(z -> !(top[0] >= 2 && val[top[0]] > 0 && (val[top[0] - 1] = start[top[0]] - start[top[0] - 1] >= 32 ? INF : Math.min(INF, val[top[0] - 1] + (val[top[0]] << (start[top[0]] - start[top[0] - 1])))) > Long.MIN_VALUE && --top[0] > 0)) || true)
                        && (pre[top[0]] = (pre[top[0] - 1] + (S[r] - S[start[top[0]] - 1] + M) % M * IP[start[top[0]]]) % M) >= 0
                        && (IntStream.iterate(head[r], i -> i >= 0, i -> nxt[i]).allMatch(i -> (Integer) o[2 + n + 2 * i] instanceof Integer l && (Integer) Arrays.binarySearch(start, 1, top[0] + 1, l) instanceof Integer pos && (Integer) (pos >= 0 ? pos : -pos - 2) instanceof Integer idx
                                && (Integer) (idx == top[0] ? r : start[idx + 1] - 1) instanceof Integer e
                                && (ans[i] = ((S[e] - S[l - 1] + M) % M * IP[l] + 2 * ((pre[top[0]] - pre[idx] + M) % M)) % M) >= 0) || true))
                ? Arrays.stream(ans).mapToObj(Long::toString).collect(Collectors.joining("\n")) : "");
    }
}
