import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new StringTokenizer(new String(System.in.readAllBytes())) instanceof StringTokenizer tk && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer n
                && new int[n + 1] instanceof int[] st && new int[]{0, 1, 0} instanceof int[] s
                && IntStream.range(0, 2 * n).allMatch(i -> tk.nextToken().length() == 3 ? (st[s[0]++] = Integer.parseInt(tk.nextToken())) > 0
                        : (s[0] > 0 && st[s[0] - 1] != s[1] ? (s[0] = 0) == 0 && ++s[2] > 0 : s[0] > 0 ? --s[0] >= 0 : true) && ++s[1] > 0)
                ? s[2] : "");
    }
}
