import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] r0 && Arrays.copyOf(r0, r0.length + 1) instanceof byte[] raw
            && new long[raw.length / 2 + 2] instanceof long[] v && new long[]{-1, 0, 0} instanceof long[] cur
            && IntStream.range(0, raw.length).map(i -> raw[i] >= 48 ? (int) (cur[0] = (cur[0] < 0 ? 0 : cur[0]) * 10 + raw[i] - 48) : raw[i] == 45 ? (int) (cur[2] = 1) : cur[0] < 0 ? 0 : (int) (v[(int) cur[1]++] = cur[2] > 0 ? -cur[0] : cur[0]) + (int) (cur[0] = -1) + (int) (cur[2] = 0)).sum() * 0 == 0
            && Integer.valueOf((int) v[0]) instanceof Integer n
            && IntStream.range(0, n).map(i -> (int) v[1 + i]).toArray() instanceof int[] a
            && new int[n] instanceof int[] pl && new int[n] instanceof int[] nr && new int[]{0, -1} instanceof int[] st
            && IntStream.range(0, 3 * n + 5).map(z -> st[0] < n ? (st[1] >= 0 && a[st[1]] < a[st[0]] ? (st[1] = pl[st[1]]) : (pl[st[0]] = st[1]) + (st[1] = st[0]++)) : 0).sum() * 0 == 0
            && (st[0] = n - 1) == n - 1 && (st[1] = n) == n
            && IntStream.range(0, 3 * n + 5).map(z -> st[0] >= 0 ? (st[1] < n && a[st[1]] <= a[st[0]] ? (st[1] = nr[st[1]]) : (nr[st[0]] = st[1]) + (st[1] = st[0]--)) : 0).sum() * 0 == 0
            && IntStream.range(0, 30).map(i -> -1).toArray() instanceof int[] last && IntStream.range(0, n).map(i -> -1).toArray() instanceof int[] lb
            && IntStream.range(0, 30 * n).map(t -> (a[t / 30] >> (t % 30) & 1) == 0 ? (lb[t / 30] = Math.max(lb[t / 30], last[t % 30])) : (last[t % 30] = t / 30)).sum() * 0 == 0
            && IntStream.range(0, 30).map(i -> n).toArray() instanceof int[] nxt && IntStream.range(0, n).map(i -> n).toArray() instanceof int[] rb
            && IntStream.range(0, 30 * n).map(t -> (a[n - 1 - t / 30] >> (t % 30) & 1) == 0 ? (rb[n - 1 - t / 30] = Math.min(rb[n - 1 - t / 30], nxt[t % 30])) : (nxt[t % 30] = n - 1 - t / 30)).sum() * 0 == 0
            ? (long) n * (n + 1) / 2 - IntStream.range(0, n).mapToLong(i -> (long) (i - Math.max(pl[i], lb[i])) * (Math.min(nr[i], rb[i]) - i)).sum() : "");
    }
}
