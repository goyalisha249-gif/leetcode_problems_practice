
class Solution {
    public int flipLights(int n, int presses) {

        // Store all different bulb configurations
        java.util.Set<Integer> set = new java.util.HashSet<>();

        // Try all 16 combinations of 4 buttons
        for (int mask = 0; mask < 16; mask++) {

            // Count how many buttons are pressed
            int count = Integer.bitCount(mask);

            // Number of presses must be possible
            if (count > presses) {
                continue;
            }

            // Extra presses can be made in pairs
            if ((presses - count) % 2 != 0) {
                continue;
            }

            int state = 0;

            // Check first 6 bulbs (enough to identify all patterns)
            for (int i = 0; i < Math.min(n, 6); i++) {

                // Initially all bulbs are ON
                int bulb = 1;

                // Button 1: Flip all bulbs
                if ((mask & 1) != 0) {
                    bulb ^= 1;
                }

                // Button 2: Flip even bulbs
                if ((mask & 2) != 0 && (i + 1) % 2 == 0) {
                    bulb ^= 1;
                }

                // Button 3: Flip odd bulbs
                if ((mask & 4) != 0 && (i + 1) % 2 == 1) {
                    bulb ^= 1;
                }

                // Button 4: Flip bulbs at positions 1, 4, 7...
                if ((mask & 8) != 0 && (i + 1) % 3 == 1) {
                    bulb ^= 1;
                }

                // Store bulb status in an integer
                state = (state << 1) | bulb;
            }

            set.add(state);
        }

        return set.size();
    }
}
