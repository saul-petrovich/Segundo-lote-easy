import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> triangulo = new ArrayList<>();

        for (int i = 0; i < numRows; i++) {
            List<Integer> fila = new ArrayList<>();

            for (int j = 0; j <= i; j++) {
                if (j == 0 || j == i) {
                    fila.add(1);
                } else {
                    List<Integer> anterior = triangulo.get(i - 1);
                    fila.add(anterior.get(j - 1) + anterior.get(j));
                }
            }

            triangulo.add(fila);
        }

        return triangulo;
    }
}
