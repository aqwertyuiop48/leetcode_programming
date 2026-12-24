import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] r0 && Arrays.copyOf(r0, r0.length + 1) instanceof byte[] raw
            && new long[raw.length / 2 + 2] instanceof long[] v && new long[]{-1, 0, 0} instanceof long[] cur
            && IntStream.range(0, raw.length).map(i -> raw[i] >= 48 ? (int) (cur[0] = (cur[0] < 0 ? 0 : cur[0]) * 10 + raw[i] - 48) : raw[i] == 45 ? (int) (cur[2] = 1) : cur[0] < 0 ? 0 : (int) (v[(int) cur[1]++] = cur[2] > 0 ? -cur[0] : cur[0]) + (int) (cur[0] = -1) + (int) (cur[2] = 0)).sum() * 0 == 0
            && Integer.valueOf((int) v[0]) instanceof Integer n
            && Integer.valueOf(IntStream.range(0, raw.length).filter(i -> raw[i] == 10).findFirst().getAsInt() + 1) instanceof Integer so
            && Integer.valueOf(IntStream.range(so + n, raw.length).filter(i -> raw[i] == 10).findFirst().orElse(raw.length - 1) + 1) instanceof Integer to
            && new int[2 * n + 2][] instanceof int[][] nxt && (nxt[0] = new int[26]) != null && new int[2 * n + 2] instanceof int[] len && new int[2 * n + 2] instanceof int[] link && new long[2 * n + 2] instanceof long[] cnt
            && new int[]{0, 1, 0, 0, 0, 0} instanceof int[] st && (link[0] = -1) == -1
            && IntStream.range(0, n).map(i -> Integer.valueOf(raw[so + i] - 97) instanceof Integer c
                && (st[4] = st[1]++) >= 0 && (nxt[st[4]] = new int[26]) != null && (len[st[4]] = len[st[0]] + 1) > 0 && (cnt[st[4]] = raw[to + i] == 48 ? 1 : 0) >= 0 && (st[2] = st[0]) >= 0
                && (IntStream.range(0, Integer.MAX_VALUE).anyMatch(z -> !(st[2] >= 0 && nxt[st[2]][c] == 0 && (nxt[st[2]][c] = st[4]) > 0 && (st[2] = link[st[2]]) > -2)) || true)
                && (st[2] < 0 ? (link[st[4]] = 0) >= 0
                    : (st[3] = nxt[st[2]][c]) >= 0 && (len[st[2]] + 1 == len[st[3]] ? (link[st[4]] = st[3]) >= 0
                        : (st[5] = st[1]++) >= 0 && (len[st[5]] = len[st[2]] + 1) > 0
                            && (nxt[st[5]] = nxt[st[3]].clone()) != null
                            && (link[st[5]] = link[st[3]]) >= 0
                            && (IntStream.range(0, Integer.MAX_VALUE).anyMatch(z -> !(st[2] >= 0 && nxt[st[2]][c] == st[3] && (nxt[st[2]][c] = st[5]) > 0 && (st[2] = link[st[2]]) > -2)) || true)
                            && (link[st[3]] = st[5]) >= 0 && (link[st[4]] = st[5]) >= 0))
                && (st[0] = st[4]) >= 0 ? 1 : 0).sum() * 0 == 0
            && IntStream.range(0, st[1]).mapToLong(x -> ((long) len[x] << 20) | x).sorted().toArray() instanceof long[] ord
            && IntStream.range(0, st[1] - 1).mapToLong(j -> cnt[link[(int) (ord[st[1] - 1 - j] & 1048575)]] += cnt[(int) (ord[st[1] - 1 - j] & 1048575)]).sum() * 0 == 0
            ? IntStream.range(1, st[1]).mapToLong(x -> len[x] * cnt[x]).max().getAsLong() : "");
    }
}
