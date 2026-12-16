import java.math.BigInteger;
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer m
                && IntStream.range(0, n).mapToObj(i -> sc.next()).toArray(String[]::new) instanceof String[] S && (Integer) sc.nextInt() instanceof Integer q
                && IntStream.range(0, q).mapToObj(i -> sc.next()).toArray(String[]::new) instanceof String[] Q && (Integer) (n + q) instanceof Integer W
                && IntStream.range(0, m).mapToObj(i -> IntStream.range(0, W).map(col -> col < n ? S[col].charAt(i) - 'a' : Q[col - n].charAt(i) - 'a').toArray()).toArray(int[][]::new) instanceof int[][] A
                && new int[]{0, 1, 3, 2, 4} instanceof int[] inv && new int[1] instanceof int[] st
                && IntStream.range(0, n).allMatch(c -> IntStream.range(st[0], m).filter(i -> A[i][c] != 0).findFirst() instanceof OptionalInt o && o.isPresent()
                        ? (Integer) o.getAsInt() instanceof Integer pr && A[st[0]] instanceof int[] tmp && (A[st[0]] = A[pr]) != null && (A[pr] = tmp) != null && (Integer) inv[A[st[0]][c]] instanceof Integer iv
                        && IntStream.range(st[0] + 1, m).filter(j -> A[j][c] != 0).allMatch(j -> (Integer) ((5 - A[j][c] * iv % 5) % 5) instanceof Integer g && A[j] instanceof int[] rj && A[st[0]] instanceof int[] pv
                                && IntStream.range(c, W).map(col -> rj[col] = (rj[col] + g * pv[col]) % 5).sum() >= 0)
                        && ++st[0] > 0 : true)
                ? IntStream.range(0, q).mapToObj(k -> IntStream.range(st[0], m).allMatch(i -> A[i][n + k] == 0)
                        ? BigInteger.valueOf(5).modPow(BigInteger.valueOf(n - st[0]), BigInteger.valueOf(1000000007)).toString() : "0").collect(Collectors.joining("\n")) : "");
    }
}
