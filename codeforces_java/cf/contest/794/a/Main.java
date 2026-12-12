import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && (Integer) Integer.parseInt(t[1]) instanceof Integer y && (Integer) Integer.parseInt(t[2]) instanceof Integer z
                ? IntStream.range(0, Integer.parseInt(t[3])).map(i -> Integer.parseInt(t[4 + i])).filter(p -> p > y && p < z).count() : "");
    }
}
