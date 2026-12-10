class Solution {
    int[] memoria;

    public int climbStairs(int n) {
        memoria = new int[n + 1];
        return contar(0, n);
    }

    private int contar(int posicion, int n) {
        if (posicion == n) {
            return 1;
        }

        if (posicion > n) {
            return 0;
        }

        if (memoria[posicion] != 0) {
            return memoria[posicion];
        }

        int formas = contar(posicion + 1, n) + contar(posicion + 2, n);
        memoria[posicion] = formas;

        return formas;
    }
}
