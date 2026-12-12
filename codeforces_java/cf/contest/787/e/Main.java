import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && new int[n + 1] instanceof int[] last && new int[n + 2] instanceof int[] nxt && new int[n + 2] instanceof int[] bit
                && IntStream.of(0).peek(z -> Arrays.fill(last, n)).sum() == 0
                && IntStream.iterate(n - 1, i -> i >= 0, i -> i - 1).allMatch(i -> (nxt[i] = last[o[1 + i]]) >= 0 && (last[o[1 + i]] = i) >= 0)
                && (Integer) (32 - Integer.numberOfLeadingZeros(n)) instanceof Integer LOG
                && new int[n + 2] instanceof int[] head && new int[n + 2] instanceof int[] nk && new int[n + 2] instanceof int[] ans
                && IntStream.of(0).peek(z -> Arrays.fill(head, 0)).sum() == 0
                && IntStream.rangeClosed(1, n).allMatch(k -> (nk[k] = head[0]) >= 0 && (head[0] = k) > 0)
                && IntStream.range(0, n).allMatch(i -> (i > 0 || true)
                        && IntStream.iterate(i + 1, j -> j <= n, j -> j + (j & -j)).allMatch(j -> (bit[j] += 1) > Integer.MIN_VALUE)
                        && (nxt[i] >= n || IntStream.iterate(nxt[i] + 1, j -> j <= n, j -> j + (j & -j)).allMatch(j -> (bit[j] -= 1) > Integer.MIN_VALUE)))
                && IntStream.range(0, n).allMatch(l -> (l == 0 || IntStream.iterate(l, j -> j <= n, j -> j + (j & -j)).allMatch(j -> (bit[j] -= 1) > Integer.MIN_VALUE)
                                && (nxt[l - 1] >= n || IntStream.iterate(nxt[l - 1] + 1, j -> j <= n, j -> j + (j & -j)).allMatch(j -> (bit[j] += 1) > Integer.MIN_VALUE)))
                        && IntStream.iterate(head[l], k -> k != 0, k -> nk[k]).toArray() instanceof int[] ks && (head[l] = 0) == 0
                        && Arrays.stream(ks).allMatch(k -> new int[]{0, 0} instanceof int[] cur
                                && IntStream.iterate(LOG, b -> b >= 0, b -> b - 1).allMatch(b -> cur[0] + (1 << b) > n || bit[cur[0] + (1 << b)] + cur[1] > k || ((cur[1] += bit[cur[0] += 1 << b]) >= 0))
                                && ++ans[k] > 0 && (cur[0] >= n || (nk[k] = head[cur[0]]) >= 0 && (head[cur[0]] = k) > 0)))
                ? IntStream.rangeClosed(1, n).mapToObj(k -> String.valueOf(ans[k])).collect(Collectors.joining(" ")) + "\n" : "");
    }
}
