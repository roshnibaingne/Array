import java.util.Arrays;
public class question_5 {
    static void main(String[] args) {
        int arr[]={3,2,5,2,7,9,4,2,2};
        int target=2;
        int count=0;
        for(int i:arr){
            if(i==target){
                count++;
            }
        }
        System.out.println("The Occurrence of 2 is:"+ count);
    }
    }
