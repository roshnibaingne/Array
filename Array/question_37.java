package TP.Array;

public class question_37 {
    public static int findMajority(int arr[], int n) {
        int candidate = arr[0];
        int count = 1;


        for (int i = 1; i < n; i++) {
            if (arr[i] == candidate) {
                count++;
            } else {
                count--;
            }

            if (count == 0) {
                candidate = arr[i];
                count = 1;
            }
        }

        count = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] == candidate) {
                count++;
            }
        }

        if (count > n / 2)
            return candidate;
        else
            return -1; // no majority element
    }

    public static void main(String[] args) {
        int arr[] = {2, 2, 1, 2, 3, 2, 2};
        int n = arr.length;

        int result = findMajority(arr, n);

        if (result != -1)
            System.out.println("Majority Element: " + result);
        else
            System.out.println("No Majority Element");
    }
}

