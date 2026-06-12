package TP.Array;

public class union {

    static void main(String[] args) {
        int arr1[] = {1, 3, 4, 5, 7};
        int arr2[] = {2, 3, 5, 10};
        int i = 0;
        int j = 0;
        while (i < arr1.length && j < arr2.length) {
            if(arr1[i]<arr2[j]){
                System.out.println(arr1[i]+" ");
                i++;
            }else if(arr1[i]>arr2[j]){
                System.out.println(arr2[j]+" ");
                j++;
            }else{
                System.out.println(arr1[i]+" ");
                i++;
                j++;
            }
        }
        while(j<arr2.length){
            System.out.println(arr2[j]+" ");
            j++;
        }
    }
}
