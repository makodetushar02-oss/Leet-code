class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        if (n > m) return false;

        int[] prefEnd = new int[n];
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) j++;
            if (j < m) {
                prefEnd[i] = j;
                j++;
            } else {
                prefEnd[i] = -1;
            }
        }
        if (prefEnd[n - 1] != -1) return true; // already a subsequence

        int[] suffStart = new int[n];
        int k = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (k >= 0 && t.charAt(k) != s.charAt(i)) k--;
            if (k >= 0) {
                suffStart[i] = k;
                k--;
            } else {
                suffStart[i] = m;
            }
        }

        for (int i = 0; i < n; i++) {
            int left = (i == 0) ? 0 : prefEnd[i - 1] + 1;
            int right = (i == n - 1) ? m - 1 : suffStart[i + 1] - 1;
            if (left == 0 && i > 0 && prefEnd[i - 1] == -1) continue;
            if (right == m - 1 && i < n - 1 && suffStart[i + 1] == m) continue;
            if (left <= right) return true;
        }
        return false;
    }
}
