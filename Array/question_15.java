package TP.Array;

import java.util.Arrays;

public class question_15 {
    public static void main(String[] args) {
         int arr[]={1,2,3,4,5};
        for (int i = 0; i < arr.length; i++) {
            arr[i]=arr[i]+1;
        }
        arr[arr.length-1]=0;
        System.out.println(Arrays.toString(arr));
    }
}
