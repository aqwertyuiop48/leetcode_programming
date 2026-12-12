import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer m && (Integer) Integer.highestOneBit(2 * m) instanceof Integer S && new int[2 * S] instanceof int[] sm && new int[2 * S] instanceof int[] sf && new int[m + 1] instanceof int[] val
                && new int[]{1} instanceof int[] ptr
                ? IntStream.range(0, m).mapToObj(i -> (Integer) o[ptr[0]] instanceof Integer p && (Integer) o[ptr[0] + 1] instanceof Integer t && (ptr[0] += t == 1 ? 3 : 2) > 0
                        && (t == 0 || (val[p] = o[ptr[0] - 1]) >= 0) && (sm[S + p - 1] = sf[S + p - 1] = t == 1 ? 1 : -1) != 0
                        && Stream.iterate((S + p - 1) / 2, v -> v > 0, v -> v / 2).allMatch(v -> (sm[v] = sm[2 * v] + sm[2 * v + 1]) + (sf[v] = Math.max(sf[2 * v + 1], sm[2 * v + 1] + sf[2 * v])) > -1e9)
                        && new int[]{1, 0} instanceof int[] cur
                        ? sf[1] < 1 ? "-1" : Stream.iterate(0, z -> cur[0] < S, z -> z).allMatch(z -> sf[2 * cur[0] + 1] + cur[1] >= 1 ? (cur[0] = 2 * cur[0] + 1) > 0 : (cur[1] += sm[2 * cur[0] + 1]) + (cur[0] = 2 * cur[0]) > -1e9) ? String.valueOf(val[cur[0] - S + 1]) : "" : "").collect(Collectors.joining("\n")) : "");
    }
}
