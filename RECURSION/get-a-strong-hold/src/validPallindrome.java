public class validPallindrome {
    public boolean isPallindrome(int i, String s){
        if(i>= s.length()/2) return false;
        if(s.charAt(i)!=s.charAt(s.length()-1))return false;
        return isPallindrome(i+1,s);
    }
}
