class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length();
        int n = t.length();
        if (m > n) {
            return false;
        }

        // 1. Check if s is already a subsequence of t (0 replacements)
        int si = 0;
        for (int ti = 0; ti < n && si < m; ti++) {
            if (s.charAt(si) == t.charAt(ti)) {
                si++;
            }
        }
        if (si == m) {
            return true;
        }

        // earliestEnd[i] = smallest index in t where s[0..i] can finish, or -1 if impossible
        int[] earliestEnd = new int[m];
        java.util.Arrays.fill(earliestEnd, -1);
        si = 0;
        for (int ti = 0; ti < n && si < m; ti++) {
            if (s.charAt(si) == t.charAt(ti)) {
                earliestEnd[si] = ti;
                si++;
            }
        }

        // latestStart[i] = largest index in t where s[i..m-1] can start, or -1 if impossible
        int[] latestStart = new int[m];
        java.util.Arrays.fill(latestStart, -1);
        si = m - 1;
        for (int ti = n - 1; ti >= 0 && si >= 0; ti--) {
            if (s.charAt(si) == t.charAt(ti)) {
                latestStart[si] = ti;
                si--;
            }
        }

        // 2. Try replacing each index i in s with a character matched at some index k in t
        for (int i = 0; i < m; i++) {
            int leftBound = (i == 0) ? -1 : earliestEnd[i - 1];
            int rightBound = (i == m - 1) ? n : latestStart[i + 1];

            boolean prefixOk = (i == 0) || (leftBound != -1);
            boolean suffixOk = (i == m - 1) || (rightBound != -1);

            if (prefixOk && suffixOk && rightBound - leftBound >= 2) {
                return true;
            }
        }

        return false;
    }
}