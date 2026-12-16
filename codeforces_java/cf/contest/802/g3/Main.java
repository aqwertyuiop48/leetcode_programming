import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new StringTokenizer(new String(System.in.readAllBytes())) instanceof StringTokenizer tk && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer T
                ? IntStream.range(0, T).mapToObj(tc -> tk.nextToken() instanceof String s && (Integer) s.length() instanceof Integer L && new int[(2 * L + 3) * 26] instanceof int[] nxt && new int[2 * L + 3] instanceof int[] len && new int[2 * L + 3] instanceof int[] link && new int[2 * L + 3] instanceof int[] cnt && new int[]{1, 1, 0, 0} instanceof int[] st
                        && IntStream.range(0, L).allMatch(i -> (Integer) (s.charAt(i) - 'a') instanceof Integer c && (len[++st[0]] = len[st[1]] + 1) > 0 && (st[3] = st[0]) > 0 && (cnt[st[3]] = 1) > 0 && (st[2] = st[1]) > 0
                                && (IntStream.range(0, L + 2).anyMatch(z -> !(st[2] != 0 && nxt[st[2] * 26 + c] == 0 && (nxt[st[2] * 26 + c] = st[3]) > 0 && (st[2] = link[st[2]]) >= 0)) || true)
                                && (st[2] == 0 ? (link[st[3]] = 1) > 0 : (Integer) nxt[st[2] * 26 + c] instanceof Integer q && (len[st[2]] + 1 == len[q] ? (link[st[3]] = q) > 0
                                : (len[++st[0]] = len[st[2]] + 1) > 0 && IntStream.range(0, 26).allMatch(j -> (nxt[st[0] * 26 + j] = nxt[q * 26 + j]) >= 0) && (link[st[0]] = link[q]) >= 0
                                && (IntStream.range(0, L + 2).anyMatch(z -> !(st[2] != 0 && nxt[st[2] * 26 + c] == q && (nxt[st[2] * 26 + c] = st[0]) > 0 && (st[2] = link[st[2]]) >= 0)) || true)
                                && (link[q] = st[0]) > 0 && (link[st[3]] = st[0]) > 0))
                                && (st[1] = st[3]) > 0)
                        && IntStream.rangeClosed(2, st[0]).boxed().sorted(Comparator.comparingInt(v -> -len[v])).allMatch(v -> (cnt[link[v]] += cnt[v]) >= 0)
                        ? "" + IntStream.rangeClosed(2, st[0]).mapToLong(v -> (long) cnt[v] * cnt[v] * (len[v] - len[link[v]])).sum() : "").collect(Collectors.joining("\n")) : "");
    }
}
