
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.print(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n
                && new int[2 * n + 1] instanceof int[] par && new int[2 * n + 1] instanceof int[] ch0 && new int[2 * n + 1] instanceof int[] ch1
                && new int[2 * n + 1] instanceof int[] rep && new int[2 * n + 1] instanceof int[] blk && new int[2 * n + 1] instanceof int[] sub
                && new int[2 * n + 1] instanceof int[] od && new int[12] instanceof int[] s
                && (s[0] = n + 1) > 0 && (ch0[n + 1] = 1) > 0 && (ch1[n + 1] = 2) > 0 && (par[1] = n + 1) > 0 && (par[2] = n + 1) > 0 && (par[n + 1] = -1) < 0
                && (rep[n + 1] = 1) > 0 && (rep[1] = 1) > 0 && (rep[2] = 2) > 0 && (s[1] = n + 2) > 0
                && ((IntUnaryOperator) (u -> Math.max(Math.max(sub[ch0[u]], sub[ch1[u]]), s[6] - sub[u] + 1))) instanceof IntUnaryOperator mp
                && IntStream.rangeClosed(3, n).allMatch(L -> (rep[L] = L) > 0 && (s[2] = s[0]) > 0
                        && (IntStream.range(0, 4 * n).anyMatch(z -> !((od[0] = s[2]) > 0 && (s[4] = 0) == 0 && (s[5] = 1) > 0
                                && (IntStream.range(0, 2 * n).anyMatch(y -> !(s[4] < s[5] && (Integer) od[s[4]++] instanceof Integer u
                                        && (u <= n || blk[u] == L || (od[s[5]++] = ch0[u]) > 0 && (od[s[5]++] = ch1[u]) > 0))) || true)
                                && (s[6] = s[5]) > 1
                                && IntStream.range(0, s[6]).allMatch(i -> (Integer) od[s[6] - 1 - i] instanceof Integer u
                                        && (sub[u] = 1 + (u <= n || blk[u] == L ? 0 : sub[ch0[u]] + sub[ch1[u]])) > 0)
                                && (s[7] = IntStream.range(0, s[6]).map(i -> od[i]).filter(u -> u > n && blk[u] != L)
                                        .reduce((a, b) -> mp.applyAsInt(a) <= mp.applyAsInt(b) ? a : b).getAsInt()) > 0
                                && !System.out.printf("%d %d %d%n", rep[ch0[s[7]]], rep[ch1[s[7]]], L).checkError()
                                && sc.next() instanceof String r
                                && (r.charAt(0) != '-' || IntStream.of(0).peek(w -> System.exit(0)).sum() >= 0)
                                && (r.charAt(0) == 'X' ? (blk[s[7]] = L) > 0 : r.charAt(0) == 'Z' ? (s[2] = ch0[s[7]]) > 0 : (s[2] = ch1[s[7]]) > 0))) || true)
                        && (Integer) s[1]++ instanceof Integer p && (Integer) s[2] instanceof Integer u && (Integer) par[u] instanceof Integer pp
                        && (par[p] = pp) != 0
                        && (pp == -1 ? (s[0] = p) > 0 : ch0[pp] == u ? (ch0[pp] = p) > 0 : (ch1[pp] = p) > 0)
                        && (ch0[p] = u) > 0 && (ch1[p] = L) > 0 && (par[u] = p) > 0 && (par[L] = p) > 0 && (rep[p] = L) > 0)
                && new StringBuilder("-1\n") instanceof StringBuilder sb
                && IntStream.rangeClosed(1, 2 * n - 1).allMatch(v -> sb.append(par[v]).append(v < 2 * n - 1 ? ' ' : '\n') != null)
                ? sb.toString() : "");
    }
}
