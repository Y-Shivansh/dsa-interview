package Array;

public class A5_SortColors_DutchNF {
//    \g  [OPTIMAL] : Dutch National Flag Algorithm

    /*
    * The array is divided into four regions:
    * 0 -> low - 1 | low -> mid - 1 | mid -> high | high + 1 -> n - 1
    *   0s sorted  |    1s Sorted   |   Unknown   |   2s Sorted
    *                                   (0/1/2)

    *   low: Position where the next 0 should go.
    *   mid: Current element we are checking.
    *   high: Position where the next 2 should go.
    *
    *   We traverse the array using mid:
    *     1. If we find 0, swap it with low and move both pointers forward.
    *     2. If we find 1, it is already in the correct region, so just move mid.
    *     3. If we find 2, swap it with high and decrease high. We don't move mid because the swapped element still needs to be checked.

    */

    public void sortColors(int[] nums) {
        int n = nums.length;
        int low = 0;
        int mid = 0;
        int high = n - 1;

        while (mid <= high){
            if(nums[mid] == 0){
                swap(nums, low, mid);
                low++;
                mid++;
            } else if (nums[mid] == 1) {
                mid++;
            }else {
                swap(nums, mid, high);
                high--;
            }
        }
    }

    public static void swap(int[] nums, int i, int j){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    // \y  [BETTER] :  Approach: Count and Overwrite
    /*
    * Approach: Count and Overwrite
        * 1. Traverse the array once and maintain three variables: count0, count1, count2.
        * 2. Count how many 0s, 1s and 2s are present.
        * 3. Traverse the array again and overwrite:
        *    - First count0 positions with 0.
        *    - Next count1 positions with 1.
        *    - Remaining count2 positions with 2.
        * Example:
        * Input:  [2, 0, 2, 1, 1, 0, 2, 0]

        * Counts:
        * 0s = 3
        * 1s = 2
        * 2s = 3

        * Output: [0, 0, 0, 1, 1, 2, 2, 2]
    */
}
