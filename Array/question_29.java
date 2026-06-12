package TP.Array;

import java.util.Arrays;

public class question_29 {
    static void main(String[] args) {
        int arr[]={5,-1,3,-8,-4,9,-2};
        for (int i = 0; i < arr.length ; i++) {
            if(arr[i]<0){
                arr[i]=1;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
