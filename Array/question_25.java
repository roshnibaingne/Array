package TP.Array;

public class question_25 {
    static void main(String[] args) {
        int arr[]={5,6,3,2,4};
        int k=2;
        int n=arr.length;
        int temp[]=new int[k];

        for(int i=0;i<k;i++){
            temp[i]=arr[i];
        }
        for(int i=k;i<n;i++){
            arr[i-k]=arr[i];
        }

        for(int i=0;i<k;i++){
            arr[n-k+i]=temp[i];
        }

        for(int i=0;i<n;i++){
            System.out.print(arr[i]);
        }
    }
}
