//https://leetcode.com/problems/number-of-operations-to-make-network-connected/

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import java.util.*;
import imp.DSUbySize;
// remember during coding tests, interviews -> vo DSUbySize vala class separate banega not inside solution class -- VERY IMPORTANT.

class Solution {
    public int makeConnected(int n, int[][] connections) {
        if(connections.length < n - 1) return -1;
        DSUbySize ds = new DSUbySize(n);
        int countExtra = 0; // extra cables that can be moved somewhere else
        for(int i = 0; i < connections.length; i++){
            int u = connections[i][0];
            int v = connections[i][1];
            if(ds.findUPar(u) == ds.findUPar(v)){
                countExtra++; //this is redundant / extra cable
            } else{
                ds.UnionBySize(u, v); // cable connects two previously separate components, so we merge them
            }
        }
        // how many disconnected groups of computers are left!!
        int countComponents = 0;
        for(int i = 0; i < n; i++){
            if(ds.findUPar(i) == i){
                countComponents++;
            }
        }
        if(countExtra >= countComponents - 1){ //Do I have enough spare cables to connect all the disconnected components?
            return countComponents - 1;
        }
        return -1;
    }
}