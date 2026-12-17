
class Solution {
    public int maxSubArray(int[] nums) {

        int maxSum = nums[0];
        int currentSum = 0;

        for (int i = 0; i < nums.length; i++) {

            currentSum = currentSum + nums[i];

            if (currentSum > maxSum) {
                maxSum = currentSum;
            }

            if (currentSum < 0) {
                currentSum = 0;
            }
        }

        return maxSum;
    }

    public static void main(String[] args) {

        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        Solution obj = new Solution();

        System.out.println(obj.maxSubArray(nums));
    }
}
