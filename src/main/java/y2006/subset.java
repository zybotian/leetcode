package y2006;

import java.util.ArrayList;
import java.util.List;

public class subset {
    public static void main(String[] args) {
        subset subset = new subset();
        System.out.println(subset.subsets(new int[]{1, 2}));
        System.out.println(subset.subsets(new int[]{1, 2, 3}));
        System.out.println(subset.subsets(new int[]{1, 2, 3, 4}));
    }

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        backtrack(nums, 0, result, path);
        return result;
    }

    private void backtrack(int[] nums, int start, List<List<Integer>> result, List<Integer> path) {
        result.add(new ArrayList<>(path));
        // 选择
        for (int j = start; j < nums.length; j++) {
            path.add(nums[j]);
            backtrack(nums, j + 1, result, path);
            path.remove(path.size() - 1);
        }
    }

}
