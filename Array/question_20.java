package TP.Array;

public class question_20 {
    static void main(String[] args) {
        int arr[]={2,4,1,5,6,8};
        int smallest=Integer.MAX_VALUE;
        int secondSmallest=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<smallest){
                secondSmallest=smallest;
                smallest=arr[i];
            }else if(arr[i]>secondSmallest &&  arr[i] < smallest)
            {
                secondSmallest=arr[i];
            }
        }
        System.out.println(secondSmallest);
    }
}
