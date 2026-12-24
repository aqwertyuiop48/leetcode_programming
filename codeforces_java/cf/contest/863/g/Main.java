import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer m
                && IntStream.range(0, m).map(i -> sc.nextInt()).toArray() instanceof int[] a && IntStream.range(0, m).map(i -> sc.nextInt()).toArray() instanceof int[] b
                && (Integer) IntStream.of(a).reduce(1, (x, y) -> x * y) instanceof Integer P
                && (Integer) (P % 2 == 0 ? IntStream.range(0, m).filter(i -> a[i] % 2 == 0).findFirst().getAsInt() : 0) instanceof Integer e
                && IntStream.range(0, m).filter(i -> i != e).toArray() instanceof int[] oth && (Integer) a[e] instanceof Integer R && (Integer) (P / R) instanceof Integer C && (Integer) (m - 1) instanceof Integer k
                && new int[k] instanceof int[] d && new int[k] instanceof int[] dir && new int[k] instanceof int[] w
                && IntStream.range(0, k).map(j -> (dir[j] = 1) + (w[j] = j == 0 ? 1 : w[j - 1] * a[oth[j - 1]])).sum() >= 0
                && (Integer) IntStream.range(0, k).map(j -> (b[oth[j]] - 1) * w[j]).sum() instanceof Integer tc
                && new int[]{0, tc == 0 ? 0 : -1} instanceof int[] st && new int[C] instanceof int[] mvD && new int[C] instanceof int[] mvS
                && IntStream.range(0, C - 1).map(t -> (Integer) IntStream.range(0, k).filter(j -> d[j] + dir[j] >= 0 && d[j] + dir[j] < a[oth[j]]).findFirst().getAsInt() instanceof Integer i
                    ? IntStream.range(0, i).map(j -> dir[j] = -dir[j]).sum() + (d[i] += dir[i]) + (mvD[t] = oth[i]) + (mvS[t] = dir[i]) + (st[0] += dir[i] * w[i]) + (st[0] == tc ? st[1] = t + 1 : 0) : 0).sum() > Integer.MIN_VALUE
                && (Integer) (b[e] - 1) instanceof Integer r0 && (Integer) st[1] instanceof Integer c0
                && ((IntUnaryOperator) u -> u < C ? u : (Integer) (u - C) instanceof Integer v ? v < (R - 1) * (C - 1)
                    ? (v / (C - 1) + 1) * C + ((v / (C - 1) + 1) % 2 == 1 ? C - 1 - v % (C - 1) : 1 + v % (C - 1)) : (R - 1 - (v - (R - 1) * (C - 1))) * C : 0) instanceof IntUnaryOperator cy
                && (Integer) (P % 2 == 0 ? IntStream.range(0, P).filter(t -> cy.applyAsInt(t) == r0 * C + c0).findFirst().getAsInt() : 0) instanceof Integer s
                && (Boolean) (r0 % 2 == 1 && C == 3 && R > 3) instanceof Boolean tr
                && (Integer) (tr ? C : R) instanceof Integer R2 && (Integer) (tr ? R : C) instanceof Integer C2 && (Integer) (tr ? c0 : r0) instanceof Integer r2 && (Integer) (tr ? r0 : c0) instanceof Integer c2
                && (Boolean) (r2 % 2 == 0 && r2 == R2 - 1) instanceof Boolean fr
                && (Boolean) ((r2 % 2 == 0 && c2 == C2 - 1) || (r2 % 2 == 1 && c2 == C2 - 2 && C2 > 3)) instanceof Boolean fc
                && (Integer) (fr ? R2 - 1 - r2 : r2) instanceof Integer r3 && (Integer) (fc ? C2 - 1 - c2 : c2) instanceof Integer c3
                && (Integer) (C2 - 1 - c3) instanceof Integer W && (Integer) (r3 + 1) instanceof Integer q && (Integer) (R2 - q) instanceof Integer H && (Boolean) (q % 2 == 1) instanceof Boolean A
                && (Integer) (R2 * W) instanceof Integer n2
                && ((IntUnaryOperator) t -> (Integer) (t < q ? (r3 - t) * C2 + c3
                    : (Integer) (t - q) instanceof Integer t1 ? t1 < n2
                        ? t1 < q * W ? A ? (t1 / W) * C2 + c3 + 1 + ((t1 / W) % 2 == 0 ? t1 % W : W - 1 - t1 % W) : ((t1 / q) % 2 == 0 ? t1 % q : q - 1 - t1 % q) * C2 + c3 + 1 + t1 / q
                        : (Integer) (t1 - q * W) instanceof Integer t2 ? t2 < H ? (q + t2) * C2 + c3 + W
                            : (Integer) (t2 - H) instanceof Integer t3 ? A ? ((t3 / H) % 2 == 0 ? R2 - 1 - t3 % H : q + t3 % H) * C2 + c3 + W - 1 - t3 / H
                                : (R2 - 1 - t3 / (W - 1)) * C2 + c3 + 1 + ((t3 / (W - 1)) % 2 == 0 ? W - 2 - t3 % (W - 1) : t3 % (W - 1)) : 0 : 0
                        : (Integer) (t1 - n2) instanceof Integer t3b ? t3b < H ? (q + t3b) * C2 + c3
                            : (Integer) (t3b - H) instanceof Integer t4 ? (R2 - 1 - t4 / c3) * C2 + ((t4 / c3) % 2 == 0 ? c3 - 1 - t4 % c3 : t4 % c3) : 0 : 0 : 0) instanceof Integer z
                    ? (Integer) (fr ? R2 - 1 - z / C2 : z / C2) instanceof Integer x && (Integer) (fc ? C2 - 1 - z % C2 : z % C2) instanceof Integer y ? tr ? y * C + x : x * C + y : 0 : 0) instanceof IntUnaryOperator pf
                && ((IntUnaryOperator) t -> P % 2 == 0 ? cy.applyAsInt((s + t) % P) : pf.applyAsInt(t)) instanceof IntUnaryOperator g
                ? m == 1 ? a[0] == 2 ? "Cycle\n" + (b[0] == 1 ? "inc 1\ndec 1" : "dec 1\ninc 1") : b[0] == 1 ? "Path\n" + "inc 1\n".repeat(a[0] - 2) + "inc 1" : b[0] == a[0] ? "Path\n" + "dec 1\n".repeat(a[0] - 2) + "dec 1" : "No"
                : P % 2 == 1 && IntStream.range(0, m).map(i -> b[i] - 1).sum() % 2 == 1 ? "No"
                    : (P % 2 == 0 ? "Cycle\n" : "Path\n") + IntStream.range(0, P % 2 == 0 ? P : P - 1).mapToObj(t -> (Integer) g.applyAsInt(t) instanceof Integer u && (Integer) g.applyAsInt(t + 1) instanceof Integer v
                        ? u / C != v / C ? (v / C > u / C ? "inc " : "dec ") + (e + 1) : v % C == u % C + 1 ? (mvS[u % C] > 0 ? "inc " : "dec ") + (mvD[u % C] + 1) : (mvS[v % C] > 0 ? "dec " : "inc ") + (mvD[v % C] + 1) : "").collect(Collectors.joining("\n")) : "");
    }
}
