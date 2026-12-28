
class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;

        int diff[] = new int[n + 1];

        // Mark illumination ranges using difference array
        for (int i = 0; i < n; i++) {

            if (lights[i] > 0) {

                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int ans = 0;
        int cover = 0;

        // Greedily cover dark positions
        int i = 0;

        while (i < n) {

            cover += diff[i];

            if (cover > 0) {
                i++;
            } else {

                // Place additional bulb as far right as possible
                int pos = Math.min(n - 1, i + 1);

                ans++;

                // New bulb covers [pos-1, pos+1]
                int right = Math.min(n - 1, pos + 1);

                diff[i]++;
                diff[right + 1]--;

                cover++;
                i++;
            }
        }
        return ans;
    }
}
