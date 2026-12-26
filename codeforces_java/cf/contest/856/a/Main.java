import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && new int[2000002] instanceof int[] mk && new int[1] instanceof int[] sc && new int[1000002] instanceof int[] dm && new int[5000] instanceof int[] dd && new int[1] instanceof int[] dc && new int[]{1} instanceof int[] p && new int[1] instanceof int[] cnt && new int[101] instanceof int[] bs
                ? IntStream.range(0, o[0]).mapToObj(tc -> (Integer) o[p[0]] instanceof Integer n && (p[0] += n + 1) > 0 && (cnt[0] = 0) == 0 && (dc[0] = 0) == 0
                        && IntStream.range(0, n).allMatch(i -> IntStream.range(i + 1, n).filter(j -> dm[Math.abs(o[p[0] - n + i] - o[p[0] - n + j])] != tc + 1 && (dm[Math.abs(o[p[0] - n + i] - o[p[0] - n + j])] = tc + 1) > 0 && (dd[dc[0]++] = Math.abs(o[p[0] - n + i] - o[p[0] - n + j])) < 0).count() == 0)
                        && Arrays.stream(dd, 0, dc[0]).sorted().toArray() instanceof int[] ds && IntStream.of(1000, 1000000).anyMatch(cap -> (cnt[0] = 0) == 0 && Integer.valueOf((int) Arrays.stream(ds).takeWhile(d -> d <= cap).count()) instanceof Integer m && (sc[0] += 1) > 0 && (IntStream.range(0, cap / 2048 + 1).anyMatch(ch -> IntStream.range(ch * 2048 + 1, Math.min(ch * 2048 + 2049, cap + 1)).anyMatch(x -> cnt[0] == n || (mk[x] != sc[0] && (bs[cnt[0]++] = x) > 0 && IntStream.range(0, m).map(k -> mk[x + ds[k]] = sc[0]).sum() > 0 && false))) || cnt[0] == n))
                        ? "YES\n" + Arrays.stream(bs, 0, n).mapToObj(String::valueOf).collect(Collectors.joining(" ")) : "").collect(Collectors.joining("\n")) : "");
    }
}
