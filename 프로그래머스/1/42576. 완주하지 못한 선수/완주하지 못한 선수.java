import java.util.*;
import java.io.*;

class Solution {
    public String solution(String[] participant, String[] completion) {
        HashMap<String, Integer> count = new HashMap<>();
        
        // 참가자 배열 +1
        for(String person : participant){
            int current = count.getOrDefault(person,0); //person이 있으면 그 값을 가져오고, 아니면 0 default값
            int next = current + 1;
            count.put(person, next);
        }
        // 완주자 배열 -1
        for(String person : completion){
            int current = count.get(person); //person 값 가져오기
            int next = current - 1;
            count.put(person, next);
        }
        //출력
        for(String person : count.keySet()){
            int person_num = count.get(person);
            
            if(person_num > 0){ //0보다 크면 완주 못한 선수
                return person;
            }
        }
        return "";
        
        
    }
}