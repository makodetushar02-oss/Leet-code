class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long sumMax = 0;
        long sumMin = 0;

        Deque<Integer> minStack = new ArrayDeque<>();
        Deque<Integer> maxStack = new ArrayDeque<>();

        for (int i = 0; i <= n; i++) {
            int curr = (i == n) ? Integer.MIN_VALUE : nums[i];
            while (!minStack.isEmpty() && (i == n || nums[minStack.peek()] >= curr)) {
                int mid = minStack.pop();
                int left = minStack.isEmpty() ? -1 : minStack.peek();
                sumMin += (long) nums[mid] * (mid - left) * (i - mid);
            }
            minStack.push(i);

            int currMax = (i == n) ? Integer.MAX_VALUE : nums[i];
            while (!maxStack.isEmpty() && (i == n || nums[maxStack.peek()] <= currMax)) {
                int mid = maxStack.pop();
                int left = maxStack.isEmpty() ? -1 : maxStack.peek();
                sumMax += (long) nums[mid] * (mid - left) * (i - mid);
            }
            maxStack.push(i);
        }

        return sumMax - sumMin;
    }
}