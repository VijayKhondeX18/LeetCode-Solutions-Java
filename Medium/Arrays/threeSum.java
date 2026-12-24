package Medium.Arrays;
import java.util.*;

public class threeSum {
      public List<List<Integer>> threeSumSol(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums); // Step 1: sort array

        for (int i = 0; i < nums.length - 2; i++) {
            // Skip duplicate 'i'
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            int left = i + 1, right = nums.length - 1;
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];

                if (sum == 0) {
                    res.add(Arrays.asList(nums[i], nums[left], nums[right]));

                    // Skip duplicate 'left'
                    while (left < right && nums[left] == nums[left + 1]) left++;
                    // Skip duplicate 'right'
                    while (left < right && nums[right] == nums[right - 1]) right--;

                    left++;
                    right--;
                } else if (sum < 0) {
                    left++; // need bigger sum
                } else {
                    right--; // need smaller sum
                }
            }
        }
        return res;
    }
}
