package TP.Array;

import java.util.HashMap;

public class question_44 {

        public static void main(String[] args) {
            int arr[] = {1, 2, 3};
            int k = 3;

            HashMap<Integer, Integer> map = new HashMap<>();
            map.put(0, 1); // important

            int prefixSum = 0;
            int count = 0;

            for (int i = 0; i < arr.length; i++) {
                prefixSum += arr[i];

                if (map.containsKey(prefixSum - k)) {
                    count += map.get(prefixSum - k);
                }

                map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
            }

            System.out.println("Count of subarrays: " + count);
        }
    }

