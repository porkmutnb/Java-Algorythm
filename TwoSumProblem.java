import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSumProblem {
    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        System.out.println("Array: " + Arrays.toString(nums) + ", Target: " + target);
        int[] result1 = twoSum(nums, target);
        System.out.println("Indices (using simple loop): " + result1[0] + ", " + result1[1] + " (values: " + nums[result1[0]] + ", " + nums[result1[1]] + ")");
        int[] result2 = twoSumUsingHashMap(nums, target);
        System.out.println("Indices (using HashMap): " + result2[0] + ", " + result2[1] + " (values: " + nums[result2[0]] + ", " + nums[result2[1]] + ")");
        int[] result3 = twoSumUsingStream(nums, target);
        System.out.println("Indices (using Stream): " + result3[0] + ", " + result3[1] + " (values: " + nums[result3[0]] + ", " + nums[result3[1]] + ")");
        int[] result4 = twoSumUsingSorting(nums, target);
        System.out.println("Indices (using Sorting): " + result4[0] + ", " + result4[1] + " (values: " + nums[result4[0]] + ", " + nums[result4[1]] + ")");
    }

    private static int[] twoSum(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[0]; // Return empty array if no solution is found
    }

    private static int[] twoSumUsingHashMap(int[] nums, int target) {
        Map<Integer, Integer> numToIndex = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (numToIndex.containsKey(complement)) {
                return new int[]{numToIndex.get(complement), i};
            }
            numToIndex.put(nums[i], i);
        }
        return new int[0]; // Return empty array if no solution is found
    }

    private static int[] twoSumUsingStream(int[] nums, int target) {
        Map<Integer, Integer> numToIndex = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (numToIndex.containsKey(complement)) {
                return new int[]{numToIndex.get(complement), i};
            }
            numToIndex.put(nums[i], i);
        }
        return new int[0]; // Return empty array if no solution is found
    }

    private static int[] twoSumUsingSorting(int[] nums, int target) {
        int[] sortedNums = nums.clone();
        java.util.Arrays.sort(sortedNums);
        int left = 0, right = sortedNums.length - 1;
        while (left < right) {
            int sum = sortedNums[left] + sortedNums[right];
            if (sum == target) {
                return new int[]{left, right}; // Note: This returns indices in the sorted array, not the original
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return new int[0]; // Return empty array if no solution is found
    }
    
}
