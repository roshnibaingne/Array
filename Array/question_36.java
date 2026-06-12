package TP.Array;

public class question_36 {
        public static void rearrange(int arr[], int n) {

            int j = 0;
            for (int i = 0; i < n; i++) {
                if (arr[i] < 0) {
                    // swap arr[i] and arr[j]
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                    j++;
                }
            }

            int pos = j;
            int neg = 0;

            while (pos < n && neg < pos && arr[neg] < 0) {
                int temp = arr[neg];
                arr[neg] = arr[pos];
                arr[pos] = temp;

                pos++;
                neg += 2;
            }
        }

        public static void main(String[] args) {
            int arr[] = {1, -2, 3, -4, -1, 4};
            int n = arr.length;

            rearrange(arr, n);

            System.out.println("Rearranged Array:");
            for (int i = 0; i < n; i++) {
                System.out.print(arr[i] + " ");
            }
        }
    }

