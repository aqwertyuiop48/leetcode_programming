import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && IntStream.range(0, 4).map(i -> Integer.parseInt(t[i])).toArray() instanceof int[] v
                ? IntStream.range(0, 20001).map(i -> v[1] + i * v[0]).filter(x -> x >= v[3] && (x - v[3]) % v[2] == 0).findFirst().orElse(-1) : "");
    }
}
