package TP.Array;

import java.util.Arrays;

public class question_11 {
    static void main(String[] args) {
        int arr1[]={2,3,4,6};
        int arr2[]={4,5,7,8};
        int mainArr[]=new int[arr1.length + arr2.length];

        for(int i=0;i<arr1.length;i++){
            mainArr[i]=arr1[i];
        }
        for(int i=0;i<arr2.length;i++){
            mainArr[arr1.length+i]=arr2[i];
        }

        System.out.println("Main array: "+ Arrays.toString(mainArr));
    }
}
