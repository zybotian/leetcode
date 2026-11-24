package y2006;

import java.util.*;

public class ThreeSum {
    // 0 0 0 0 0 1 1 2
    public List<List<Integer>> threeSum(int[] nums) {
        // sort
        Arrays.sort(nums);

        // result
        Set<List<Integer>> result = new HashSet<>();
        // 三指针
        for (int i = 0; i < nums.length - 2; i++) {
            if (nums[i] > 0) {
                break;
            }

            if (i >= 1 && nums[i] == nums[i - 1]) {
                continue;
            }

            int j = i + 1, k = nums.length - 1;

            while (j < k) {
                int sum = nums[i] + nums[j] + nums[k];
                if (sum == 0) {
                    result.add(Arrays.asList(nums[i], nums[j], nums[k]));
                    while (j < nums.length - 3 && nums[j] == nums[j + 1]) {
                        j++;
                    }
                    while (k >= 1 && nums[k] == nums[k - 1]) {
                        k--;
                    }
                    j++;
                    k--;
                } else if (sum < 0) {
                    j++;
                } else {
                    k--;
                }
            }
        }
        return new ArrayList<>(result);
    }

    public static void main(String[] args) {
        ThreeSum threeSum = new ThreeSum();
        System.out.println(threeSum.threeSum(new int[]{1, 2, 0, 1, 0, 0, 0, 0}));
        System.out.println(threeSum.threeSum(new int[]{-1, 0, 1, 2, -1, -4}));
        System.out.println(threeSum.threeSum(new int[]{-1, 0, 1, 2, -1, -4, 4}));
        System.out.println(threeSum.threeSum(new int[]{-1, 0, 1, 2, -1, -4, 2}));
        System.out.println(threeSum.threeSum(new int[]{-1, 0, 1, 2, -1, -4, 2, 2}));
        System.out.println(threeSum.threeSum(new int[]{0, 0, 0, 0}));
    }
}
