package TP.Array;

public class question_41 {
        public static void main(String[] args) {
            int arr[] = {1, 2, 3, 4, 2};
            int n = 4;

            int xor1 = 0, xor2 = 0;

            for (int i = 1; i <= n; i++) {
                xor1 ^= i;
            }

            for (int i = 0; i < arr.length; i++) {
                xor2 ^= arr[i];
            }

            int duplicate = xor1 ^ xor2;
            System.out.println("Duplicate number is: " + duplicate);
        }
    }

