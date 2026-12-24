import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw
                && (Integer) (int) (IntStream.range(0, raw.length).filter(i -> raw[i] >= 97).count() + IntStream.range(0, raw.length).filter(i -> raw[i] >= 48 && raw[i] <= 57 && (i == 0 || raw[i - 1] < 48 || raw[i - 1] > 57)).count() + 2) instanceof Integer NM
                && new int[NM * 26] instanceof int[] child && new int[NM] instanceof int[] len && new int[NM] instanceof int[] par && new int[NM] instanceof int[] tid && new int[NM] instanceof int[] chr && new int[NM] instanceof int[] g && new int[NM] instanceof int[] blk && new int[8] instanceof int[] s && new int[NM] instanceof int[] roots
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 10).filter(b -> b >= 97 ? (s[0] < 0 ? (s[0] = roots[s[3] - 2]) < 0 : false) || (child[s[0] * 26 + b - 97] == 0 ? (child[s[0] * 26 + b - 97] = s[4]) + (len[s[4]] = len[s[0]] + 1) + (par[s[4]] = s[0]) + (tid[s[4]] = tid[s[0]]) + (chr[s[4]] = b - 97) + (s[4] += 1) < 0 : false) || ((s[0] = child[s[0] * 26 + b - 97]) < 0)
                        : b >= 48 ? ((s[1] = s[1] * 10 + b - 48) + (s[2] = 1)) < 0
                        : ((s[2] == 1 ? (s[3] == 0 ? (s[3] = 1) < 0 : (roots[s[3] - 1] = s[4]) + (tid[s[4]] = s[3] - 1) + (s[4] += 1) + (s[3] += 1) < 0) | (s[1] = 0) < 0 | (s[2] = 0) < 0 : false) | (s[0] = -1) > 0)).count() == 0
                && (Integer) s[4] instanceof Integer M && (Integer) (s[3] - 1) instanceof Integer T && new int[M + 2] instanceof int[] cl && new int[M] instanceof int[] ord && new int[T] instanceof int[] res
                && IntStream.range(0, M).filter(v -> ++cl[len[v] + 1] < 0).count() == 0
                && IntStream.range(1, M + 2).filter(l -> (cl[l] += cl[l - 1]) < 0).count() == 0
                && IntStream.range(0, M).filter(v -> (ord[cl[len[v]]++] = v) < 0).count() == 0
                && IntStream.range(0, M).filter(v -> (g[v] = -1) > 0).count() == 0
                && IntStream.range(0, M).filter(i -> (Integer) ord[i] instanceof Integer v && len[v] > 0 && (g[v] = len[v] == 1 ? par[v] : g[par[v]] < 0 ? -1 : child[g[par[v]] * 26 + chr[v]] == 0 ? -1 : child[g[par[v]] * 26 + chr[v]]) < -5).count() == 0
                && IntStream.range(0, M).filter(i -> (Integer) ord[M - 1 - i] instanceof Integer v && len[v] > 0 && blk[v] == 0 && ++res[tid[v]] >= 0 && g[v] >= 0 && len[g[v]] > 0 && (blk[g[v]] = 1) < 0).count() == 0
                ? Arrays.stream(res).mapToObj(String::valueOf).collect(Collectors.joining("\n")) : "");
    }
}
