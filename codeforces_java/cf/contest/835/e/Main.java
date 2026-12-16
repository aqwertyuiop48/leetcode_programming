import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.print(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n
                && (Integer) sc.nextInt() instanceof Integer x && (Integer) sc.nextInt() instanceof Integer y
                && new int[n + 1] instanceof int[] buf && new int[4] instanceof int[] st
                && ((IntBinaryOperator) ((f, t) -> (new StringBuilder("? ").append(t - f) instanceof StringBuilder sb
                        && IntStream.range(f, t).allMatch(i -> sb.append(' ').append(buf[i]) != null)
                        && !System.out.printf("%s%n", sb).checkError()
                        && (Integer) sc.nextInt() instanceof Integer r
                        && (r >= 0 || IntStream.of(0).peek(w -> System.exit(0)).sum() >= 0)
                        && (((t - f) & 1) == 0 ? r != 0 : r - y == 0)) ? 1 : 0)) instanceof IntBinaryOperator ask
                && IntStream.range(0, 32 - Integer.numberOfLeadingZeros(n - 1)).allMatch(b -> (st[1] = 0) == 0
                        && IntStream.rangeClosed(1, n).filter(i -> (((i - 1) >> b) & 1) == 1).allMatch(i -> (buf[st[1]++] = i) > 0)
                        && (ask.applyAsInt(0, st[1]) == 0 || (st[0] |= 1 << b) > 0))
                && (Integer) Integer.numberOfTrailingZeros(st[0]) instanceof Integer d
                && (Integer) (IntStream.rangeClosed(1, n).filter(i -> (((i - 1) >> d) & 1) == 1).count() * 2 <= n ? 1 : 0) instanceof Integer s
                && (st[1] = 0) == 0
                && IntStream.rangeClosed(1, n).filter(i -> (((i - 1) >> d) & 1) == s).allMatch(i -> (buf[st[1]++] = i) > 0)
                && (st[2] = 0) == 0 && (st[3] = st[1]) > 0
                && IntStream.range(0, 12).allMatch(z -> st[3] - st[2] <= 1 || (Integer) ((st[2] + st[3]) / 2) instanceof Integer m
                        && (ask.applyAsInt(st[2], m) == 1 ? (st[3] = m) > 0 : (st[2] = m) > 0))
                && (Integer) (buf[st[2]] - 1) instanceof Integer p && (Integer) (p ^ st[0]) instanceof Integer q
                ? "! " + (Math.min(p, q) + 1) + " " + (Math.max(p, q) + 1) + "\n" : "");
    }
}
