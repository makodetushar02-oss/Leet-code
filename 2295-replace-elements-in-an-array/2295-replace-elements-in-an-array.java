class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> indexMap = new HashMap<>(nums.length * 2);
        for (int i = 0; i < nums.length; i++) {
            indexMap.put(nums[i], i);
        }
        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];

            int idx = indexMap.remove(oldVal);
            nums[idx] = newVal;
            indexMap.put(newVal, idx);
        }
        return nums;
    }
}