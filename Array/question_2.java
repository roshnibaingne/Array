public class question_2 {
    public static void main(String[] args) {
        int arr[]={4,3,2,1,5,6};
        int sum=0;
        int avg=0;
        for(int i=0;i<arr.length;i++){
            sum +=arr[i];
        }
        avg=sum/arr.length;
        System.out.println(avg);
    }
}
