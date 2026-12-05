package leetcode.array;

/**
 * Top Interview Questions[easy]: Move Zeroes
 */
public class MoveZeroes {
    static void main(String[] args) {
        //
    }

    class Solution {
        void moveZeroes(int[] nums) {
            int next = 0;

            // Two Pointer
            for(int i = 0; i < nums.length; i++){
                if(nums[i] == 0) continue;

                nums[next++] = nums[i];
            }

            for(int i = next; i < nums.length; i++){
                nums[i] = 0;
            }
        }
    }
}
