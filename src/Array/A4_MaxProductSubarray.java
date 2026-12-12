package Array;
// \b  [QUESTION]: https://leetcode.com/problems/maximum-product-subarray/
public class A4_MaxProductSubarray {
    // \g [OPTIMAL - 1] : Observation Based

    /* * Intuition:
    * If all elements +ve => product of all elements.
    *
    * If with even number of -ve and rest all +ve => again multiply every element as -ve * -ve = +ve
    *
    * If odd number of -ve and rest +ve:
    * *
    **/



    // \y  [BETTER] : Keep Remember the last product as the sub array grows and hence we don't need kth loop from brute
    /*
     * * for(i = 0; i < n; i++){
     * *   int product = 1;
     * *   for(j = i; j < n; j++){
     * *     prod *= arr[j];
     * *   }
     * *   maxP = Math.max(product, maxP);
     * * }
     * * return maxP
     * *
     * * ~ O(n2)
     * **/

    // \r  [BRUTE FORCE] : generate all the subarrays and find the max product
    /*
    * for(i = 0; i < n; i++){
    * * for(j = i; j < n; j++){
    * *   int product = 1;
    * *   for(k = i; k < j; k++){
    *        product *= nums[k];
    * *   }
    * *   maxP = Math.max(product, maxP);
    * *  }
    * *}
    * * RETURN MAX PRODUCT
    * *
    * * ~ O(n3)
    * **/
}
