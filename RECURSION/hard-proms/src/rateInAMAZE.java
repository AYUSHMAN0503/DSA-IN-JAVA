//https://www.geeksforgeeks.org/problems/rat-in-a-maze-problem/1&selectedLang=python3
import java.util.*;
public class rateInAMAZE {
    public ArrayList<String> ratInMaze(int[][] maze) {
        int n = maze.length;
        ArrayList<String> result = new ArrayList<>();
        boolean[][] visited = new boolean[n][n];

        if(maze[0][0] == 0) return result; // khali maze
        backtrack(0,0,maze,visited,"",result,n);
        Collections.sort(result);
        return result;
    }
    private void backtrack(int i, int j, int[][]maze, boolean[][] visited, String path, ArrayList<String> result, int n){
        if(i == n-1 && j == n-1){
            result.add(path);
            return;
        }
        visited[i][j] = true;
        // d - down
        if(i+1 <n && maze[i+1][j] == 1 && !visited[i+1][j]){
            backtrack(i+1,j,maze,visited, path + 'D',result, n);
        }
        //left
        if(j-1>=0 && maze[i][j-1] ==1 && !visited[i][j-1]){
            backtrack(i,j-1,maze,visited,path+'L',result,n);
        }
        // up
        if(i-1>=0 && maze[i-1][j] == 1 && !visited[i-1][j]){
            backtrack(i-1,j,maze,visited,path+'U',result,n);
        }
        //right
        if(j+1<n && maze[i][j+1] ==1 && !visited[i][j+1]){
            backtrack(i,j+1,maze,visited,path+'R',result,n);
        }
        visited[i][j] = false;
    }
}

// time com: O(4^n*m)
// space - O(n*m)