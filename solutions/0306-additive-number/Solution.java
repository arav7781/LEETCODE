import java.math.BigInteger;

class Solution {
    public boolean isAdditiveNumber(String num) {
        int n = num.length();
        if (n < 3) return false;
        // first number length i, second number length j-i
        for (int i = 1; i <= n - 2; i++) {
            // leading zero check for first number
            if (num.charAt(0) == '0' && i > 1) break;
            for (int j = i + 1; j <= n - 1; j++) {
                // leading zero check for second number
                if (num.charAt(i) == '0' && j - i > 1) break;
                if (isValid(num, i, j)) return true;
            }
        }
        return false;
    }

    private boolean isValid(String num, int i, int j) {
        int n = num.length();
        String firstStr = num.substring(0, i);
        String secondStr = num.substring(i, j);
        BigInteger first = new BigInteger(firstStr);
        BigInteger second = new BigInteger(secondStr);
        int start = j;
        while (start < n) {
            BigInteger sum = first.add(second);
            String sumStr = sum.toString();
            if (!num.startsWith(sumStr, start)) {
                return false;
            }
            start += sumStr.length();
            // shift numbers
            first = second;
            second = sum;
        }
        // must have used at least three numbers, i.e., at least one addition performed
        return start == n && (j - i) > 0 && i > 0 && (j - i) > 0 && (j != n);
    }
}
