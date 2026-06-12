package TP.Array;

public class question_24 {
        public static void main(String[] args) {
            int arr[] = {1, 2, 3, 4, 5};
            int k = 2;

            int n = arr.length;
            k = k % n;

            int temp[] = new int[k];

            // store last k elements
            for (int i = 0; i < k; i++) {
                temp[i] = arr[n - k + i];
            }

            // shift elements to right
            for (int i = n - k - 1; i >= 0; i--) {
                arr[i + k] = arr[i];
            }

            // put temp at beginning
            for (int i = 0; i < k; i++) {
                arr[i] = temp[i];
            }

            // print result
            for (int i = 0; i < n; i++) {
                System.out.print(arr[i] + " ");
            }
        }
    }

