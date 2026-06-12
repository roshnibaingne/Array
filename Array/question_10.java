package TP.Array;

import java.util.Arrays;

public class question_10 {
    static void main(String[] args) {
        int arr[]={4,3,2,5,2};
        int copy[]=new int[arr.length];

        for(int i=0;i<arr.length;i++){
            copy[i]=arr[i];
        }
        System.out.println("Copied array: "+ Arrays.toString(copy));
    }
}
