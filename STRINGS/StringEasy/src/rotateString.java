// lc 796
//O(n) for both time and space..
public class rotateString {
    public boolean rotationString(String s, String goal){
        if(s.length() != goal.length()) return false;
        String combined = s +s;
        return combined.contains(goal);
    }
}

/* dry run
s = "abcde", goal = "cdeab"
s + s = "abcdeabcde"
"cdeab" is a substring → ✅ true

 */
