package y2006;

import java.util.ArrayList;
import java.util.List;

public class Permute {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        boolean[] visited = new boolean[nums.length];
        backtracking(nums, 0, result, path, visited);
        return result;
    }

    private void backtracking(int[] nums, int i, List<List<Integer>> result, List<Integer> path, boolean[] visited) {
        if (i == nums.length) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int j = 0; j < nums.length; j++) {
            if (visited[j]) {
                continue;
            }

            path.add(nums[j]);
            visited[j] = true;

            backtracking(nums, i + 1, result, path, visited);

            path.remove(path.size() - 1);
            visited[j] = false;
        }
    }

    public static void main(String[] args) {
        Permute permute = new Permute();
        System.out.println(permute.permute(new int[]{1, 2, 3}));
    }
}
