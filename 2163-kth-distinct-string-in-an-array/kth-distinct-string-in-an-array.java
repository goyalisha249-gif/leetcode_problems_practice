
import java.util.*;

class Solution {
    public String kthDistinct(String[] arr, int k) {

        HashMap<String, Integer> map = new HashMap<>();

        // Step 1: Count frequency of each string
        for (int i = 0; i < arr.length; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        // Step 2: Find the kth distinct string
        for (int i = 0; i < arr.length; i++) {

            if (map.get(arr[i]) == 1) {
                k--;

                if (k == 0) {
                    return arr[i];
                }
            }
        }

        // Step 3: If kth distinct string does not exist
        return "";
    }
}
