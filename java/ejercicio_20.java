class Solution {
    public String convertToTitle(int columnNumber) {
        String resultado = "";

        while (columnNumber > 0) {
            columnNumber = columnNumber - 1;
            int resto = columnNumber % 26;
            char letra = (char) ('A' + resto);
            resultado = letra + resultado;
            columnNumber = columnNumber / 26;
        }

        return resultado;
    }
}
