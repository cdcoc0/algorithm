package leetcode.array;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Top Interview Questions[easy]: Intersection Of Two Arrays II
 */
public class IntersectionOfTwoArrays2 {
    static void main(String[] args) {
        //
    }

    class Solution {
        int[] intersect(int[] nums1, int[] nums2) {
            Map<Integer, Integer> count = new HashMap<>();
            List<Integer> result = new ArrayList<>();

            for(int n1 : nums1) {
                count.put(n1, count.getOrDefault(n1, 0) + 1);
            }

            for(int n2 : nums2) {
                Integer tmp = count.get(n2);
                if(tmp != null && tmp > 0) {
                    result.add(n2);
                    count.put(n2, tmp-1);
                }
            }

            return result.stream().mapToInt(Integer::intValue).toArray();
        }
    }
}
