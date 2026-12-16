import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new StringTokenizer(new String(System.in.readAllBytes())) instanceof StringTokenizer tk && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer n && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer k
                && IntStream.range(0, n).map(i -> Integer.parseInt(tk.nextToken())).toArray() instanceof int[] a
                && new int[]{k} instanceof int[] rem && new int[10] instanceof int[] pr && new int[10] instanceof int[] ex && new int[1] instanceof int[] pc
                && IntStream.rangeClosed(2, 31623).filter(p -> rem[0] % p == 0).allMatch(p -> (pr[pc[0]] = p) > 0 && (ex[pc[0]++] = (int) IntStream.range(0, 31).takeWhile(z -> rem[0] % p == 0 && (rem[0] /= p) > 0).count()) > 0)
                && (rem[0] > 1 ? (pr[pc[0]] = rem[0]) + (ex[pc[0]++] = 1) : 1) > 0
                && (Integer) pc[0] instanceof Integer P && new int[n * P + 1] instanceof int[] e
                && IntStream.range(0, n * P).allMatch(i -> (e[i] = a[i / P] % pr[i % P] != 0 ? 0 : new int[]{a[i / P]} instanceof int[] t ? (int) IntStream.range(0, 31).takeWhile(z -> t[0] % pr[i % P] == 0 && (t[0] /= pr[i % P]) > 0).count() : 0) >= 0)
                && new int[P + 1] instanceof int[] sum && new int[1] instanceof int[] l && new long[1] instanceof long[] ans
                && IntStream.range(0, n).allMatch(r -> IntStream.range(0, P).allMatch(j -> (sum[j] += e[r * P + j]) >= 0)
                        && (IntStream.range(0, n).anyMatch(z -> !(l[0] < r && IntStream.range(0, P).allMatch(j -> sum[j] - e[l[0] * P + j] >= ex[j]) && IntStream.range(0, P).allMatch(j -> (sum[j] -= e[l[0] * P + j]) >= 0) && ++l[0] > 0)) || true)
                        && (IntStream.range(0, P).allMatch(j -> sum[j] >= ex[j]) ? (ans[0] += l[0] + 1) > 0 : true))
                ? ans[0] : "");
    }
}
