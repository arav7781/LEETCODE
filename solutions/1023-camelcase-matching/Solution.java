import java.util.*;

public class Solution {
    public List<Boolean> camelMatch(String[] queries, String pattern) {
        List<Boolean> ans = new ArrayList<>();
        for (String q : queries) {
            ans.add(matches(q, pattern));
        }
        return ans;
    }

    private boolean matches(String query, String pattern) {
        int i = 0, j = 0;
        while (i < query.length()) {
            char qc = query.charAt(i);
            if (j < pattern.length() && qc == pattern.charAt(j)) {
                i++;
                j++;
            } else {
                if (Character.isUpperCase(qc)) {
                    return false;
                }
                i++;
            }
        }
        return j == pattern.length();
    }
}
