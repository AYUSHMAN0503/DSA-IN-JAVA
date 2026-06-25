import java.util.*;

public class KMPalgoLpsArray {
    void buildLPS(String pat, int[] lps){
        int len = 0;
        int i = 1;
        lps[0] = 0;

        while(i<pat.length()){
            if(pat.charAt(i) == pat.charAt(len)){
                len++;
                lps[i] = len;
                i++;
            } else{
                if(len!=0){
                    len = lps[len-1];
                }else{
                    lps[i] = 0;
                    i++;
                }
            }
        }
    }
    List<Integer> kmpSearch(String text, String pattern){
        List<Integer> result = new ArrayList<>();
        int n = text.length(); //bada string, jisme nikalna hai
        int m = pattern.length(); // isme humen lps banaya hai

        int[]lps = new int[m];
        buildLPS(pattern, lps);

        int i =0; //text pt
        int j = 0; // pattern ptr

        while(i<n){
            if(text.charAt(i) == pattern.charAt(j)){
                i++;
                j++;
            }
            if(j==m){
                result.add(i-j); // match found
                j = lps[j-1]; //continue matching
            } else if (i<n && text.charAt(i) != pattern.charAt(j)){
                if(j!=0){
                    j= lps[j-1]; //jump using LPS
                } else {
                    i++;
                }
            }
        }
        return result;

    }
}
