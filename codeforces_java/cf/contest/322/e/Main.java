
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(
            System.in.readAllBytes() instanceof byte[] raw
            && new int[raw.length / 2 + 8] instanceof int[] tk
            && new int[3] instanceof int[] ps
            && IntStream.rangeClosed(0, raw.length).allMatch(i ->
                i < raw.length && raw[i] >= '0' && raw[i] <= '9'
                    ? (ps[0] = ps[0] * 10 + raw[i] - '0') >= 0 && (ps[2] = 1) > 0
                    : (ps[2] != 1 || ((tk[ps[1]++] = ps[0]) >= 0 && (ps[0] = 0) == 0)) && (ps[2] = 0) == 0)
            && Integer.valueOf(tk[0]) instanceof Integer n
            && new int[n + 1] instanceof int[] deg
            && new int[n + 1] instanceof int[] xr
            && IntStream.range(0, n - 1).allMatch(e ->
                ++deg[tk[1 + 2 * e]] > 0 && ++deg[tk[2 + 2 * e]] > 0
                && (xr[tk[1 + 2 * e]] ^= tk[2 + 2 * e]) >= 0 && (xr[tk[2 + 2 * e]] ^= tk[1 + 2 * e]) >= 0)
            && Arrays.copyOf(IntStream.rangeClosed(1, n).filter(i -> deg[i] == 1).toArray(), n + 1) instanceof int[] qu
            && new int[]{(int) IntStream.rangeClosed(1, n).filter(i -> deg[i] == 1).count()} instanceof int[] qt
            && new int[n + 1] instanceof int[] par
            && IntStream.range(0, n - 1).allMatch(i ->
                (par[qu[i]] = xr[qu[i]]) > 0 && (xr[xr[qu[i]]] ^= qu[i]) >= 0
                && (--deg[par[qu[i]]] != 1 || (qu[qt[0]++] = par[qu[i]]) > 0))
            && (qu[n - 1] = IntStream.rangeClosed(1, n).filter(v -> par[v] == 0).findFirst().orElse(1)) > 0
            && new int[n + 1] instanceof int[] or
            && new int[n + 1] instanceof int[] two
            && new int[n + 1] instanceof int[] lab
            && IntStream.range(0, n).allMatch(i ->
                Integer.valueOf(qu[i]) instanceof Integer v
                && (lab[v] = Integer.numberOfTrailingZeros(~or[v] & (two[v] == 0 ? -1 : -(Integer.highestOneBit(two[v]) << 1)))) >= 0
                && (par[v] == 0 || Integer.valueOf((or[v] & -(1 << lab[v])) | (1 << lab[v])) instanceof Integer mk
                    && (two[par[v]] |= or[par[v]] & mk) >= 0 && (or[par[v]] |= mk) != 0))
            && Integer.valueOf(IntStream.rangeClosed(1, n).map(i -> lab[i]).max().getAsInt()) instanceof Integer top
            ? IntStream.rangeClosed(1, n).mapToObj(i -> String.valueOf((char) ('A' + top - lab[i]))).collect(Collectors.joining(" ")) : "");
    }
}
