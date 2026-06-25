import java.util.Stack;
//O(n) in both cases........

//https://leetcode.com/problems/asteroid-collision/description/
// positive moves right, negative left
// when two are equal, both get destroyed...
public class asteroidColl {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < asteroids.length; i++) {
            int current = asteroids[i];
            boolean destroyed = false;

            // Collision happens only if current asteroid is moving left (negative)
            // and the top of the stack is moving right (positive)
            while(!st.isEmpty() && current<0 && st.peek()>0){
                // current less than 0 means negative asteroid which moves left
                int top = st.peek();
                if(top < -current){
                    st.pop(); // top explodes, check for furhter collision
                }else if( top == -current){
                    st.pop();
                    destroyed = true;
                    break;
                } else{
                    destroyed = true; //current asteroid destrous
                    break;
                }
            }
            // if current ast survives..
            if(!destroyed){
                st.push(current);
            }
        }
        // conv stack to array
        int[] result = new int[st.size()];
        for (int i = result.length -1; i >=0 ; i--) {
            result[i] = st.pop();
        }
        return result;
    }

}
