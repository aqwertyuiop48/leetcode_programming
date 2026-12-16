import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).lines().skip(1).filter(l -> !l.isBlank()).map(l -> Arrays.stream(l.trim().split("\\s+")).filter(s -> s.matches("-?\\d+")).mapToDouble(Double::parseDouble).toArray() instanceof double[] x && (Double) Arrays.stream(x).average().orElse(0) instanceof Double mu && (Double) (Arrays.stream(x).map(v -> (v - mu) * (v - mu)).sum() / Math.max(1, x.length - 1)) instanceof Double var
                ? "" + Math.max(1, Math.round(Math.abs(var - mu) < Math.abs(var - mu * mu / 3) ? mu : (Arrays.stream(x).max().orElse(0) + Arrays.stream(x).min().orElse(0)) / 2.0)) : "").collect(Collectors.joining("\n")));
    }
}
