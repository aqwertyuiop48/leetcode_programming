
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] tk
                && (Integer) Integer.parseInt(tk[0]) instanceof Integer n && (Integer) Integer.parseInt(tk[1]) instanceof Integer c && (Integer) Integer.parseInt(tk[2]) instanceof Integer d
                && (Integer) 100001 instanceof Integer MX
                && new int[MX + 2] instanceof int[] tc && new int[MX + 2] instanceof int[] td
                && new int[4] instanceof int[] qp && new int[4] instanceof int[] best
                && ((ToIntFunction<int[]>) (t -> (qp[2] = qp[0]) > 0 && IntStream.range(0, 18).allMatch(z -> qp[2] > MX
                        || ((t[qp[2]] = Math.max(t[qp[2]], qp[1])) >= 0 && (qp[2] += qp[2] & -qp[2]) > 0)) ? 0 : 0)) instanceof ToIntFunction<int[]> upd
                && ((ToIntFunction<int[]>) (t -> (qp[2] = qp[0]) >= 0 && (qp[3] = 0) == 0 && IntStream.range(0, 18).allMatch(z -> qp[2] <= 0
                        || ((qp[3] = Math.max(qp[3], t[qp[2]])) >= 0 && (qp[2] -= qp[2] & -qp[2]) >= 0)) ? qp[3] : qp[3])) instanceof ToIntFunction<int[]> qry
                && IntStream.range(0, n).allMatch(i -> (Integer) Integer.parseInt(tk[3 + 3 * i]) instanceof Integer bb
                        && (Integer) Integer.parseInt(tk[4 + 3 * i]) instanceof Integer cc
                        && (Integer) (tk[5 + 3 * i].charAt(0) == 'C' ? 1 : 0) instanceof Integer ty
                        && (Integer) (ty == 1 ? c : d) instanceof Integer lim
                        && (cc > lim || ((qp[0] = lim - cc) >= 0
                                && (Integer) (qp[0] <= 0 ? 0 : qry.applyAsInt(ty == 1 ? tc : td)) instanceof Integer q
                                && (q <= 0 || (best[0] = Math.max(best[0], q + bb)) > 0)
                                && (best[2 + ty] = Math.max(best[2 + ty], bb)) > 0
                                && (qp[0] = cc) > 0 && (qp[1] = bb) > 0 && upd.applyAsInt(ty == 1 ? tc : td) == 0)))
                ? Math.max(best[0], best[2] > 0 && best[3] > 0 ? best[2] + best[3] : 0) : "");
    }
}
