class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;
        int[] diff = new int[n + 1];

        // Step 1: Difference array
        for (int i = 0; i < n; i++) {

            if (lights[i] > 0) {

                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Step 2: Find visible positions
        boolean[] visible = new boolean[n];
        int active = 0;

        for (int i = 0; i < n; i++) {

            active += diff[i];
            visible[i] = active > 0;
        }

        // Step 3: Add minimum bulbs
        int count = 0;
        int i = 0;

        while (i < n) {

            if (visible[i]) {
                i++;
            } else {
                count++;
                i += 3;
            }
        }

        return count;
    }
}