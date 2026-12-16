import java.util.*;
import java.io.*;

class Solution {
    public int solution(int[] priorities, int location) {
        
        int answer = 0;
        Queue<int[]> queue = new ArrayDeque<>();
        //큐에 int배열 넣기
        for(int i = 0; i < priorities.length; i++){
            queue.offer(new int[]{i, priorities[i]});
        }
        while(!queue.isEmpty()){
            int[] front = queue.poll();
            int front_index = front[0];
            int front_priority = front[1];
            
            boolean high_priority = false;
            
            // queue 순회하면서 다른 task 중에 현재값보다 우선순위 높은 요소가 하나라도 있으면 offer하면 되므로 for문 탈출.
            for(int[] task : queue){
                if(task[1] > front_priority){
                    high_priority = true;
                    break;
                }
            }
            //high_priority 일 경우에 queue.offer, 아니면 방금 꺼낸 프로세스 실행(실행횟수 ++)
            if(high_priority){
                queue.offer(front);
            } else{
                answer++;
                if(front_index == location){
                    break;
                }
            }
            
        }
        
        return answer;
    }
}