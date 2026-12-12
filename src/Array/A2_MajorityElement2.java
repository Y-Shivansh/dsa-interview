package Array;
// \b https://leetcode.com/problems/majority-element-ii/

import java.util.*;

public class A2_MajorityElement2 {
    // \g [OPTIMAL] : Similar to n/2 in 'A1_MajorityElement1'
    public List<Integer> majorityElement(int[] nums) {
        int n = nums.length;
        int count1 = 0, count2 = 0;
        int ele1 = Integer.MIN_VALUE, ele2 = Integer.MIN_VALUE;

        for(int num : nums){
            if(count1 == 0 && num != ele2){
                ele1 = num;
                count1 = 1;
            }else if(count2 == 0 && num != ele1){
                ele2 = num;
                count2 = 1;
            }else if(ele1 == num){
                count1++;
            }else if(ele2 == num){
                count2++;
            }else{
                count1--;
                count2--;
            }
        }

        // Verify if majority element exists or not. [Manual Check]
        List<Integer> li = new ArrayList<>();
        count1 = 0; count2 = 0;

        for(int num : nums){
            if(ele1 == num) count1++;
            if(ele2 == num) count2++;
        }
        if(count1 > n/3) li.add(ele1);
        if(count2 > n/3) li.add(ele2);

        return li;
    }

    // \y [BETTER] : HashMap
    public List<Integer> majorityElementB(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        List<Integer> res = new ArrayList<>();
        int n = nums.length / 3;
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);

            // If map has freq of num > n/3, and the resulting list does not already contain num -> add it.
            if (map.get(num) > n && !res.contains(num)) {
                res.add(num);
            }

            // Max number of elements with n/3 can be 2.
            if (res.size() == 2) break;
        }
        return res;
    }
}
