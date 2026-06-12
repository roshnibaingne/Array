package TP.Array;

public class question_31 {
    static void main(String[] args) {
        int arr[]={4,6,2,7,1,9,8};
        int smallest=arr[0];
        int largest=arr[0];
        for (int i = 1; i <arr.length ; i++) {
            if(arr[i]<smallest){
                smallest=arr[i];
            }
            if(arr[i]>largest){
                largest=arr[i];
            }
        }
        int difference=largest-smallest;
        System.out.println("Difference is "+difference);
    }
}
