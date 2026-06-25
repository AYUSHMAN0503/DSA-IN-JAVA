//https://www.geeksforgeeks.org/problems/root-to-leaf-paths/1
import java.util.*;
import imp2.Node;

public class rootToLeaf {
    public static ArrayList<ArrayList<Integer>> Paths(Node root) {
        ArrayList<ArrayList<Integer>> result = new ArrayList<>(); // store all paths
        List<Integer> path = new ArrayList<>(); // current path
        dfs(root, path, result);
        return result;
    }
    private static void  dfs(Node node, List<Integer> path, ArrayList<ArrayList<Integer>> result){
        if(node == null) return;
        path.add(node.data);
        if(node.left == null && node.right == null){
            result.add(new ArrayList<>(path)); //path ki copy result mai..
        } else {
        dfs(node.left, path, result);
        dfs(node.right, path, result);
        }
        path.remove(path.size() -1); // backtracking
    }
}
