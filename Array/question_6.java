package TP.Array;

import java.util.Arrays;

public class question_6 {
    static void main(String[] args) {
        int arr[]={4,3,1,6,3,2,3};
        int key=3;
        int change=9;
        for(int i=0;i< arr.length;i++){
            if(arr[i]==key){
                arr[i]=change;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
    }

