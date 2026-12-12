import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && (Integer) Integer.parseInt(t[0]) instanceof Integer n && (Integer) Integer.parseInt(t[1]) instanceof Integer k
                && IntStream.rangeClosed(1, n).boxed().collect(Collectors.toCollection(ArrayList::new)) instanceof ArrayList<Integer> li && new int[]{0} instanceof int[] cur
                ? IntStream.range(0, k).mapToObj(i -> (Integer) (int) ((cur[0] + Long.parseLong(t[2 + i])) % li.size()) instanceof Integer idx
                        && (Integer) li.remove((int) idx) instanceof Integer out && (cur[0] = li.isEmpty() ? 0 : idx % li.size()) >= 0 ? out + "" : "").collect(Collectors.joining(" ")) : "");
    }
}
