import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer a && (Integer) o[2] instanceof Integer b
                && (Integer) o[3] instanceof Integer c && (Integer) o[4] instanceof Integer d
                && new int[n + 1] instanceof int[] top && new int[n + 1] instanceof int[] ch && new int[n + 1] instanceof int[] lf && new int[]{0} instanceof int[] tot
                && IntStream.rangeClosed(2, n).allMatch(i -> ++ch[o[3 + i]] > 0 && (top[i] = o[3 + i] == 1 ? i : top[o[3 + i]]) > 0)
                && IntStream.rangeClosed(2, n).filter(i -> ch[i] == 0).allMatch(i -> ++lf[top[i]] > 0 && ++tot[0] > 0)
                && (Integer) (tot[0] / 2) instanceof Integer half
                && new boolean[half + 1] instanceof boolean[] poss && (poss[0] = true)
                && (tot[0] % 2 == 1 || IntStream.rangeClosed(2, n)
                        .filter(i -> o[3 + i] == 1 && i != top[a] && i != top[b] && i != top[c] && i != top[d] && lf[i] > 0)
                        .allMatch(i -> IntStream.rangeClosed(0, half).map(t -> half - t)
                                .allMatch(j -> j < lf[i] || !poss[j - lf[i]] || (poss[j] = true))))
                && (Integer) (half - lf[top[a]] - lf[top[c]]) instanceof Integer t1
                && (Integer) (half - lf[top[a]] - lf[top[d]]) instanceof Integer t2
                ? (tot[0] % 2 == 0 && (t1 >= 0 && poss[t1] || t2 >= 0 && poss[t2]) ? "YES" : "NO") : "");
    }
}
