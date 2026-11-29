package y2006;

import java.util.ArrayList;
import java.util.List;

public class partitionStr {

    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();
        List<String> path = new ArrayList<>();
        int len = s.length();
        boolean[][] dp = new boolean[len][len];
        for (int i = len - 1; i >= 0; i--) {
            for (int j = i; j < len; j++) {
                dp[i][j] = s.charAt(i) == s.charAt(j) && (j - i <= 2 || dp[i + 1][j - 1]);
            }
        }
        backtrack(s, 0, result, path, dp);
        return result;
    }

    private void backtrack(String s, int i, List<List<String>> result, List<String> path, boolean[][] dp) {
        if (i == s.length()) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int j = i; j < s.length(); j++) {
            if (dp[i][j]) {
                path.add(s.substring(i, j + 1));
                backtrack(s, j + 1, result, path, dp);
                path.remove(path.size() - 1);
            }
        }
    }

    public List<List<String>> partition2(String s) {
        List<List<String>> result = new ArrayList<>();
        List<String> path = new ArrayList<>();
        backtrack2(s, 0, result, path);
        return result;
    }

    private void backtrack2(String s, int index, List<List<String>> result, List<String> path) {
        if (index == s.length()) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int i = index; i < s.length(); i++) {
            if (isPalindrome(s, index, i)) {
                path.add(s.substring(index, i + 1));
                backtrack2(s, i + 1, result, path);
                path.remove(path.size() - 1);
            }
        }
    }

    private boolean isPalindrome(String s, int start, int end) {
        while (start < end) {
            if (s.charAt(start) != s.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }

    public static void main(String[] args) {
        partitionStr partitionStr = new partitionStr();
        System.out.println(partitionStr.partition("a"));
        System.out.println(partitionStr.partition("aab"));
        System.out.println(partitionStr.partition("abcba"));
        System.out.println(partitionStr.partition("abcdaabbdcba"));
    }
}
