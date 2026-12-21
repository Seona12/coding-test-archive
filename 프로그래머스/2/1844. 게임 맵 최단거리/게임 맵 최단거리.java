import java.util.*;

class Solution {
    public int solution(int[][] maps) {
        int n = maps.length;
        int m = maps[0].length;
        int[][] dist = new int[n][m];
        
        return bfs(0, 0, maps, dist);
    }
    static int bfs(int sr, int sc, int[][] maps, int[][] dist){
        int n = maps.length;
        int m = maps[0].length;
        
        
        int[] dr = {1,-1,0,0};
        int[] dc = {0,0,1,-1};
        
        // 큐 선언
        Queue<int[]> queue = new ArrayDeque<>();
        queue.offer(new int[]{sr,sc});
        dist[0][0] = 1; // 거리 저장
        
        while(!queue.isEmpty()){
            int[] cur = queue.poll();
            int r = cur[0];
            int c = cur[1];
            
            // r,c의 마지막 값일때 거리 정보 return
            if(r == n-1 && c == m-1){
                return dist[r][c];
            }
            for(int i = 0; i < 4; i++){
                int nr = r + dr[i]; // 현재 r + 방향 r 더하기
                int nc = c + dc[i]; // 현재 c + 방향 c 더하기
                
                if(nr >= 0 && nr < n && nc >= 0 && nc < m){
                    if(maps[nr][nc] == 1){ // 1이 길이므로, 1일 경우를 판별하는 용도
                        if(dist[nr][nc] == 0){ // visited 배열 대용. 거리정보 없으면 아직 방문 못한 노드이므로 방문해야함.
                            queue.offer(new int[]{nr, nc});
                            dist[nr][nc] = dist[r][c] + 1; // 기존 거리에 1 더하기
                        }
                    }
                }
            } 
        }
        return -1; //예외처리
    }
}