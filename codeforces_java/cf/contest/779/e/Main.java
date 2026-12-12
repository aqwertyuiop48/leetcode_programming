import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && (Integer) Integer.parseInt(t[0]) instanceof Integer n && (Integer) Integer.parseInt(t[1]) instanceof Integer m
                && new HashMap<String, Integer>() instanceof HashMap<String, Integer> mp && new String[n] instanceof String[] cs && new int[n] instanceof int[] a1 && new int[n] instanceof int[] a2 && new char[n] instanceof char[] op && new int[]{2} instanceof int[] p
                && IntStream.range(0, n).allMatch(i -> mp.put(t[p[0]], i) == null && (p[0] += 2) > 0
                        && (Character.isDigit(t[p[0]].charAt(0)) ? (cs[i] = t[p[0]++]) != null : (a1[i] = t[p[0]].equals("?") ? -1 : mp.get(t[p[0]])) + (op[i] = t[p[0] + 1].charAt(0)) + (a2[i] = t[p[0] + 2].equals("?") ? -1 : mp.get(t[p[0] + 2])) + (p[0] += 3) > -9))
                && new int[n] instanceof int[] val && new char[m] instanceof char[] lo && new char[m] instanceof char[] hi
                && IntStream.range(0, m).allMatch(j -> IntStream.rangeClosed(0, 1).map(q -> IntStream.range(0, n).map(i -> val[i] = cs[i] != null ? cs[i].charAt(j) - 48
                        : op[i] == 'A' ? (a1[i] < 0 ? q : val[a1[i]]) & (a2[i] < 0 ? q : val[a2[i]]) : op[i] == 'O' ? (a1[i] < 0 ? q : val[a1[i]]) | (a2[i] < 0 ? q : val[a2[i]]) : (a1[i] < 0 ? q : val[a1[i]]) ^ (a2[i] < 0 ? q : val[a2[i]])).sum()).toArray() instanceof int[] cnt
                        && (lo[j] = cnt[1] < cnt[0] ? '1' : '0') > 0 && (hi[j] = cnt[1] > cnt[0] ? '1' : '0') > 0)
                ? new String(lo) + "\n" + new String(hi) : "");
    }
}
