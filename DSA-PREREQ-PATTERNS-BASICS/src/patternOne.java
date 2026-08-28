public class patternOne {
    public void p1(int N){
        for(int i =0; i<N; i++){
            for(int j = 0; j<N; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        patternOne sol = new patternOne();
        int N = 5;
        sol.p1(N);
    }
}
