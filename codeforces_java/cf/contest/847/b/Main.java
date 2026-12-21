
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && new int[n + 2] instanceof int[] tl && new int[n + 2] instanceof int[] sq && new int[n + 2] instanceof int[] st && new int[n + 2] instanceof int[] ord && new int[4] instanceof int[] b
                && IntStream.range(0, n).allMatch(i -> (b[0] = 0) == 0 && (b[1] = n) > 0
                        && (IntStream.range(0, 20).anyMatch(z -> b[0] >= b[1] || ((tl[(b[2] = (b[0] + b[1]) / 2)] < o[i + 1] ? (b[1] = b[2]) : (b[0] = b[2] + 1)) < 0)) || true)
                        && (tl[b[0]] = o[i + 1]) > 0 && (sq[i] = b[0]) >= 0 && ++st[b[0] + 1] > 0 && (b[3] = Math.max(b[3], b[0] + 1)) > 0)
                && IntStream.range(0, n + 1).allMatch(s -> (st[s + 1] += st[s]) >= 0)
                && new int[n + 2] instanceof int[] ps2 && IntStream.range(0, n + 1).allMatch(s -> (ps2[s] = st[s]) >= 0)
                && IntStream.range(0, n).allMatch(i -> (ord[ps2[sq[i]]++] = o[i + 1]) > 0)
                ? IntStream.range(0, b[3]).mapToObj(s -> IntStream.range(st[s], st[s + 1]).mapToObj(j -> "" + ord[j]).collect(Collectors.joining(" "))).collect(Collectors.joining("\n")) : "");
    }
}
