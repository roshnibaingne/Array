package TP.Array;

public class question_26 {
            public static void main(String[] args) {
                int arr[] = {7, 2, 5, 1, 9, 3};

                int first = Integer.MIN_VALUE;
                int second = Integer.MIN_VALUE;
                int third = Integer.MIN_VALUE;

                for (int i = 0; i < arr.length; i++) {
                    if (arr[i] > first) {
                        third = second;
                        second = first;
                        first = arr[i];
                    } else if (arr[i] > second) {
                        third = second;
                        second = arr[i];
                    } else if (arr[i] > third) {
                        third = arr[i];
                    }
                }

                System.out.println(first + " " + second + " " + third);
            }
        }

