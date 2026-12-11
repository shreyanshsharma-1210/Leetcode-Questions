class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();

        if (n > m) return false;

        int[] pref = new int[n];
        int[] suff = new int[n];

        java.util.Arrays.fill(pref, -1);
        java.util.Arrays.fill(suff, -1);

        // Earliest matching positions from left
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && s.charAt(i) != t.charAt(j)) j++;
            if (j < m) pref[i] = j++;
        }

        // Latest matching positions from right
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && s.charAt(i) != t.charAt(j)) j--;
            if (j >= 0) suff[i] = j--;
        }

        // Check if s is already a subsequence
        if (pref[n - 1] != -1) return true;

        // Try replacing each character
        for (int i = 0; i < n; i++) {
            int left = (i == 0) ? -1 : pref[i - 1];
            int right = (i == n - 1) ? m : suff[i + 1];

            if ((i == 0 || left != -1) &&
                (i == n - 1 || right != -1) &&
                left + 1 < right) {
                return true;
            }
        }

        return false;
    }
}