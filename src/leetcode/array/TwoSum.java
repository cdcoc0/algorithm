package leetcode.array;

import java.util.HashMap;
import java.util.Map;

/**
 * Top Interview Questions[easy]: Two Sum
 */
public class TwoSum {
    static void main(String[] args) {
        //
    }

    class Solution {
        int[] twoSum(int[] nums, int target) {
            Map<Integer, Integer> map = new HashMap<>();
            for(int i = 0; i < nums.length; i++){
                if(map.containsKey(nums[i])){
                    return new int[] {map.get(nums[i]), i};
                }

                map.put(target-nums[i], i);
            }

            throw new IllegalArgumentException("No Solution");
        }
    }
}
