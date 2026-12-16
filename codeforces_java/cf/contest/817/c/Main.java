import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new StringTokenizer(new String(System.in.readAllBytes())) instanceof StringTokenizer tk && (Long) Long.parseLong(tk.nextToken()) instanceof Long n && (Long) Long.parseLong(tk.nextToken()) instanceof Long s
                && new long[]{1, n + 1} instanceof long[] h
                && IntStream.range(0, 70).anyMatch(z -> h[0] >= h[1] || ((h[0] + h[1]) / 2 - String.valueOf((h[0] + h[1]) / 2).chars().map(c -> c - '0').sum() >= s ? (h[1] = (h[0] + h[1]) / 2) < 0 : (h[0] = (h[0] + h[1]) / 2 + 1) < 0)) | true
                ? n - h[0] + 1 : "");
    }
}
