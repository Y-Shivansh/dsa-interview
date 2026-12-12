package Array;

// \b  [QUESTION]: https://leetcode.com/problems/maximum-subarray/
public class A3_MaximumSubArray_Kadane {

    // \g  [OPTIMAL] : Kadane's Algorithm
    public int maxSubArray(int[] nums) {
        int maxSum = Integer.MIN_VALUE;
        int sum = 0;

        for(int num : nums){
            sum += num; // Add current element to the running sum.

            maxSum = Math.max(maxSum, sum); // Update maximum subarray sum.

            if(sum < 0){
                sum = 0; // Discard negative sum as it will reduce the next subarray sum.
            }
        }
        return maxSum;
    }
}
