//https://www.geeksforgeeks.org/problems/floor-in-bst/1


public class floorBST {
    class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            left = right = null;
        }
    }
    public static int floor(Node root, int x) {
        int floor = -1;
        while(root!= null){
            if(root.data == x){
                return x;
            } else if(root.data>x){
                root = root.left;
            } else{
                floor = root.data;
                root = root.right;
            }
        }
        return floor;

    }
}
