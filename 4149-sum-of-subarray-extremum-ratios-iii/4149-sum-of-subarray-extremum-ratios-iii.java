class Solution {
    public long extremumRatioSum(int[] nums) {
        int n = nums.length;
        long count = 0;
        int k = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i] == nums[i - 1]) {
                k++;
            } else {
                count += (long) k * (k + 1) / 2;
                k = 1;
            }
        }
        count += (long) k * (k + 1) / 2;
        return count;
    }
}