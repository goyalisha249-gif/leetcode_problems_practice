
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        // Step 1: Store each number and its index
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        // Step 2: Perform all operations
        for (int i = 0; i < operations.length; i++) {

            int oldValue = operations[i][0];
            int newValue = operations[i][1];

            // Find the index of oldValue
            int index = map.get(oldValue);

            // Replace oldValue with newValue
            nums[index] = newValue;

            // Update the HashMap
            map.remove(oldValue);
            map.put(newValue, index);
        }

        // Step 3: Return the updated array
        return nums;
    }
}
