//https://leetcode.com/problems/minimum-bit-flips-to-convert-number/description/

public class minimumBitFlips {
//    public int minBitFlips(int start, int goal){
//        int ans = 0;
//        int xor = start ^ goal;
//        while(xor!=0){
//            ans += xor&1;
//            xor = xor>>1;
//        }
//        return ans;
//    }
    public int minBitFlipsAlt(int start, int goal){
        int num = start ^ goal;
        int cnt = 0;
        for (int i = 0; i < 32; i++) {
            cnt += (num & 1);
            num = num >> 1; //right shift removes the last number..
        }
        return cnt;
    }

}
