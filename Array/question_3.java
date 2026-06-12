public class question_3 {
    static void main(String[] args) {
      int arr[]={3,6,2,9,7,1,};
      int min=Integer.MAX_VALUE;
      int max=Integer.MIN_VALUE;
      for(int i=0;i<arr.length;i++){
          if(arr[i]<min){
              min=arr[i];
          }
          if(arr[i]>max){
              max=arr[i];
          }
      }
        System.out.println("The minimum is : " + min);
        System.out.println("The maximum is : " + max);
    }
}
