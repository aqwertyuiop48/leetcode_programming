import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new StringTokenizer(new String(System.in.readAllBytes())) instanceof StringTokenizer tk && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer q
                && new int[2 * (q * 28 + 3)] instanceof int[] ch && new int[q * 28 + 3] instanceof int[] cnt && new int[]{1, 1, 0} instanceof int[] s && new StringBuilder() instanceof StringBuilder sb
                && IntStream.range(0, q).allMatch(i -> (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer t && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer p
                        && (t < 3
                        ? (s[0] = 1) > 0 && (Integer) (t == 1 ? 1 : -1) instanceof Integer d && IntStream.range(0, 28).allMatch(j -> ((ch[s[0] * 2 + ((p >> (27 - j)) & 1)] == 0 ? (ch[s[0] * 2 + ((p >> (27 - j)) & 1)] = ++s[1]) : 1) > 0)
                                && (cnt[s[0] = ch[s[0] * 2 + ((p >> (27 - j)) & 1)]] += d) > -100)
                        : (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer l && (s[0] = 1) > 0 && (s[2] = 0) == 0 && IntStream.range(0, 28).allMatch(j -> ((l >> (27 - j)) & 1) == 1
                        ? (s[2] += cnt[ch[s[0] * 2 + ((p >> (27 - j)) & 1)]]) >= 0 && (s[0] = ch[s[0] * 2 + (((p >> (27 - j)) & 1) ^ 1)]) >= 0
                        : (s[0] = ch[s[0] * 2 + ((p >> (27 - j)) & 1)]) >= 0) && sb.append(s[2]).append('\n') != null))
                ? sb : "");
    }
}
