package Array;
// \b https://leetcode.com/problems/majority-element/description/

import java.util.HashMap;
public class A1_MajorityElement1 {

    // \g [OPTIMAL]: Moore's Voting Algorithm
    /*
    * We maintain a candidate and its count. If the same element appears, we increase the count; otherwise, we decrease it.
    * When the count reaches zero, we pick a new candidate. Since the majority element appears more than half the time, it survives the cancellation process.
    * */
    public static int majorityElement(int[] nums) {
        int currentNum = nums[0];
        int count = 0;
        for (int num : nums) {
            if (count == 0) {
                currentNum = num;
            }
            if (currentNum == num) {
                count++;
            } else {
                count--;
            }
        }
        return currentNum;
    }

    // \y [Better]: With HashMap
    public static int majorityElementB(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int n = nums.length;
        for(int num : nums){
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for(int key : map.keySet()) {
           if(map.get(key) > n){
               return key;
           }
        }
        return -1;
    }

}
