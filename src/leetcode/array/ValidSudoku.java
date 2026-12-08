package leetcode.array;

import java.util.HashSet;
import java.util.Set;

/**
 * Top Interview Questions[easy]: Valid Sudoku
 */
public class ValidSudoku {
    static void main(String[] args) {
        //
    }

    class Solution {
        boolean isValidSudoku(char[][] board) {
            Set<String> set = new HashSet<>();

            for(int i = 0; i < 9; i++){
                for(int j = 0; j < 9; j++){
                    char tmp = board[i][j];
                    if(tmp == '.') continue;

                    int area = (j / 3) + (i / 3 * 3);
                    if(!set.add("row" + i + tmp) || !set.add("col" + j + board[i][j]) || !set.add("area" + area + board[i][j])) return false;
                }
            }

            return true;
        }
    }
}
