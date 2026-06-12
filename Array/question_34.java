package TP.Array;

public class question_34 {
    static void main(String[] args) {
        int arr[]={4,6,2,1,7,8,9};
        int num=4;
        int count=0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>num){
                count++;
            }
        }
        System.out.println("The number of element greater than a given number is: " + count);
    }
}
