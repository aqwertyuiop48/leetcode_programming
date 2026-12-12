import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && Arrays.copyOfRange(o, 1, 1 + n) instanceof int[] a
                && (Integer) Arrays.stream(a).max().getAsInt() instanceof Integer mxA
                && IntStream.range(0, Math.max(1, n - 1)).map(i -> n == 1 ? 0 : Math.min(a[i], a[i + 1])).toArray() instanceof int[] c
                && new int[n + 2] instanceof int[] res && (res[1] = mxA) > 0
                && (Integer) (n % 2 == 0 ? n : n - 1) instanceof Integer LE && (Integer) (n % 2 == 1 ? n : n - 1) instanceof Integer LO
                && new int[]{Math.max(0, LE / 2 - 1), n - Math.max(1, LE / 2), 0} instanceof int[] pe
                && new int[]{Math.max(0, (LO - 1) / 2 - 1), n - 1 - (LO - 1) / 2, 0} instanceof int[] po
                && (LE < 2 || IntStream.rangeClosed(pe[0], pe[1]).allMatch(j -> (pe[2] = Math.max(pe[2], a[j])) >= 0))
                && (LE < 2 || IntStream.iterate(LE, L -> L >= 2, L -> L - 2).allMatch(L -> (res[L] = pe[2]) >= 0
                        && (L == 2 || (pe[2] = Math.max(pe[2], Math.max(a[--pe[0]], a[++pe[1]]))) >= 0)))
                && (LO < 3 || IntStream.rangeClosed(po[0], po[1]).allMatch(j -> (po[2] = Math.max(po[2], c[j])) >= 0))
                && (LO < 3 || IntStream.iterate(LO, L -> L >= 3, L -> L - 2).allMatch(L -> (res[L] = po[2]) >= 0
                        && (L == 3 || (po[2] = Math.max(po[2], Math.max(c[--po[0]], c[++po[1]]))) >= 0)))
                ? IntStream.range(0, n).mapToObj(k -> String.valueOf(res[n - k])).collect(Collectors.joining(" ")) + "\n" : "");
    }
}
