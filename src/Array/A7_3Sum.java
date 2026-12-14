package Array;

import java.util.*;

public class A7_3Sum {
    //    \g  [OPTIMAL]
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> li = new ArrayList<>();
        int n = nums.length;
        Arrays.sort(nums); // Sorting the array, will be cleared in 'while' loop

        for (int i = 0; i < n; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            int j = i + 1;
            int k = n - 1;

            while (j < k) {
                int sum = nums[i] + nums[j] + nums[k];
                // Since the array is sorted and now if the sum < 0 then j has to increment.
                if (sum < 0) {
                    j++;
                } else if (sum > 0) {
                    k--;
                } else {
                    li.add(List.of(nums[i], nums[j], nums[k]));
                    j++;
                    k--;
                    while (j < k && nums[j] == nums[j - 1]) j++;
                    while (j < k && nums[k] == nums[k + 1]) k--;
                }
            }
        }
        return li;
    }


    // \y  [BETTER] : Use of HashSet
    public List<List<Integer>> threeSumB(int[] nums) {
        HashSet<List<Integer>> ansSet = new HashSet<>();
        int n = nums.length;
        // Fix one element and find the other two using a Set.
        for (int i = 0; i < n; i++) {
            HashSet<Integer> set = new HashSet<>();
            for (int j = i + 1; j < n; j++) {
                // Find the number needed to make the sum zero.
                int third = -(nums[i] + nums[j]);

                if (set.contains(third)) {
                    List<Integer> temp = new ArrayList<>(List.of(nums[i], nums[j], third));

                    // Keep triplets in the same order to avoid duplicates.
                    Collections.sort(temp);
                    ansSet.add(temp);
                }
                // Store the current element for upcoming lookups.
                set.add(nums[j]);
            }
        }
        return new ArrayList<>(ansSet);
    }
}
