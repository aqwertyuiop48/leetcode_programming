import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && IntStream.range(0, 4).map(i -> Integer.parseInt(t[i])).toArray() instanceof int[] v
                ? ((v[0] ^ v[1]) & (v[2] | v[3])) ^ ((v[1] & v[2]) | (v[0] ^ v[3])) : "");
    }
}
