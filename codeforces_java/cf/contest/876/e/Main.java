import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] r0 && Arrays.copyOf(r0, r0.length + 1) instanceof byte[] raw
            && new long[raw.length / 2 + 2] instanceof long[] v && new long[]{-1, 0, 0} instanceof long[] cur
            && IntStream.range(0, raw.length).map(i -> raw[i] >= 48 ? (int) (cur[0] = (cur[0] < 0 ? 0 : cur[0]) * 10 + raw[i] - 48) : raw[i] == 45 ? (int) (cur[2] = 1) : cur[0] < 0 ? 0 : (int) (v[(int) cur[1]++] = cur[2] > 0 ? -cur[0] : cur[0]) + (int) (cur[0] = -1) + (int) (cur[2] = 0)).sum() * 0 == 0
            && Integer.valueOf((int) v[0]) instanceof Integer n && Integer.valueOf((int) v[1]) instanceof Integer m
            && new int[n + 1] instanceof int[] off && (off[0] = 2) == 2
            && IntStream.range(0, n).map(i -> (off[i + 1] = off[i] + 1 + (int) v[off[i]]) * 0).sum() * 0 == 0
            && new boolean[m + 2] instanceof boolean[] cap && new boolean[m + 2] instanceof boolean[] small
            && IntStream.range(0, m + 2).map(i -> -1).toArray() instanceof int[] head && new int[n + 2] instanceof int[] to && new int[n + 2] instanceof int[] nx
            && new int[5] instanceof int[] st && new int[m + 2] instanceof int[] q
            && IntStream.range(0, n - 1).map(i -> Integer.valueOf(off[i]) instanceof Integer oa && Integer.valueOf(off[i + 1]) instanceof Integer ob
                && Integer.valueOf((int) v[oa]) instanceof Integer la && Integer.valueOf((int) v[ob]) instanceof Integer lb
                && Integer.valueOf(IntStream.range(0, Math.min(la, lb)).filter(j -> v[oa + 1 + j] != v[ob + 1 + j]).findFirst().orElse(-1)) instanceof Integer k
                && Integer.valueOf(k < 0 ? 0 : (int) v[oa + 1 + k]) instanceof Integer x && Integer.valueOf(k < 0 ? 0 : (int) v[ob + 1 + k]) instanceof Integer y
                ? (k < 0 ? (la > lb ? (st[1] = 1) : 0) : x < y ? (to[st[0]] = x) * 0 + (nx[st[0]] = head[y]) * 0 + (head[y] = st[0]++) * 0 : (cap[x] = true) & (small[y] = true) ? 0 : 0) : 0).sum() * 0 == 0
            && IntStream.rangeClosed(1, m).filter(x -> cap[x]).map(x -> q[st[3]++] = x).sum() * 0 == 0
            && IntStream.range(0, m + 2).anyMatch(z -> st[2] >= st[3] || !(Integer.valueOf(q[st[2]++]) instanceof Integer u && (st[4] = head[u]) >= -1
                && (IntStream.range(0, Integer.MAX_VALUE).anyMatch(z2 -> st[4] < 0 || !((!cap[to[st[4]]] ? ((cap[to[st[4]]] = true) & ((q[st[3]++] = to[st[4]]) >= 0)) : true) && (st[4] = nx[st[4]]) >= -1)) || true)))
            ? (st[1] == 1 || IntStream.rangeClosed(1, m).anyMatch(x -> cap[x] && small[x]) ? "No" : "Yes\n" + IntStream.rangeClosed(1, m).filter(x -> cap[x]).count() + "\n" + IntStream.rangeClosed(1, m).filter(x -> cap[x]).mapToObj(String::valueOf).collect(Collectors.joining(" "))) : "");
    }
}
