import java.util.*;
import java.io.*;

class Solution {
    public int solution(String t, String p) {
        int answer = 0;
        int p_length = p.length();
        long p_int = Long.parseLong(p);
        // t_newString = t.substring(0,3); , substring(3,5)if p < t_newString (answer++;)
        for(int i = 0; i <= t.length() - p_length; i++){
            long t_newInt = Long.parseLong(t.substring(i,i+p_length));
            if(t_newInt <= p_int){
                answer++;
            }

        }
        return answer;
        
    }
}