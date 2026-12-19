import java.util.*;
import java.io.*;

class Solution
{
    public int solution(String s)
    {
        Deque<Character> stack = new ArrayDeque<>();
        stack.push(s.charAt(0));
        for(int i = 1; i < s.length(); i++){
            char current = s.charAt(i);
            if(stack.isEmpty() || stack.peek() != current){
                stack.push(current);
            } else{
                stack.pop();
            }
        }
        return stack.isEmpty() ? 1 : 0; //? 뒤에는 조건이 참일 때, : 뒤에는 조건이 거짓일때 반환값
    }
}