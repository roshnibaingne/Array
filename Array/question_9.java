package TP.Array;

import java.util.Arrays;

public class question_9 {
    static void main(String[] args) {
        int arr[]={3,2,5,6,3,8,1,9,4,2,6,0};
        int even=0;
        int odd=0;
        for(int i:arr){
            if(i%2==0){
                even++;
            }else{
                odd++;
            }
        }
        int evenArr[]=new int[even];
        int oddArr[]=new int [odd];

        int e=0,o=0;
        for(int i:arr){
            if(i%2==0){
                evenArr[e++]=i;
            }else{
                oddArr[o++]=i;
            }
        }
        System.out.println("Even: " + Arrays.toString(evenArr));
        System.out.println("Odd: " + Arrays.toString(oddArr));
    }
}
