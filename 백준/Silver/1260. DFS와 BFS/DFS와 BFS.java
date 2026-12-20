import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int v = sc.nextInt(); //시작 정점
        
        //인접리스트 선언, 인접리스트 내부의 리스트를 n개로 초기화
        List<List<Integer>> graph = new ArrayList<>();
        for(int i = 0; i <= n; i++){
            graph.add(new ArrayList<>());
        }
        
        for(int i = 0; i < m; i++){
            int a = sc.nextInt();
            int b = sc.nextInt();
            //양방향 그래프이므로 2번 진행
            graph.get(a).add(b);
            graph.get(b).add(a);
        }
        //작은 번호부터 방문해야하므로, graph 정렬
        for(int i = 0; i <= n; i++){
            Collections.sort(graph.get(i));
        }
        //dfs main 로직
        dfs(v,graph,new boolean[n+1]);
        System.out.println();
        //bfs main 로직
        bfs(v,graph,new boolean[n+1]);

    }
    //bfs 함수
    static void bfs(int start, List<List<Integer>> graph, boolean[] visited){
        //큐 선언
        Deque<Integer> queue = new ArrayDeque<>();
        //큐에 start입력
        queue.offer(start);
        visited[start] = true;
        
        while(!queue.isEmpty()){
            int cur = queue.poll();
            System.out.print(cur + " ");
            
            for(int nxt:graph.get(cur)){
                if(!visited[nxt]){
                    queue.offer(nxt); // 방문하지 않았을때만 nxt를 큐에 넣기
                    visited[nxt] = true;
                }
            }
        }
    }
    static void dfs(int start, List<List<Integer>> graph, boolean[] visited){
        visited[start] = true; //방문 먼저
        System.out.print(start + " ");
        for(int nxt : graph.get(start)){
            if(!visited[nxt]){
                dfs(nxt,graph,visited);
            }
        }
        
    } 
}