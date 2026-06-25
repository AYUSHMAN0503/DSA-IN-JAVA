// O(n) in both..
public class revWords {
    public String reverseWords(String s){
        String[] words = s.trim().split("\\s+");

        StringBuilder sb = new StringBuilder();
        for (int i = words.length-1; i >= 0; i--) { // ulta shuru krte h kyuki reverse chahiye...
            sb.append(words[i]); //appends the current word to
            if(i!=0) sb.append(" ");//👉 Add a space between words, but not after the last word.

        }
        return sb.toString(); // string builder to string...
    }

    public static void main(String[] args) {
        String s = " Lionel Messi";
        revWords sol = new revWords();
        System.out.println(sol.reverseWords(s));
    }
}
