import java.util.*;
import java.io.*;

class Solution {
    boolean solution(String s) {
        Deque<Character> stack = new ArrayDeque<>();
    
            for(int i = 0; i < s.length(); i++){
                if(s.charAt(i) == '('){
                    stack.push(s.charAt(i));
                } else{
                    if(stack.isEmpty()){
                        return false;
                    }
                    stack.pop();
                }
                
            
        }

        return stack.isEmpty(); // 여는 괄호가 남아있을 수 있으므로
    }
}