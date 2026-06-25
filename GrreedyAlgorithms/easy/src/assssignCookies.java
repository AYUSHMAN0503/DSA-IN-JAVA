//https://leetcode.com/problems/assign-cookies/description/
import java.util.*;
public class assssignCookies {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(s);
        Arrays.sort(g);
        int n = g.length;
        int m = s.length;
        int left = 0;
        int right = 0;
        while(left<m && right<n){
            if(g[right]<=s[left]){
                right = right +1;
            }
            left = left + 1;
        }
        return right;
    }
}
