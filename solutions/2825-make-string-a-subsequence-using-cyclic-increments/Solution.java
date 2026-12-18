import java.util.*;

class Solution {
    public boolean canMakeSubsequence(String str1, String str2) {
        if (str2.length() > str1.length()) return false;
        int p = 0;
        int n = str2.length();
        for (int i = 0; i < str1.length() && p < n; i++) {
            char c = str1.charAt(i);
            char need = str2.charAt(p);
            if (c == need || next(c) == need) {
                p++;
            }
        }
        return p == n;
    }
    private char next(char c) {
        return c == 'z' ? 'a' : (char) (c + 1);
    }
}
