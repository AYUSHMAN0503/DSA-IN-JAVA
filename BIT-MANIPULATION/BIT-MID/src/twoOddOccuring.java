//https://www.geeksforgeeks.org/problems/two-numbers-with-odd-occurrences5846/1

import java.util.ArrayList;

public class twoOddOccuring {
    ArrayList<Integer> twoOddNum(int[] arr) {
        int n = arr.length;
        ArrayList<Integer> res = new ArrayList<>();

        int XOR = 0;
        for(int i =0; i<n; i++){
            XOR = XOR^arr[i];
        }
        int rightmost = (int)(XOR & (XOR-1))^(int)XOR;//VARIABLE TO GET RIGHTMOST SET BIT..
        int XOR1 = 0, XOR2 = 0; // TWO BUCKETS

        for(int i =0; i<n; i++){
            if((arr[i] & rightmost) != 0){
                XOR1 = XOR1^arr[i];
            } else XOR2 ^= arr[i];
        }
        if (XOR1 > XOR2) { // do it acc to in which sorted order the question asks
            res.add(XOR1);
            res.add(XOR2);
        } else {
            res.add(XOR2);
            res.add(XOR1);
        }

        return res;
    }
}
