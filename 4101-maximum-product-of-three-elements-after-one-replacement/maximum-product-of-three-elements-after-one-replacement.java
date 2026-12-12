
class Solution {
    public long maxProduct(int[] nums) {

        long max1 = Long.MIN_VALUE;
        long max2 = Long.MIN_VALUE;

        long min1 = Long.MAX_VALUE;
        long min2 = Long.MAX_VALUE;

        for (int x : nums) {

            if (x > max1) {
                max2 = max1;
                max1 = x;
            } else if (x > max2) {
                max2 = x;
            }

            if (x < min1) {
                min2 = min1;
                min1 = x;
            } else if (x < min2) {
                min2 = x;
            }
        }

        long limit = 100000;

        long ans = Math.max(
            max1 * max2 * limit,
            min1 * min2 * limit
        );

        ans = Math.max(ans, max1 * min1 * -limit);
        ans = Math.max(ans, max2 * min2 * -limit);

        return ans;
    }
}
