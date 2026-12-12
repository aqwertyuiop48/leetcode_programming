import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Double) sc.nextDouble() instanceof Double h
                ? IntStream.range(1, n).mapToObj(i -> String.format("%.12f", h * Math.sqrt(i / (double) n))).collect(Collectors.joining(" ")) : "");
    }
}
