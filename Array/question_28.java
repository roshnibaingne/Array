package TP.Array;

public class question_28 {
    static void main(String[] args) {
        int arr[]={4,2,6,1,8,5,2};
        int oddSum=0;
        int evenSum=0;
        for (int i = 0; i < arr.length ; i++) {
            if(arr[i]%2==0){
                evenSum+=arr[i];
            } else if (arr[i]%2 !=0) {
                oddSum+=arr[i];
            }
        }
        System.out.println("The sum of even number is : " +evenSum);
        System.out.println("The sum of odd number is : " +oddSum);
    }
}
