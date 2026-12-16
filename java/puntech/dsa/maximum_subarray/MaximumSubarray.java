/**
 * Maximum Subarray (LeetCode 53) - Kadane's algorithm.
 *
 * Find the contiguous subarray with the largest sum.
 *
 * At each number, decide: extend the running sum, or start fresh here.
 *   current = max(num, current + num)
 *   best    = max(best, current)
 * Start both at nums[0] so an all-negative array returns its largest element.
 *
 * Time:  O(n), one pass.
 * Space: O(1).
 */
public class MaximumSubarray {

    public static int maxSubArray(int[] nums) {
        int current = nums[0];
        int best = nums[0];

        for (int i = 1; i < nums.length; i++) {
            current = Math.max(nums[i], current + nums[i]);
            best = Math.max(best, current);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4})); // 6
        System.out.println(maxSubArray(new int[]{1}));                            // 1
        System.out.println(maxSubArray(new int[]{5, 4, -1, 7, 8}));               // 23
        System.out.println(maxSubArray(new int[]{-3, -1, -2}));                   // -1
    }
}
