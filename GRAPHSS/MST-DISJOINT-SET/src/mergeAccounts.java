import java.util.*;
import imp.DSUbySize;

public class mergeAccounts {
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n = accounts.size();
        DSUbySize ds = new DSUbySize(n);
        HashMap<String, Integer> mapMailNode = new HashMap<>();

        for(int i =0; i<n; i++){
            for(int j =1;j<accounts.get(i).size(); j++){
                String mail = accounts.get(i).get(j);
                if(mapMailNode.containsKey(mail) == false){
                    mapMailNode.put(mail, i);
                } else {
                    ds.UnionBySize(i, mapMailNode.get(mail));
                }
            }
        }
        ArrayList<String>[] mergedMail = new ArrayList[n];
        for(int i =0; i<n ;i ++) mergedMail[i] = new ArrayList<String>();

        for(Map.Entry<String, Integer> it : mapMailNode.entrySet()){
            String mail = it.getKey();
            int node = ds.findUPar(it.getValue());
            mergedMail[node].add(mail);
        }
        List<List<String>> ans = new ArrayList<>();
        for(int i =0; i<n;i++){
            if(mergedMail[i].size() == 0) continue;
            Collections.sort(mergedMail[i]);
            List<String> temp = new ArrayList<>();
            temp.add(accounts.get(i).get(0));
            for(String it: mergedMail[i]){
                temp.add(it);
            } ans.add(temp);
        }
        return ans;
    }
}
