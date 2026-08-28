public class patternTwo {
    public void p2(int N){
        for (int i = 0; i < N; i++) {
            // Loop for columns (stars in each row)
            for (int j = 0; j <= i; j++) {

                    System.out.print(i);

            }
            // Move to next line after each row
            System.out.println();
        }
    }

    public static void main(String[] args) {
        patternTwo sol = new patternTwo();
        int N = 5;
        sol.p2(N);
    }
}
