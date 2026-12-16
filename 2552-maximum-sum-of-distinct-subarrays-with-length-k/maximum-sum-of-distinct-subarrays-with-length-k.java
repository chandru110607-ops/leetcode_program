class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        Set<Integer> set = new HashSet<>();
        long currentSum = 0;
        long maxSum = 0;
        int l = 0;

        for (int r = 0; r < nums.length; r++) {

            while (set.contains(nums[r]) || set.size() == k) {
                set.remove(nums[l]);
                currentSum -= nums[l];
                l++;
            }
            set.add(nums[r]);
            currentSum += nums[r];
            if (set.size() == k) {
                maxSum = Math.max(maxSum, currentSum);
            }
        }

        return maxSum;
    }
}
