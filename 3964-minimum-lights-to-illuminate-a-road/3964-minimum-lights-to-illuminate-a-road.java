class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        int added = 0;
        int curr = 0;
        int coveredUntil = -1;

        for (int i = 0; i < n; i++) {
            curr += diff[i];
            if (curr == 0 && i > coveredUntil) {
                added++;
                coveredUntil = i + 2; 
            }
        }
        return added;
    }
}