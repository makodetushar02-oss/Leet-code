class Solution {
    public int[] rearrangeArray(int[] nums, long k) {
        int n = nums.length;
        long totalSum = 0;
        for (int num : nums) totalSum += num;
        if (totalSum == k) return new int[0];

        int[] arr = nums.clone();
        Arrays.sort(arr);

        long prefix = 0;
        for (int i = 0; i < n; i++) {
            prefix += arr[i];
            if (prefix == k) {
                if (arr[0] == arr[n - 1]) return new int[0];
                if (arr[i] != arr[n - 1]) {
                    swap(arr, i, n - 1);   
                } else {
                    swap(arr, 0, n - 1);   
                }
                break;
            }
        }
        return isValid(arr, k) ? arr : new int[0];
    }

    private boolean isValid(int[] arr, long k) {
        long prefix = 0;
        for (int num : arr) {
            prefix += num;
            if (prefix == k) return false;
        }
        return true;
    }

    private void swap(int[] arr, int i, int j) {
        int t = arr[i]; arr[i] = arr[j]; arr[j] = t;
    }
}