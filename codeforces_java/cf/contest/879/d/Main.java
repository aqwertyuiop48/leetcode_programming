import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer k && (Long) (long) o[2] instanceof Long m && new int[n + 1] instanceof int[] sv && new int[n + 1] instanceof int[] sc && new int[1] instanceof int[] sp
                && IntStream.range(0, n).allMatch(i -> (sp[0] > 0 && sv[sp[0] - 1] == o[3 + i] ? (sc[sp[0] - 1] += 1) > 0 : (sv[sp[0]] = o[3 + i]) >= 0 && (sc[sp[0]++] = 1) > 0) && (sc[sp[0] - 1] == k ? --sp[0] >= 0 : true))
                && (Integer) sp[0] instanceof Integer s && (Long) IntStream.range(0, s).mapToLong(i -> sc[i]).sum() instanceof Long Lsum
                && (Integer) (int) IntStream.range(0, s / 2).takeWhile(i -> sv[i] == sv[s - 1 - i] && sc[i] + sc[s - 1 - i] == k).count() instanceof Integer fp
                ? s == 0 ? 0 : s % 2 == 1 && fp == s / 2 ? ((long) sc[fp] * m % k == 0 ? 0 : Lsum - sc[fp] + (long) sc[fp] * m % k)
                        : m * Lsum - (m - 1) * ((long) fp * k + (fp < s - 1 - fp && sv[fp] == sv[s - 1 - fp] && sc[fp] + sc[s - 1 - fp] > k ? k : 0)) : "");
    }
}
