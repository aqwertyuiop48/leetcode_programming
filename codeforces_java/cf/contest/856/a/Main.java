import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && new int[1000002] instanceof int[] stamp && new int[]{1} instanceof int[] p && new int[1] instanceof int[] cnt && new int[1001] instanceof int[] bs
                ? IntStream.range(0, o[0]).mapToObj(tc -> (Integer) o[p[0]] instanceof Integer n && (p[0] += n + 1) > 0 && (cnt[0] = 0) == 0
                        && IntStream.range(0, n).allMatch(i -> IntStream.range(i + 1, n).filter(j -> (stamp[Math.abs(o[p[0] - n + i] - o[p[0] - n + j])] = tc + 1) < 0).count() == 0)
                        && IntStream.rangeClosed(1, 1000000).anyMatch(x -> cnt[0] == n || IntStream.range(0, cnt[0]).allMatch(j -> stamp[x - bs[j]] != tc + 1) && (bs[cnt[0]++] = x) < 0)
                        ? "YES\n" + Arrays.stream(bs, 0, n).mapToObj(String::valueOf).collect(Collectors.joining(" ")) : "").collect(Collectors.joining("\n")) : "");
    }
}
