package TP.Array;

public class question_42 {
        public static void main(String[] args) {
            int arr[] = {2, 3, 5, 4, 5, 3, 4};

            int result = 0;

            for (int i = 0; i < arr.length; i++) {
                result ^= arr[i];
            }

            System.out.println("Element appearing once: " + result);
        }
    }

