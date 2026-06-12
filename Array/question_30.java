package TP.Array;

import java.util.Arrays;

public class question_30 {
    static void main(String[] args) {
         int arr[]={4,6,0,2,0,1,0};
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]==0){
                arr[i]=1;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
