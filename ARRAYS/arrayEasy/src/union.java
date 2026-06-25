// https://takeuforward.org/data-structure/union-of-two-sorted-arrays/

import java.util.*;

public class union {
    public static List<Integer> findUnion(int[] arr1, int[] arr2){
        int n = arr1.length;
        int m =arr2.length;

        int i =0, j = 0;
        List<Integer> unionList = new ArrayList<>();

        while(i<n && j<m){
            //case1: both are equal
            if(arr1[i] == arr2[j]){
                if(unionList.size() == 0 || unionList.get(unionList.size() - 1) != arr1[i]){
                    unionList.add(arr1[i]);
                }
                i++;
                j++;
            }

            // case 2: arr[i]<arr[j]
            else if(arr1[i]<arr2[j]){
                if(unionList.size() == 0 || unionList.get(unionList.size() - 1) != arr1[i]){
                    unionList.add(arr1[i]);
                }
                i++;
            }
            else{
                if(unionList.size() == 0 || unionList.get(unionList.size() - 1) != arr2[j]){
                    unionList.add(arr2[j]);
                }
                j++;
            }
        }

        // Add remaining elements of arr1
        while (i < n) {
            if (unionList.size() == 0 || unionList.get(unionList.size() - 1) != arr1[i]) {
                unionList.add(arr1[i]);
            }
            i++;
        }

        // Add remaining elements of arr2
        while (j < m) {
            if (unionList.size() == 0 || unionList.get(unionList.size() - 1) != arr2[j]) {
                unionList.add(arr2[j]);
            }
            j++;
        }
        return unionList;
    }


    public static void main(String[] args) {
        int[] arr1 = {5,6,7,8};
        int[] arr2 = {1,2,3,8};

        List<Integer> result = findUnion(arr1, arr2);
        System.out.println(result);
    }
}
