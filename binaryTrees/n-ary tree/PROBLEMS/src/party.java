import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class party {
    int dfs(int node, int parent, List<List<Integer>> tree){
        int height = 0;
        for(int child: tree.get(node)){
            if(child == parent) continue;
            height = Math.max(height, dfs(child, node, tree));
        }
        return 1 + height;
    }
    int minimumGroups(int n, int[] p){
        List<List<Integer>> tree = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            tree.add(new ArrayList<>());
        }
        //add edges
        for (int i = 0; i < n; i++) {
            if(p[i] != -1){
                tree.get(p[i]).add(i);
                tree.get(i).add(p[i]);
            }
        }
        int ans = 0;
        //run dfs from every root
        for (int i = 0; i < n; i++) {
            if(p[i] == -1){
                ans = Math.max(ans, dfs(i, -1, tree));
            }
        }
        return ans;
    }
}

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] p = new int[n];

        for (int i = 0; i < n; i++) {
            p[i] = sc.nextInt();
            if (p[i] != -1) p[i]--; // 0-based
        }

        party solver = new party();
        System.out.println(solver.minimumGroups(n, p));
    }
}

