package TP.Array;

public class question_4 {
    public static void main(String[] args) {
        int arr[] = {5, 3, 9, 2, 8, 1};
        int target = 8;

        boolean found = false;

        for (int i : arr) {
            if (i == target) {
                found = true;
                System.out.println("Found: " + i);
                break;
            }
        }

        if (!found) {
            System.out.println("false");
        }
    }
}
