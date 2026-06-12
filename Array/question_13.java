package TP.Array;

public class question_13 {
    static void main(String[] args) {
        int arr[]={4,2,7,2,9};
        int target=2;
        int index=-1;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]==target){
            index=i;
                break;
            }
        }
        System.out.println( "Index: "+ index);
    }
}
