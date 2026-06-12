package TP.Array;

public class question_8 {
    static void main(String[] args) {
        int arr[]={4,6,2,7,2,8,1,5,9};
        int odd=0;
        int even=0;
        for(int i:arr){
            if(i%2==0){
                even++;
            }else{
                odd++;
            }
        }
        System.out.println("The total even number is:"+even);
        System.out.println("The total odd number is:"+odd);
    }
}
