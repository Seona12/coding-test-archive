import java.util.*;
import java.io.*;

public class Main{
    //방향 배열을 전역 변수로
    static final int[] dr = {0,0,-1,1};
    static final int[] dc = {1,-1,0,0};
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] grid = new int[n][n];
        
        for(int i = 0; i < n; i++){
            //줄로 입력받기
            String row = sc.next();
            //grid에 저장
            for(int j = 0; j < n; j++){
                grid[i][j] = row.charAt(j) - '0';
            }
        }
        
        
        boolean[][] visited = new boolean[n][n];
        
        List<Integer> answer = new ArrayList<>();
        
        // dfs에서 return되는 count 값을 배열에 저장
        // 단지 하나 돌때마다 실행될 수 있도록
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                if(grid[i][j] == 1 && !visited[i][j]){// 미방문 집을 발견했을 때만 DFS 시작
                    answer.add(dfs(i,j,grid,visited)); // 하나로 이어지는게 아니므로 그 지점에서부터 dfs 수행.
                }
            }
        }
        Collections.sort(answer);
        System.out.println(answer.size());
        for(int num : answer){
            System.out.println(num);
        }
        
        
    }
    static int dfs(int sr, int sc, int[][] grid, boolean[][] visited){
        int n = grid.length;
        int count = 1; // 이웃 수 더하기
        //방문
        visited[sr][sc] = true;
        
        
        //방향 배열 : 상하좌우이므로
        for(int i = 0; i < 4; i++){
            int nr = sr + dr[i];
            int nc = sc + dc[i];
            if(nr >= 0 && nr < n && nc >= 0 && nc < n){
            if(grid[nr][nc] == 1 && !visited[nr][nc]){ // 이 조건은 옆칸으로 이동해도 되는지에 대한 조건
                count += dfs(nr,nc,grid,visited);
                visited[nr][nc] = true;
                }
            }
        }

        return count;
    }
}