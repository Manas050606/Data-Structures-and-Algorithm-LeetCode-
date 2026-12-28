class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        // Difference array to efficiently mark illuminated ranges in O(n)
        int[] diff = new int[n + 1];
        
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }
        
        // Build visibility status using prefix sum
        boolean[] visible = new boolean[n];
        int activeBulbs = 0;
        for (int i = 0; i < n; i++) {
            activeBulbs += diff[i];
            if (activeBulbs > 0) {
                visible[i] = true;
            }
        }
        
        // Greedily cover remaining dark positions from left to right
        int addedBulbs = 0;
        int i = 0;
        while (i < n) {
            if (!visible[i]) {
                // Place a bulb at i + 1 to cover i, i + 1, and i + 2
                addedBulbs++;
                i += 3; 
            } else {
                i++;
            }
        }
        
        return addedBulbs;
    }
}
