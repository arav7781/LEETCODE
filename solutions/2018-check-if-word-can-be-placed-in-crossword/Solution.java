import java.util.*;

class Solution {
    public boolean placeWordInCrossword(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;
        int len = word.length();
        // check rows
        for (int i = 0; i < m; i++) {
            int j = 0;
            while (j < n) {
                // skip blocked cells
                while (j < n && board[i][j] == '#') j++;
                int start = j;
                while (j < n && board[i][j] != '#') j++;
                int end = j - 1;
                int segLen = end - start + 1;
                if (segLen == len) {
                    if (matches(board, i, start, end, word, true, false) ||
                        matches(board, i, start, end, word, true, true)) {
                        return true;
                    }
                }
            }
        }
        // check columns
        for (int j = 0; j < n; j++) {
            int i = 0;
            while (i < m) {
                while (i < m && board[i][j] == '#') i++;
                int start = i;
                while (i < m && board[i][j] != '#') i++;
                int end = i - 1;
                int segLen = end - start + 1;
                if (segLen == len) {
                    if (matches(board, j, start, end, word, false, false) ||
                        matches(board, j, start, end, word, false, true)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean matches(char[][] board, int fixed, int start, int end, String word, boolean horizontal, boolean reverse) {
        int len = word.length();
        for (int offset = 0; offset < len; offset++) {
            int r = horizontal ? fixed : (reverse ? end - offset : start + offset);
            int c = horizontal ? (reverse ? end - offset : start + offset) : fixed;
            char boardChar = board[r][c];
            char wordChar = word.charAt(reverse ? len - 1 - offset : offset);
            if (boardChar != ' ' && boardChar != wordChar) {
                return false;
            }
        }
        return true;
    }
}
