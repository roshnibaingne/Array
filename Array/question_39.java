package TP.Array;

public class question_39 {
    public static boolean exists(int arr[], int n, int key) {
        for (int i = 0; i < n; i++) {
            if (arr[i] == key)
                return true;
        }
        return false;
    }

    public static void union(int arr1[], int arr2[]) {

        for (int i = 0; i < arr1.length; i++) {
            System.out.print(arr1[i] + " ");
        }

        // print elements of arr2 if not present in arr1
        for (int i = 0; i < arr2.length; i++) {
            if (!exists(arr1, arr1.length, arr2[i])) {
                System.out.print(arr2[i] + " ");
            }
        }
    }

    public static void main(String[] args) {
        int arr1[] = {1, 2, 3, 4};
        int arr2[] = {3, 4, 5, 6};

        System.out.print("Union: ");
        union(arr1, arr2);
    }
}
