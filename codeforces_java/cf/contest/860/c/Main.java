import java.math.*;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new String(raw).trim().split("\\s+") instanceof String[] t
                && (Integer) Integer.parseInt(t[0]) instanceof Integer n
                && (Integer) (int) IntStream.range(0, n).filter(i -> t[2 + 2 * i].equals("1")).count() instanceof Integer e
                && IntStream.range(0, n).map(i -> t[1 + 2 * i].matches("[1-9][0-9]{0,5}") && Integer.parseInt(t[1 + 2 * i]) <= n ? Integer.parseInt(t[1 + 2 * i]) : 0).toArray() instanceof int[] vl
                && IntStream.range(0, n).map(i -> t[2 + 2 * i].equals("1") ? 1 : 0).toArray() instanceof int[] ty
                && new boolean[n + 2] instanceof boolean[] occ
                && IntStream.range(0, n).filter(i -> vl[i] > 0 && (occ[vl[i]] = true)).count() >= 0
                && new int[n + 2] instanceof int[] w1 && new int[n + 2] instanceof int[] w0 && new int[n + 2] instanceof int[] fe && new int[n + 2] instanceof int[] fr
                && new String[n + 2] instanceof String[] o1 && new String[n + 2] instanceof String[] o0 && new int[6] instanceof int[] st
                && IntStream.range(0, n).filter(i -> vl[i] > 0
                        ? (ty[i] == 1 ? vl[i] > e && (w1[st[0]++] = vl[i]) > 0 : vl[i] <= e && (w0[st[1]++] = vl[i]) > 0)
                        : (ty[i] == 1 ? (o1[st[4]++] = t[1 + 2 * i]) != null : (o0[st[5]++] = t[1 + 2 * i]) != null)).count() >= 0
                && IntStream.rangeClosed(1, n).filter(v -> !occ[v] && (v <= e ? (fe[st[2]++] = v) > 0 : (fr[st[3]++] = v) > 0)).count() >= 0
                && IntStream.range(0, n).mapToObj(i -> t[1 + 2 * i]).collect(Collectors.toSet()) instanceof Set<String> nms
                && IntStream.range(0, 200000).mapToObj(i -> "x" + String.format("%05d", i)).filter(s -> !nms.contains(s)).findFirst().get() instanceof String tmp
                && new StringBuilder() instanceof StringBuilder sb
                && (IntStream.range(0, 2 * n + 5).anyMatch(z -> !(st[0] > 0 && st[2] > 0
                        ? ((Integer) w1[--st[0]] instanceof Integer sa && (Integer) fe[--st[2]] instanceof Integer qa
                                && sb.append("move ").append(sa).append(' ').append(qa).append('\n').length() > 0 && (fr[st[3]++] = sa) > 0)
                        : st[1] > 0 && st[3] > 0
                        ? ((Integer) w0[--st[1]] instanceof Integer sb2 && (Integer) fr[--st[3]] instanceof Integer qb
                                && sb.append("move ").append(sb2).append(' ').append(qb).append('\n').length() > 0 && (fe[st[2]++] = sb2) > 0)
                        : st[0] > 0
                        ? ((Integer) w1[--st[0]] instanceof Integer sc
                                && sb.append("move ").append(sc).append(' ').append(tmp).append('\n').length() > 0 && (fr[st[3]++] = sc) > 0 && (o1[st[4]++] = tmp) != null)
                        : st[1] > 0 && ((Integer) w0[--st[1]] instanceof Integer sd
                                && sb.append("move ").append(sd).append(' ').append(tmp).append('\n').length() > 0 && (fe[st[2]++] = sd) > 0 && (o0[st[5]++] = tmp) != null))) || true)
                && IntStream.range(0, st[4]).filter(i -> sb.append("move ").append(o1[i]).append(' ').append(fe[--st[2]]).append('\n').length() > 0).count() >= 0
                && IntStream.range(0, st[5]).filter(i -> sb.append("move ").append(o0[i]).append(' ').append(fr[--st[3]]).append('\n').length() > 0).count() >= 0
                ? sb.chars().filter(ch -> ch == 10).count() + "\n" + sb : "");
    }
}
