import java.util.*;
import java.io.*;

class Solution {
    public String solution(String s) {
        
        String[] s_arr = s.split(" ");
        String answer = Arrays.toString(s_arr);
        int max_num = Integer.MIN_VALUE;
        int min_num = Integer.MAX_VALUE;
        for(int i = 0; i < s_arr.length; i++){
            int s_arr_i_num = Integer.parseInt(s_arr[i]);
            // if 분기 따로 작성
            if(max_num < s_arr_i_num){
                max_num = s_arr_i_num;
            } 
            if(min_num > s_arr_i_num){
                min_num = s_arr_i_num;
            }
            
        }
        String answer_num = min_num + " " + max_num ;
        return answer_num;
    }
}