package y2006;

import java.util.ArrayList;
import java.util.List;

public class permute2 {
    public List<List<Integer>> permute(int[] nums) {
        // 结果
        List<List<Integer>> result = new ArrayList<>();
        // 选择
        List<Integer> path = new ArrayList<>();
        // 是否已选择
        boolean[] used = new boolean[nums.length];
        // 回溯
        backtrack(nums, 0, result, path, used);
        return result;
    }

    private void backtrack(int[] nums, int i, List<List<Integer>> result, List<Integer> path, boolean[] used) {
        // 结束，收集结果
        if (i == nums.length) {
            result.add(new ArrayList<>(path));
            return;
        }
        // 遍历选择
        for (int j = 0; j < nums.length; j++) {
            // 已经选择过，忽略
            if (used[j]) {
                continue;
            }
            // 做出选择
            path.add(nums[j]);
            // 标记为已选择
            used[j] = true;
            // 递归到下一个选择
            backtrack(nums, i + 1, result, path, used);
            // 回退到上个状态
            path.remove(path.size() - 1);
            used[j] = false;
        }
    }

    public static void main(String[] args) {
        permute2 permute2 = new permute2();
        System.out.println(permute2.permute(new int[]{1, 2, 3}));
        System.out.println(permute2.permute(new int[]{1, 2, 3, 4}));
        System.out.println(permute2.permute(new int[]{1, 2}));
    }
}
