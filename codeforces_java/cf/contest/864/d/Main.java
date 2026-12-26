import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && new int[n + 2] instanceof int[] cnt && new boolean[n + 2] instanceof boolean[] used && new int[]{0} instanceof int[] mp
                && IntStream.range(1, n + 1).mapToLong(i -> cnt[o[i]]++).sum() >= 0
                && IntStream.rangeClosed(1, n).filter(v -> cnt[v] == 0).toArray() instanceof int[] miss
                && IntStream.range(0, n).map(i -> (Integer) o[1 + i] instanceof Integer v
                    ? used[v] ? miss[mp[0]++] : cnt[v] > 1 && mp[0] < miss.length && miss[mp[0]] < v ? (cnt[v]-- > 0 ? miss[mp[0]++] : 0) : (used[v] = true) ? v : v : 0).toArray() instanceof int[] res
                ? miss.length + "\n" + Arrays.stream(res).mapToObj(Integer::toString).collect(Collectors.joining(" ")) : "");
    }
}
