import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[3] instanceof int[] d
                && IntStream.range(0, raw.length).filter(i -> raw[i] >= 97).allMatch(i -> (d[0] += raw[i] == 97 ? 1 : 0) >= 0 && (d[1] = Math.max(d[0], d[1] + (raw[i] == 98 ? 1 : 0))) >= 0 && (d[2] = Math.max(d[1], d[2] + (raw[i] == 97 ? 1 : 0))) >= 0)
                ? d[2] : "");
    }
}
