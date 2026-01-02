package problems;
import java.util.*;

class Threesum {
    public List<List<Integer>> threeSum(int[] nums) {

        List<List<Integer>> lis = new ArrayList<>();
        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 2; i++) {

            // Skip duplicate fixed elements
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            int j = i + 1;               // left pointer
            int k = nums.length - 1;     // right pointer

            while (j < k) {
                int sum = nums[i] + nums[j] + nums[k];

                if (sum > 0) {
                    k--;
                }
                else if (sum < 0) {
                    j++;
                }
                else {
                    lis.add(Arrays.asList(nums[i], nums[j], nums[k]));

                    j++;
                    k--;

                    // Skip duplicates
                    while (j < k && nums[j] == nums[j - 1]) j++;
                    while (k > j && nums[k] == nums[k + 1]) k--;
                }
            }
        }
        return lis;
    }
}
// Input: nums = [-1,0,1,2,-1,-4]
// Output: [[-1,-1,2],[-1,0,1]]
// Explanation:
// After sorting the array becomes [-4,-1,-1,0,1,2] 
// For i=0, nums[i]=-4, we look for pairs that sum to 4, no such pairs exist.
// For i=1, nums[i]=-1, we look for pairs that sum to 1. The pairs (-1,2) and (0,1) work.