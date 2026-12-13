package Array;

import java.util.HashMap;

public class A6_2Sum {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        int[] res = new int[2];
        HashMap<Integer, Integer> map = new HashMap<>();

        // Store previously visited elements as <Number, Index>.
        // For every element, check whether its required complement already exists.
        for (int i = 0; i < n; i++) {
            int rem = target - nums[i];
            if (map.containsKey(rem)) {
                res[0] = i;
                res[1] = map.get(rem);
                break;
            }
            map.put(nums[i], i);
        }
        return res;
    }



    // \r  [Brute Force] : Nested loops, one to pick an element 'a' and second for ele 'b' : a + b = target => Answer
}
