package y2006;

import java.util.ArrayList;
import java.util.List;

public class combinationSum {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        backtracking(candidates, target, 0, result, path);
        return result;
    }

    private void backtracking(int[] candidates, int target, int index, List<List<Integer>> result, List<Integer> path) {
        if (target == 0) {
            result.add(new ArrayList<>(path));
            return;
        }

        if (target < 0) {
            return;
        }

        if (index < 0 || index >= candidates.length) {
            return;
        }

        for (int i = index; i < candidates.length; i++) {
            path.add(candidates[i]);
            backtracking(candidates, target - candidates[i], i, result, path);
            path.remove(path.size() - 1);
        }
    }

    public static void main(String[] args) {
        combinationSum combinationSum = new combinationSum();
        System.out.println(combinationSum.combinationSum(new int[]{2, 3, 6, 7}, 7));
        System.out.println(combinationSum.combinationSum(new int[]{2, 3, 5}, 8));
        System.out.println(combinationSum.combinationSum(new int[]{2}, 1));
    }
}
