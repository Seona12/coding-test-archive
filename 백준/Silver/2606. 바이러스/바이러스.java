import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int computer_count = sc.nextInt();
        int n = sc.nextInt();
        List<List<Integer>> graph = new ArrayList<>();
        //인접리스트 초기화
        for(int i = 0; i <= computer_count; i++){
            graph.add(new ArrayList<>());
        }
        
        //인접리스트 값 넣기, 양방향
        for(int i = 0; i < n; i++){
            int a = sc.nextInt();
            int b = sc.nextInt();
            graph.get(a).add(b);
            graph.get(b).add(a);
        }
        
        //bfs 메인 실행 로직
        int answer = bfs(graph, new boolean[computer_count+1]);
        System.out.println(answer);
        
    }
    //bfs
    static int bfs(List<List<Integer>> graph, boolean[] visited){
        int count = 0;
        
        Deque<Integer> queue = new ArrayDeque<>();
        queue.offer(1);
        visited[1] = true;
        
        while(!queue.isEmpty()){
            int cur = queue.poll();
            for(int nxt : graph.get(cur)){
                if(!visited[nxt]){
                    queue.offer(nxt);
                    visited[nxt] = true;
                    count++;
                }
            }
        }
        return count;
    }
}