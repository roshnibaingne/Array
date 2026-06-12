package TP.Array;

import java.util.HashSet;

public class question_45 {

    public class LongestDistinctSubarray {
        public static void main(String[] args) {
            int arr[] = {1, 2, 3, 1, 2, 3, 2, 2};
            HashSet<Integer> set = new HashSet<>();
            int left = 0, maxLength = 0;

            for (int right = 0; right < arr.length; right++) {

                while (set.contains(arr[right])) {
                    set.remove(arr[left]);
                    left++;
                }

                set.add(arr[right]);
                maxLength = Math.max(maxLength, right - left + 1);
            }

            System.out.println("Longest length: " + maxLength);
        }
    }
}
