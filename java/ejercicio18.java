class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder limpio = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (Character.isLetterOrDigit(c)) {
                limpio.append(Character.toLowerCase(c));
            }
        }

        int i = 0;
        int j = limpio.length() - 1;

        while (i < j) {
            if (limpio.charAt(i) != limpio.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }

        return true;
    }
}
