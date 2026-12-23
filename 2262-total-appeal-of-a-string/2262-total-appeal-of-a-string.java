class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        java.util.Arrays.fill(last, -1);

        long total = 0;
        long currentDp = 0;

        for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';
            currentDp += i - last[idx];
            total += currentDp;
            last[idx] = i;
        }

        return total;
    }
}