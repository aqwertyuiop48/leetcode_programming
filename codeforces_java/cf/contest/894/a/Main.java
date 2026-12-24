import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[3] instanceof long[] s
            && IntStream.range(0, raw.length).filter(i -> (raw[i] == 'Q' ? (s[2] += s[1]) + (s[0]++) : raw[i] == 'A' ? (s[1] += s[0]) : 0) < 0).count() >= 0
            ? s[2] : "");
    }
}
