import java.util.*;
import java.io.*;

public class Main{
    static boolean[] visited;
    static int[] parent;
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        List<List<Integer>> graph = new ArrayList<>();
        //인접리스트 초기화
        for(int i = 0; i <= N; i++){
            graph.add(new ArrayList<>());
        }
        //값 입력
        for(int i = 0; i < N-1; i++){
            int a = sc.nextInt();
            int b = sc.nextInt();
            graph.get(a).add(b);
            graph.get(b).add(a);
        }
        //bfs 실행로직
        visited = new boolean[N+1];
        parent = new int[N+1];
        bfs(1,graph, visited);
        for(int i = 2; i <= N; i++){
            System.out.println(parent[i]);
        }
        
    }
    //bfs
    static void bfs(int start, List<List<Integer>> graph, boolean[] visited){
        Queue<Integer> q = new ArrayDeque<>();
        q.offer(start);
        visited[start] = true;
        while(!q.isEmpty()){
            int cur = q.poll();
            for(int nxt : graph.get(cur)){
                if(!visited[nxt]){
                    visited[nxt] = true;
                    q.offer(nxt);
                    //nxt노드의 parent는 cur이므로
                    parent[nxt] = cur;
                }
            }
        }
    }
}