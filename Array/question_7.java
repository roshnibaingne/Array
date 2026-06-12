package TP.Array;

public class question_7 {
    static void main(String[] args) {
     int arr[]={4,3,1,6,3,4,7};
     int target=6;
     boolean found=false;

     for(int i:arr){
         if(i==target){
             found=true;
             break;
         }
     }
     if(found){
         System.out.println("Element found");
     }else{
         System.out.println("Element not found");
     }
    }
}
