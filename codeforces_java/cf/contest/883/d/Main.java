import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && (Integer) Integer.parseInt(t[0]) instanceof Integer n && t[1] instanceof String s
                && IntStream.range(0, n).filter(i -> s.charAt(i) == 'P').map(i -> i + 1).toArray() instanceof int[] P && (Integer) P.length instanceof Integer m
                && (Integer) (int) IntStream.range(0, n).filter(i -> s.charAt(i) == '*').count() instanceof Integer total && (Integer) (s.indexOf('*') + 1) instanceof Integer first && (Integer) (s.lastIndexOf('*') + 1) instanceof Integer last
                && new int[n + 2] instanceof int[] nxt && (nxt[n] = n + 5) > 0 && IntStream.range(0, n).allMatch(z -> (nxt[n - 1 - z] = s.charAt(n - 1 - z) == '*' ? n - z : nxt[n - z]) > 0)
                && ((IntPredicate) (T -> new int[]{0, -1} instanceof int[] fs && IntStream.range(0, m).allMatch(i -> (Integer) nxt[Math.min(fs[0], n)] instanceof Integer ns
                        && (Integer) Math.max(fs[0], Math.max(ns > P[i] ? P[i] + T : 0, Math.max(ns >= P[i] - T ? P[i] : 0, i >= 1 && fs[1] >= 0 && nxt[Math.min(fs[1], n)] >= P[i] - T ? Math.max(P[i], P[i - 1] + T) : 0))) instanceof Integer v
                        && (fs[1] = fs[0]) >= 0 && (fs[0] = Math.min(v, n)) >= 0) && fs[0] >= last)) instanceof IntPredicate ok
                && new int[]{0, n} instanceof int[] lh && IntStream.range(0, 22).allMatch(z -> lh[0] >= lh[1] || (Integer) ((lh[0] + lh[1]) / 2) instanceof Integer mid && (ok.test(mid) ? (lh[1] = mid) >= 0 : (lh[0] = mid + 1) > 0))
                ? m >= 2 ? total + " " + lh[0]
                        : (Integer) (int) IntStream.range(0, P[0] - 1).filter(i -> s.charAt(i) == '*').count() instanceof Integer cl && (Integer) (total - cl) instanceof Integer cr
                                ? cl > cr ? cl + " " + (P[0] - first) : cr > cl ? cr + " " + (last - P[0]) : cl + " " + Math.min(P[0] - first, last - P[0]) : ""
                : "");
    }
}
