package TP.Array;

public class question_19 {
    static void main(String[] args) {
        int arr[]={4,7,2,8,1,5};
        int largest=Integer.MIN_VALUE;
        int secondLargest=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>largest){
                secondLargest=largest;
                largest=arr[i];
            }else if(arr[i]>secondLargest && arr[i] != largest){
                secondLargest=arr[i];
            }
        }
        System.out.println("Second Largest is: "+ secondLargest);
    }
}
