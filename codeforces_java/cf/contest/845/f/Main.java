import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer m
                && IntStream.range(0, n).mapToObj(i -> sc.next()).toArray(String[]::new) instanceof String[] s
                && (Integer) Math.max(n, m) instanceof Integer R && (Integer) Math.min(n, m) instanceof Integer W && (Integer) (1 << (W + 2)) instanceof Integer S
                && new int[][]{new int[S], new int[S]} instanceof int[][] dp && (dp[0][0] = 1) > 0 && (Integer) 1000000007 instanceof Integer P
                && IntStream.range(0, R * W).allMatch(t -> (Integer) (t / W) instanceof Integer i && (Integer) (t % W) instanceof Integer j
                        && (int[]) dp[t & 1] instanceof int[] cur && (int[]) dp[1 - (t & 1)] instanceof int[] nxt
                        && (Boolean) (m <= n ? s[i].charAt(j) == 'x' : s[j].charAt(i) == 'x') instanceof Boolean wall
                        && IntStream.range(0, S).allMatch(k -> (nxt[k] = 0) == 0)
                        && IntStream.range(0, S).allMatch(idx -> cur[idx] == 0 || ((Integer) cur[idx] instanceof Integer v && (Integer) (idx >> 2) instanceof Integer mask && (Integer) (idx >> 1 & 1) instanceof Integer r && (Integer) (idx & 1) instanceof Integer u
                                && (wall
                                        ? (nxt[(mask & ~(1 << j)) << 2 | u] = (nxt[(mask & ~(1 << j)) << 2 | u] + v) % P) >= 0
                                        : (nxt[(mask | 1 << j) << 2 | (j == W - 1 ? 0 : 2) | u] = (nxt[(mask | 1 << j) << 2 | (j == W - 1 ? 0 : 2) | u] + v) % P) >= 0
                                                && ((r == 1 || (mask >> j & 1) == 1) ? (nxt[mask << 2 | (j == W - 1 ? 0 : r << 1) | u] = (nxt[mask << 2 | (j == W - 1 ? 0 : r << 1) | u] + v) % P) >= 0
                                                        : u == 1 || (nxt[mask << 2 | (j == W - 1 ? 0 : r << 1) | 1] = (nxt[mask << 2 | (j == W - 1 ? 0 : r << 1) | 1] + v) % P) >= 0))))
                        )
                ? IntStream.range(0, S).mapToLong(k -> dp[(R * W) & 1][k]).sum() % P : "");
    }
}
