package TP.Array;

public class question_21{
    static void main(String[] args) {
        int arr[]={7,4,9,2,5,3,1,9};
        int n=arr.length;
        for (int i = 0; i < n; i++) {
          for (int j = i + 1; j < n; j++) {
              if(arr[i]==arr[j]){
                  for(int k=j;k<n-1;k++){
                      arr[k]=arr[k+1];
                  }
                  n--;
                  j--;
              }
          }
        }
        for(int i=0;i<n;i++){
            System.out.println(arr[i]+ " ");
        }
    }
}
