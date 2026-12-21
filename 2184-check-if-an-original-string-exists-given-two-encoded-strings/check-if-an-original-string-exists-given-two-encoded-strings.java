
import java.util.*;

class Solution {

    Boolean[][][] dp;

    public boolean possiblyEquals(String s1, String s2) {

        dp = new Boolean[41][41][2001];

        return solve(s1, s2, 0, 0, 1000);
    }

    private boolean solve(String s1, String s2,
                          int i, int j, int diff) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 1000;
        }

        if (dp[i][j][diff] != null) {
            return dp[i][j][diff];
        }

        boolean ans = false;

        // Case 1: Read a number from s1
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {

            int num = 0;

            for (int k = i; k < s1.length()
                    && Character.isDigit(s1.charAt(k)); k++) {

                num = num * 10 + (s1.charAt(k) - '0');

                if (solve(s1, s2, k + 1, j,
                          diff + num)) {
                    return dp[i][j][diff] = true;
                }
            }
        }

        // Case 2: Read a number from s2
        if (j < s2.length() && Character.isDigit(s2.charAt(j))) {

            int num = 0;

            for (int k = j; k < s2.length()
                    && Character.isDigit(s2.charAt(k)); k++) {

                num = num * 10 + (s2.charAt(k) - '0');

                if (solve(s1, s2, i, k + 1,
                          diff - num)) {
                    return dp[i][j][diff] = true;
                }
            }
        }

        // Case 3: s1 has extra unmatched characters
        if (diff > 1000 && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {

            if (solve(s1, s2, i, j + 1, diff - 1)) {
                return dp[i][j][diff] = true;
            }
        }

        // Case 4: s2 has extra unmatched characters
        if (diff < 1000 && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {

            if (solve(s1, s2, i + 1, j, diff + 1)) {
                return dp[i][j][diff] = true;
            }
        }

        // Case 5: Both characters are letters
        if (diff == 1000 && i < s1.length()
                && j < s2.length()
                && s1.charAt(i) == s2.charAt(j)) {

            if (solve(s1, s2, i + 1, j + 1, diff)) {
                return dp[i][j][diff] = true;
            }
        }

        return dp[i][j][diff] = ans;
    }
}
