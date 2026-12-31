import java.util.*;
import java.io.*;

public class Main{
    static char[][] tree;
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        tree = new char[N][2]; //left, right 노드
        for(int i = 0; i < N; i++){
            char root = sc.next().charAt(0);
            char left = sc.next().charAt(0);
            char right = sc.next().charAt(0);
            
            tree[root - 'A'][0] = left;
            tree[root - 'A'][1] = right;
        }
        predfs('A',tree);
        System.out.println();
        indfs('A', tree);
        System.out.println();
        postdfs('A', tree);
    }
    //전위 순회
    static void predfs(char start, char[][] tree){
        if(start == '.'){return;} //종료 조건
        System.out.print(start);
        
        for(char nxt:tree[start - 'A']){
            predfs(nxt,tree);
        }
    }
    //후위 순회
    static void postdfs(char start, char[][] tree){
        if(start == '.'){return;} //종료 조건
        
        for(char nxt:tree[start - 'A']){
            postdfs(nxt,tree);
        }
        System.out.print(start);
    }
    
    //중위 순회
    static void indfs(char start, char[][] tree){
        if(start == '.'){return;} //종료 조건
        //왼쪽 dfs
        indfs(tree[start - 'A'][0], tree); // 요소가 하나이므로 for 안 쓰고 진행
        // 출력
        System.out.print(start);
        //오른쪽 dfs
        indfs(tree[start - 'A'][1], tree);
    }
    
}