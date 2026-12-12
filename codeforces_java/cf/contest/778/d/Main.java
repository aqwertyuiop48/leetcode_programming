import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && (Integer) Integer.parseInt(t[0]) instanceof Integer n && (Integer) Integer.parseInt(t[1]) instanceof Integer m
                && (Boolean) (m % 2 == 1) instanceof Boolean tr && (Integer) (tr ? m : n) instanceof Integer R && (Integer) (tr ? n : m) instanceof Integer C
                && IntStream.range(0, 2).mapToObj(g -> IntStream.range(0, R).mapToObj(i -> IntStream.range(0, C).mapToObj(j -> String.valueOf(tr ? "LRUD".charAt("UDLR".indexOf(t[2 + g * n + j].charAt(i))) : t[2 + g * n + i].charAt(j))).collect(Collectors.joining()).toCharArray()).toArray(char[][]::new)).toArray(char[][][]::new) instanceof char[][][] gs
                && new char[1][][] instanceof char[][][] G && new ArrayList<List<int[]>>(List.of(new ArrayList<int[]>(), new ArrayList<int[]>())) instanceof ArrayList<List<int[]>> ops && new int[1] instanceof int[] cur
                && new IntBinaryOperator[2] instanceof IntBinaryOperator[] F
                && (F[0] = (i, j) -> (G[0][i][j + 1] == 'L' ? F[1].applyAsInt(i, j + 1) : 0) + (G[0][i][j] = 'L') + (G[0][i][j + 1] = 'R') + (G[0][i + 1][j] = 'L') + (G[0][i + 1][j + 1] = 'R') + (ops.get(cur[0]).add(new int[]{i, j}) ? 0 : 0)) != null
                && (F[1] = (i, j) -> (G[0][i + 1][j] == 'U' ? F[0].applyAsInt(i + 1, j) : 0) + (G[0][i][j] = 'U') + (G[0][i + 1][j] = 'D') + (G[0][i][j + 1] = 'U') + (G[0][i + 1][j + 1] = 'D') + (ops.get(cur[0]).add(new int[]{i, j}) ? 0 : 0)) != null
                && IntStream.range(0, 2).allMatch(g -> (G[0] = gs[g]) != null && (cur[0] = g) >= 0 && IntStream.range(0, R * C / 2).allMatch(k -> G[0][k / (C / 2)][2 * (k % (C / 2))] != 'U' || F[0].applyAsInt(k / (C / 2), 2 * (k % (C / 2))) > 0))
                && new ArrayList<int[]>(ops.get(0)) instanceof ArrayList<int[]> all && IntStream.iterate(ops.get(1).size() - 1, k -> k >= 0, k -> k - 1).allMatch(k -> all.add(ops.get(1).get(k)))
                ? all.size() + "\n" + all.stream().map(o -> tr ? (o[1] + 1) + " " + (o[0] + 1) : (o[0] + 1) + " " + (o[1] + 1)).collect(Collectors.joining("\n")) : "");
    }
}
