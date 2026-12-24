import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] ss && Integer.valueOf(ss[1]) instanceof Integer m && ss[2].toCharArray() instanceof char[] ch
            && IntStream.range(0, m).filter(i -> IntStream.range(Integer.parseInt(ss[3 + 4 * i]) - 1, Integer.parseInt(ss[4 + 4 * i])).filter(j -> ch[j] == ss[5 + 4 * i].charAt(0) && (ch[j] = ss[6 + 4 * i].charAt(0)) < 0).count() < 0).count() >= 0
            ? new String(ch) : "");
    }
}
