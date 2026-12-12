package Array;
// \b  [QUESTION]: https://leetcode.com/problems/maximum-product-subarray/
public class A4_MaxProductSubarray {

    /*
    * Intuition:
    * If all elements +ve => product of all elements.
    *
    * If with even number of -ve and rest all +ve => again multiply every element as -ve * -ve = +ve
    *
    >>>  If odd number of -ve and rest +ve:
      \b   Removal of 1 negative out of odd number of negatives will leave us with even number of negatives, hence
      \b   the idea is to remove 1 negative (either a negative prefix or a negative suffix).
      \b   The max product subarray will lie either before or after that negative, so prefix and suffix products cover both sides.
      \b   Reset to 1 on hitting 0, since a subarray cannot cross zero.
    */
    // \g [OPTIMAL] : Observation Based
    public int maxProduct(int[] nums) {
        int maxProduct = Integer.MIN_VALUE;
        int prefix = 1; // prefix calculates the product from left to right.
        int suffix = 1; // suffix calculates the product from right to left.
        int n = nums.length;
        for(int i = 0; i < n; i++){
            // If prefix or suffix product becomes 0, reset to 1.
            if(prefix == 0){
                prefix = 1;
            }
            if(suffix == 0){
                suffix = 1;
            }

            prefix *= nums[i];
            suffix *= nums[n - 1 - i];

            maxProduct = Math.max(maxProduct, Math.max(prefix, suffix));
        }
        return maxProduct;
    }



    // \y  [BETTER] : Keep track of the running product as the subarray grows, avoiding recalculation from scratch
    /*
     * * for(i = 0; i < n; i++){
     * *   int product = 1;
     * *   for(j = i; j < n; j++){
     * *     product *= arr[j];
     * *     maxP = Math.max(product, maxP);
     * *   }
     * * }
     * * return maxP
     * *
     * * ~ O(n2)
     * **/

    // \r  [BRUTE FORCE] : generate all the subarrays and find the max product
    /*
     * * for(i = 0; i < n; i++){
     * *   for(j = i; j < n; j++){
     * *     int product = 1;
     * *     for(k = i; k <= j; k++){
     * *       product *= nums[k];
     * *     }
     * *     maxP = Math.max(product, maxP);
     * *   }
     * * }
     * * RETURN MAX PRODUCT
     * *
     * * ~ O(n3)
     * **/
}