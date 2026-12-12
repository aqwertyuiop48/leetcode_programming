import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.print(new Scanner(System.in) instanceof Scanner sc
                && IntStream.range(0, 10000).filter(x -> String.format("%04d", x).chars().distinct().count() == 4).toArray() instanceof int[] A
                && Arrays.stream(A).map(x -> String.format("%04d", x).chars().map(ch -> 1 << (ch - 48)).sum()).toArray() instanceof int[] M
                && Arrays.stream(A).flatMap(x -> String.format("%04d", x).chars()).toArray() instanceof int[] dg
                && (IntBinaryOperator) ((a, b) -> ((dg[4 * a] == dg[4 * b] ? 9 : 0) + (dg[4 * a + 1] == dg[4 * b + 1] ? 9 : 0) + (dg[4 * a + 2] == dg[4 * b + 2] ? 9 : 0) + (dg[4 * a + 3] == dg[4 * b + 3] ? 9 : 0)) + Integer.bitCount(M[a] & M[b])) instanceof IntBinaryOperator S
                && new int[][]{IntStream.range(0, A.length).toArray()} instanceof int[][] cand && new int[3] instanceof int[] st
                && Stream.generate(() -> 0).takeWhile(z -> st[0] == 0).allMatch(z -> new boolean[A.length] instanceof boolean[] inC && Arrays.stream(cand[0]).allMatch(x -> inC[x] = true)
                        && (Integer) (cand[0].length == 1 ? cand[0][0] : st[1]++ == 0 ? 1 : st[1] == 2 ? new int[]{1768, 640, 560, 513, 70, 0, 0, 0, 0, 0, 9, 9, 9, 70, 0, 0, 0, 0, 0, 0, 65, 65, 0, 0, 0, 0, 0, 0, 0, 0, 9}[st[2]]
                            : IntStream.range(0, A.length).mapToObj(j -> new int[50] instanceof int[] bk ? new int[]{Arrays.stream(cand[0]).map(x -> ++bk[S.applyAsInt(j, x)]).max().getAsInt() * 2 + (inC[j] ? 0 : 1), j} : null)
                                .min(Comparator.comparingInt(v -> v[0])).get()[1]) instanceof Integer g
                        && !System.out.printf("%04d%n", A[g]).checkError() && (Integer) sc.nextInt() instanceof Integer b && (Integer) sc.nextInt() instanceof Integer c
                        && (st[2] = b * 10 + c) >= 0 && (b == 4 ? (st[0] = 1) > 0 : (cand[0] = Arrays.stream(cand[0]).filter(x -> S.applyAsInt(g, x) == b * 10 + c).toArray()) != null))
                ? "" : "");
    }
}
