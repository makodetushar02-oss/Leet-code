class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        long option2 = (long)nums[n - 1] * nums[n - 2] *100000;
        long option1 = (long)nums[0] * nums[1]* 100000;
        long option3 = (long)nums[0] *nums[n-1] * (-100000);
        return Math.max(option1, Math.max(option2,option3));
    }
}