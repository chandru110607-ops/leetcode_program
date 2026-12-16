class Solution {
    public long maximumSubarraySum(int[] nums, int k) {

        long max = 0;
        long sum = 0;

        int i = 0;
        int j = 0;

        Set<Integer> set = new HashSet<>();

        while (j < nums.length) {

            while (set.size() == k || set.contains(nums[j])) {
                set.remove(nums[i]);
                sum = sum - nums[i];
                i++;
            }
            set.add(nums[j]);
            sum += nums[j];
            j++;
            if (set.size() == k) {
                max = Math.max(sum, max);
            }

        }
        return max;
    }
}