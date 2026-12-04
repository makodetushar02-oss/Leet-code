class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        for (int i = 0; i < n; i++) {
            int mirror = n - i - 1;
            if (s.charAt(i) == s.charAt(mirror)) {
                return i;
            }
        }
        return -1;
    }
}