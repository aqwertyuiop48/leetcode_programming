import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && (Integer) o[2] instanceof Integer k
                && new boolean[n + 1] instanceof boolean[] hole && IntStream.range(0, m).allMatch(i -> hole[o[3 + i]] = true)
                && new int[]{1} instanceof int[] pos
                && IntStream.range(0, k).takeWhile(i -> !hole[pos[0]]).allMatch(i -> (pos[0] = pos[0] == o[3 + m + 2 * i] ? o[4 + m + 2 * i] : pos[0] == o[4 + m + 2 * i] ? o[3 + m + 2 * i] : pos[0]) > 0)
                ? pos[0] : "");
    }
}
