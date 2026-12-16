import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new String(System.in.readAllBytes()).trim().toCharArray() instanceof char[] s && (Integer) s.length instanceof Integer len
                && new long[2] instanceof long[] st
                && IntStream.range(0, len).allMatch(t -> s[len - 1 - t] == 'b' ? (st[1] = (st[1] + 1) % 1000000007L) >= 0
                        : (st[0] = (st[0] + st[1]) % 1000000007L) >= 0 && (st[1] = st[1] * 2 % 1000000007L) >= 0)
                ? st[0] + "\n" : "");
    }
}
