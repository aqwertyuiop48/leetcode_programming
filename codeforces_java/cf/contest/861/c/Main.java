import java.math.*;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[3] instanceof int[] st && new StringBuilder() instanceof StringBuilder sb
                && IntStream.range(0, raw.length).filter(i -> raw[i] >= 97 && (Integer) (int) raw[i] instanceof Integer c
                        && (Boolean) (st[0] >= 2 && "aeiou".indexOf(c) < 0 && !(st[1] == c && st[2] == c)) instanceof Boolean sp
                        && sb.append(sp ? " " : "").append((char) (int) c).length() > 0
                        && ((st[2] = sp ? 0 : st[1]) | (st[1] = c) | (st[0] = "aeiou".indexOf(c) >= 0 ? 0 : sp ? 1 : st[0] + 1)) >= 0).count() >= 0
                ? sb : "");
    }
}
