import java.util.*;
import java.io.*;

class Solution {
    public boolean solution(String[] phone_book) {

        
        HashSet<String> count = new HashSet<>();
        
        //1. 전화번호를 HashSet에 저장
        for(int i = 0; i < phone_book.length;i++){
            count.add(phone_book[i]);
        }
        //2. substring 비교
        for(String answer : count){
            for(int j = 1; j < answer.length(); j++){
                String new_word = answer.substring(0,j);
                if(count.contains(new_word)){
                    return false; //substring 있으면 false 출력
                }
            }
        }
        return true; // 없으면 항상 true
        
    }
}