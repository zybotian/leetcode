package y2006;

import java.util.ArrayList;
import java.util.List;

public class combinationSum2 {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        backtrack(candidates, 0, target, result, path);
        return result;
    }

    private void backtrack(int[] candidates, int i, int target, List<List<Integer>> result, List<Integer> path) {
        if (target == 0) {
            result.add(new ArrayList<>(path));
            return;
        }
        if (i == candidates.length || target < 0) {
            return;
        }
        // 选择candidates[i]
        path.add(candidates[i]);
        backtrack(candidates, i, target - candidates[i], result, path);
        path.remove(path.size() - 1);
        // 不选择candidates[i]
        backtrack(candidates, i + 1, target, result, path);
    }

    public static void main(String[] args) {
        combinationSum2 combinationSum2 = new combinationSum2();
        System.out.println(combinationSum2.combinationSum(new int[]{2, 3}, 4));
        System.out.println(combinationSum2.combinationSum(new int[]{2, 3, 6, 7}, 7));
        System.out.println(combinationSum2.combinationSum(new int[]{2, 3, 5}, 8));
    }

}
