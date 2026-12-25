package Hard.Arrays;

public class trapRainWater {
     public int trap(int[] height) {
        int n = height.length;
        int leftmax[] = new int[n];
        int rightmax[] = new int[n];
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            if (height[i] > max) {
                max = height[i];

            }
            leftmax[i] = max;
        }

        int max2 = Integer.MIN_VALUE;
        for (int i = n - 1; i >= 0; i--) {
            if (height[i] > max2) {
                max2 = height[i];
            }
            rightmax[i] = max2;
        }
        int waterlevel = 0;
        int finalsol = 0;
        for (int i = 0; i < n; i++) {
            waterlevel = Math.min(leftmax[i], rightmax[i]);
            finalsol += (waterlevel - height[i]);

        }
        return finalsol;             
    }
}
