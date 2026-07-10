//https://www.geeksforgeeks.org/problems/largest-element-in-array4009/0?utm_source=youtube

import java.util.*;
public class largestElement {
    public static void main(String[] args) {
        int[] arr1 ={10,12,65,4,0};
        System.out.println("the largest element in the array1 is: " + sort(arr1));
        int[] arr2={8,10,6,22,3};
        System.out.println("the largest element in the array2 is: "+ sort(arr2));
    }
    static int sort(int[] arr){
        int max = arr[0];
        for(int i = 0; i< arr.length; i++){
            if(arr[i]> max){
                max = arr[i];
            }
        }
        return max;
    }
    static int sort1(int[] arr){
        int n = arr.length;
        int max = arr[0];
        for(int i =0; i<n; i++){
            if(arr[i]> max){
                max = arr[i];
            }
        }
        return max;
    }

}