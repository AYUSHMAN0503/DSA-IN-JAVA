import java.io.BufferedReader;
import java.io.*;
import java.sql.SQLOutput;
import java.util.Arrays;
import java.util.StringTokenizer;

public class currencyArbitrage {
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        double[][] g = new double[m][3]; // 3 because each edge has 3 values(u,v,wt);
        for(int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            g[i][0] = Double.parseDouble(st.nextToken());
            g[i][1] = Double.parseDouble(st.nextToken());
            double rate= Double.parseDouble(st.nextToken());
            g[i][2] = -Math.log(rate);
        }
        double[] dist = new double[n];
        Arrays.fill(dist, 0.0);

        for(int i =0; i<n-1; i++){
            for(double[] a: g){
                int u = (int)a[0];
                int v= (int) a[1];
                double wt =a[2];
                if(dist[u] + wt< dist[v]){
                    dist[v ]= (dist[u]+wt);
                }
            }
        }
        for(double[] b : g){
            int u = (int)b[0];
            int v = (int)b[1];
            double wt = b[2];
            if(dist[u]  + wt<dist[v]){
                System.out.println("Yes");
                return;
            }
        }
        System.out.println("NO");
    }

}
/*🧩 Problem: Detect Profitable Currency Exchange Cycle

You are given N currencies and M exchange rates between them.
Each exchange rate is represented as:
currencyA → currencyB = rate

meaning:
1 unit of currencyA = rate units of currencyB
You start with 1 unit of any currency.
Determine whether there exists a sequence of currency exchanges such that after performing a series of exchanges and returning to the same starting currency, you end up with more than 1 unit.

If such a sequence exists, print:
YES

Otherwise print:
NO
📥 Input Format
N M
u1 v1 rate1
u2 v2 rate2
...
uM vM rateM

Where:

N = number of currencies
M = number of exchange rates
ui, vi = currency indices (0-based)
ratei = conversion rate from ui → vi
📤 Output Format

Print:

YES
if arbitrage exists

otherwise
NO

📊 Constraints

Typical Samsung constraints:
1 ≤ N ≤ 500
1 ≤ M ≤ 5000
0 < rate ≤ 10

Expected complexity target: O(N × M)
🧪 Example 1
Input:
3 3
0 1 0.9
1 2 90
2 0 0.015

Output:
YES

Explanation:
0 → 1 → 2 → 0
1 × 0.9 × 90 × 0.015 = 1.215 > 1
Profit exists ✅

🧪 Example 2
Input:
3 3
0 1 0.5
1 2 2
2 0 0.4

Output:
NO

Explanation:
0 → 1 → 2 → 0
1 × 0.5 × 2 × 0.4 = 0.4 < 1
No profit ❌*/