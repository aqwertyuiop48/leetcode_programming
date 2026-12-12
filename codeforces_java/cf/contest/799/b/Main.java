import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 4] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && Arrays.copyOfRange(o, 1, 1 + n) instanceof int[] p
                && (Integer) o[1 + 3 * n] instanceof Integer m
                && new int[4][] instanceof int[][] byc
                && IntStream.rangeClosed(1, 3).allMatch(c -> (byc[c] = IntStream.range(0, n).filter(i -> o[1 + n + i] == c || o[1 + 2 * n + i] == c)
                        .boxed().sorted(Comparator.comparingInt(i -> p[i])).mapToInt(Integer::intValue).toArray()) != null)
                && new boolean[n] instanceof boolean[] sold && new int[4] instanceof int[] ptr && new StringBuilder() instanceof StringBuilder sb
                && IntStream.range(0, m).allMatch(j -> (Integer) o[2 + 3 * n + j] instanceof Integer c
                        && (IntStream.range(0, n).anyMatch(z -> !(ptr[c] < byc[c].length && sold[byc[c][ptr[c]]] && ++ptr[c] > 0)) || true)
                        && sb.append(ptr[c] >= byc[c].length ? -1 : (sold[byc[c][ptr[c]]] = true) ? p[byc[c][ptr[c]++]] : 0).append(j + 1 < m ? ' ' : '\n') != null)
                ? sb.toString() : "");
    }
}
