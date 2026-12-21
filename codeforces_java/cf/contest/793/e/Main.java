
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
                && new int[n + 1] instanceof int[] cl && new boolean[n + 1] instanceof boolean[] on1 && new boolean[n + 1] instanceof boolean[] on2
                && (on1[a] = on1[b] = on2[c] = on2[d] = true)
                && IntStream.range(0, n - 1).map(t -> n - t).allMatch(i -> (ch[i] != 0 || (cl[i] = 1) > 0) && (cl[o[3 + i]] += cl[i]) > 0
                        && (!on1[i] || (on1[o[3 + i]] = true)) && (!on2[i] || (on2[o[3 + i]] = true)))
                && (Integer) (cl[1] / 2) instanceof Integer half
                && new boolean[half + 1] instanceof boolean[] r1 && new boolean[half + 1] instanceof boolean[] r2 && (r1[0] = r2[0] = true)
                && (cl[1] % 2 == 1 || IntStream.rangeClosed(2, n).filter(u -> o[3 + u] == 1 ? u != top[a] && u != top[b] && u != top[c] && u != top[d] : on1[o[3 + u]] && !on1[u])
                        .allMatch(u -> IntStream.rangeClosed(0, half).map(t -> half - t).allMatch(j -> j < cl[u] || !r1[j - cl[u]] || (r1[j] = true))))
                && (cl[1] % 2 == 1 || IntStream.rangeClosed(2, n).filter(u -> o[3 + u] == 1 ? u != top[a] && u != top[b] && u != top[c] && u != top[d] : on2[o[3 + u]] && !on2[u])
                        .allMatch(u -> IntStream.rangeClosed(0, half).map(t -> half - t).allMatch(j -> j < cl[u] || !r2[j - cl[u]] || (r2[j] = true))))
                && (Integer) (half - 1 - cl[top[c]]) instanceof Integer t1
                && (Integer) (half - 1 - cl[top[d]]) instanceof Integer t2
                && (Integer) (half - 1 - cl[top[b]]) instanceof Integer t3
                ? (cl[1] % 2 == 0 && (t1 >= 0 && r1[t1] || t2 >= 0 && r1[t2]) && t3 >= 0 && r2[t3] ? "YES" : "NO") : "");
    }
}
