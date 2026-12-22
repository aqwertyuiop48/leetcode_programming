import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw
            && new long[raw.length / 2 + 4] instanceof long[] vals && new long[4] instanceof long[] pr
            && IntStream.rangeClosed(0, raw.length).map(i -> ((i < raw.length && raw[i] > 47 && raw[i] < 58)
                ? (pr[0] = pr[0] * 10 + raw[i] - 48) >= 0 && (pr[2] = 1) > 0
                : (i < raw.length && raw[i] == 63) ? (pr[2] = 1) > 0
                : (i < raw.length && raw[i] == 43) ? (pr[0] = 1) > 0 && (pr[2] = 1) > 0
                : (i < raw.length && raw[i] == 45) ? (pr[3] = 1) > 0 && (pr[2] = 1) > 0
                : pr[2] == 0 || ((vals[(int) pr[1]++] = pr[3] == 1 ? -pr[0] : pr[0]) != Long.MAX_VALUE && (pr[0] = 0) == 0 && (pr[2] = 0) == 0 && (pr[3] = 0) == 0)) ? 0 : 1).sum() == 0
            && Integer.valueOf((int) vals[0]) instanceof Integer n && Integer.valueOf((int) vals[1]) instanceof Integer m && Integer.valueOf((int) vals[2]) instanceof Integer q
            && new int[m] instanceof int[] len && new int[m] instanceof int[] fs && new int[]{3 + n, 0} instanceof int[] cu
            && IntStream.range(0, m).map(j -> ((len[j] = (int) vals[cu[0]]) >= 0 && (fs[j] = cu[1]) >= 0 && (cu[1] += len[j]) >= 0 && (cu[0] += len[j] + 1) > 0) ? 0 : 1).sum() == 0
            && new int[cu[1]] instanceof int[] fl && new int[cu[1]] instanceof int[] sid
            && IntStream.range(0, m).filter(j -> len[j] > 0 && (sid[fs[j]] = j) >= 0).count() >= 0
            && IntStream.range(1, fl.length).filter(p -> (sid[p] = Math.max(sid[p], sid[p - 1])) >= 0).count() >= 0
            && IntStream.range(0, fl.length).filter(p -> (fl[p] = (int) vals[4 + n + sid[p] + p]) > 0).count() >= 0
            && IntStream.range(0, m).filter(j -> len[j] > 1000).toArray() instanceof int[] hv && Integer.valueOf(hv.length) instanceof Integer hc
            && IntStream.range(0, m).map(j -> -1).toArray() instanceof int[] hid && IntStream.range(0, hc).filter(h -> (hid[hv[h]] = h) >= 0).count() >= 0
            && new int[m * hc] instanceof int[] inter && new int[n + 1] instanceof int[] stamp && new long[hc] instanceof long[] lazy && new long[hc] instanceof long[] hsum && new long[n + 1] instanceof long[] a
            && IntStream.rangeClosed(1, n).filter(i -> (a[i] = vals[2 + i]) > Long.MIN_VALUE).count() >= 0
            && IntStream.range(0, hc).filter(h -> IntStream.range(0, len[hv[h]]).filter(t -> (stamp[fl[fs[hv[h]] + t]] = h + 1) > 0).count() >= 0
                && (hsum[h] = IntStream.range(0, len[hv[h]]).mapToLong(t -> a[fl[fs[hv[h]] + t]]).sum()) > Long.MIN_VALUE
                && IntStream.range(0, fl.length).filter(p -> stamp[fl[p]] == h + 1 && ++inter[sid[p] * hc + h] > 0).count() >= 0).count() >= 0
            ? IntStream.range(0, q).mapToObj(i -> vals[cu[0]] == 0
                ? (cu[0] += 2) > 0 && Integer.valueOf((int) vals[cu[0] - 1] - 1) instanceof Integer k
                    && Long.valueOf((hid[k] >= 0 ? hsum[hid[k]] : IntStream.range(fs[k], fs[k] + len[k]).mapToLong(t -> a[fl[t]]).sum()) + IntStream.range(0, hc).mapToLong(h -> lazy[h] * inter[k * hc + h]).sum()) instanceof Long res ? res + "\n" : ""
                : (cu[0] += 3) > 0 && Integer.valueOf((int) vals[cu[0] - 2] - 1) instanceof Integer k && Long.valueOf(vals[cu[0] - 1]) instanceof Long x
                    && (hid[k] >= 0 ? (lazy[hid[k]] += x) > Long.MIN_VALUE
                        : IntStream.range(fs[k], fs[k] + len[k]).mapToLong(t -> a[fl[t]] += x).sum() * 0 == 0 && IntStream.range(0, hc).mapToLong(h -> hsum[h] += x * inter[k * hc + h]).sum() * 0 == 0) ? "" : "").collect(Collectors.joining()) : "");
    }
}
