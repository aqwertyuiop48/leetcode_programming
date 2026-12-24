import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw
            && new int[(raw.length + 1) / 2 + 2] instanceof int[] v
            && new long[]{0, 0} instanceof long[] st
            && IntStream.range(0, raw.length + 1).filter(i -> i < raw.length && raw[i] >= '0' ? (st[0] = st[0] * 10 + raw[i] - '0') < 0 : i > 0 && raw[i - 1] >= '0' && (v[(int) st[1]++] = (int) st[0]) >= 0 && (st[0] = 0) == 0).count() >= 0
            && Integer.valueOf(v[0]) instanceof Integer n
            && Integer.valueOf(v[1]) instanceof Integer k
            && Arrays.copyOfRange(v, 2, 2 + k * n) instanceof int[] D
            && IntStream.range(0, k * n).allMatch(t -> D[t] >= 0 && D[t] < n)
            && IntStream.range(0, k).allMatch(i -> IntStream.range(0, n).filter(x -> D[i * n + x] == 0).count() == 1)
            && IntStream.range(0, k).map(i -> IntStream.range(0, n).filter(x -> D[i * n + x] == 0).findFirst().getAsInt()).toArray() instanceof int[] src
            && IntStream.range(0, k).mapToObj(i -> IntStream.range(0, D[src[i]] + 1).map(t -> -1).toArray()).toArray(int[][]::new) instanceof int[][] pathV
            && IntStream.range(0, k).allMatch(i -> IntStream.range(0, n).filter(x -> D[x] + D[i * n + x] == D[src[i]]).allMatch(x -> pathV[i][D[x]] < 0 && (pathV[i][D[x]] = x) >= 0))
            && IntStream.range(0, k).allMatch(i -> Arrays.stream(pathV[i]).allMatch(x -> x >= 0))
            && IntStream.range(0, n).map(x -> -1).toArray() instanceof int[] par
            && new boolean[n] instanceof boolean[] sk
            && IntStream.range(0, k).filter(i -> IntStream.range(0, pathV[i].length).filter(t -> (sk[pathV[i][t]] = true) && (t == 0 || (par[pathV[i][t]] = pathV[i][t - 1]) >= 0)).count() >= 0).count() >= 0
            && new boolean[]{false} instanceof boolean[] bad
            && IntStream.range(0, n).map(x -> sk[x] ? 0 : IntStream.range(0, k).map(i -> (D[x] + D[src[i]] - D[i * n + x]) * 256 + i).max().getAsInt()).toArray() instanceof int[] best
            && IntStream.range(0, n).filter(x -> !sk[x] && ((best[x] >> 8) < 0 || ((best[x] >> 8) >> 1) >= pathV[best[x] & 255].length || D[x] - ((best[x] >> 8) >> 1) < 1)).count() == 0
            && IntStream.range(0, n).map(x -> sk[x] ? 0 : pathV[best[x] & 255][(best[x] >> 8) >> 1]).toArray() instanceof int[] att
            && IntStream.range(0, n).map(x -> sk[x] ? 0 : D[x] - ((best[x] >> 8) >> 1)).toArray() instanceof int[] hh
            && new HashMap<Long, Integer>() instanceof HashMap<Long, Integer> rep
            && IntStream.range(0, n).filter(x -> !sk[x] && rep.putIfAbsent((long) att[x] * n + hh[x], x) == null).count() >= 0
            && IntStream.range(0, n).filter(x -> !sk[x] && (par[x] = hh[x] == 1 ? att[x] : rep.getOrDefault((long) att[x] * n + hh[x] - 1, -1)) >= -1).count() >= 0
            && IntStream.range(0, n).allMatch(x -> x == src[0] || par[x] >= 0)
            && IntStream.range(0, n).allMatch(x -> x == src[0] || D[par[x]] == D[x] - 1)
            && IntStream.range(0, n).boxed().sorted(Comparator.comparingInt(x -> D[x])).mapToInt(x -> x).toArray() instanceof int[] ord
            && new int[n] instanceof int[] mark
            && new int[n] instanceof int[] dist
            && IntStream.range(0, k).allMatch(i -> IntStream.range(1, pathV[i].length).allMatch(t -> par[pathV[i][t]] == pathV[i][t - 1])
                && IntStream.range(0, pathV[i].length).filter(t -> (mark[pathV[i][t]] = i + 1) > 0).count() >= 0
                && IntStream.range(0, n).filter(h -> (dist[ord[h]] = mark[ord[h]] == i + 1 ? D[src[i]] - D[ord[h]] : dist[par[ord[h]]] + 1) >= 0).count() >= 0
                && IntStream.range(0, n).allMatch(x -> dist[x] == D[i * n + x]))
            ? IntStream.range(0, n).filter(x -> x != src[0]).mapToObj(x -> (x + 1) + " " + (par[x] + 1)).collect(Collectors.joining("\n"))
            : "-1");
    }
}
