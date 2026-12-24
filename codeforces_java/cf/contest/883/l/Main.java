import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 8] instanceof long[] o && new long[3] instanceof long[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : ps[2] == 1 && ((o[(int) ps[0]++] = ps[1]) | (ps[1] = 0) | (ps[2] = 0)) < 0).count() >= 0
                && (Integer) (int) o[1] instanceof Integer k && (Integer) (int) o[2] instanceof Integer m && new int[k] instanceof int[] pos && new int[k + m + 2] instanceof int[] carAt && new long[2] instanceof long[] st && (Long) 262143L instanceof Long MASK && (Long) 1048575L instanceof Long SM
                && new TreeSet<Long>() instanceof TreeSet<Long> set && new PriorityQueue<Long>() instanceof PriorityQueue<Long> busy && new StringBuilder() instanceof StringBuilder sb
                && IntStream.range(0, k).allMatch(j -> (pos[j] = (int) o[3 + j]) > 0 && (carAt[(int) st[1]] = j) >= 0 && set.add((long) pos[j] << 20 | st[1]++))
                && ((LongPredicate) (c -> IntStream.range(0, k + 1).anyMatch(z -> !(!busy.isEmpty() && (busy.peek() >> 18) <= c && (Long) busy.poll() instanceof Long key && (carAt[(int) st[1]] = (int) (key & MASK)) >= 0 && set.add((long) pos[(int) (key & MASK)] << 20 | st[1]++))) || true)) instanceof LongPredicate mv
                && IntStream.range(0, m).allMatch(j -> (Long) o[3 + k + 3 * j] instanceof Long t && (Integer) (int) o[4 + k + 3 * j] instanceof Integer a && (Integer) (int) o[5 + k + 3 * j] instanceof Integer b
                        && mv.test(Math.max(t, st[0])) && (Long) (set.isEmpty() ? busy.peek() >> 18 : Math.max(t, st[0])) instanceof Long cur && mv.test(cur)
                        && (Long) (set.floor((long) a << 20 | SM) instanceof Long lf ? set.ceiling(lf >> 20 << 20) : -1L) instanceof Long L && (Long) (set.ceiling((long) a << 20) instanceof Long rg ? rg : -1L) instanceof Long R
                        && (Long) (L < 0 ? R : R < 0 ? L : a - (L >> 20) < (R >> 20) - a ? L : (R >> 20) - a < a - (L >> 20) ? R : (L & SM) <= (R & SM) ? L : R) instanceof Long ch
                        && set.remove(ch) && (Integer) carAt[(int) (ch & SM)] instanceof Integer idx
                        && (Integer) (int) Math.abs((ch >> 20) - a) instanceof Integer dist && (pos[idx] = b) > 0 && busy.add((cur + dist + Math.abs(a - b)) << 18 | idx) && (st[0] = cur) >= 0
                        && sb.append(idx + 1).append(' ').append(cur - t + dist).append('\n') != null)
                ? sb : "");
    }
}
