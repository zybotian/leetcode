package y2006;

import java.util.ArrayList;
import java.util.List;

public class generateParenthesis {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        StringBuilder path = new StringBuilder();
        backtrack(result, path, n, 0, 0);
        return result;
    }

    private void backtrack(List<String> result, StringBuilder path, int n, int left, int right) {
        if (left == n && right == n) {
            result.add(path.toString());
            return;
        }
        if (left < n) {
            path.append("(");
            backtrack(result, path, n, left + 1, right);
            path.deleteCharAt(path.length() - 1);
        }
        if (right < left) {
            path.append(")");
            backtrack(result, path, n, left, right + 1);
            path.deleteCharAt(path.length() - 1);
        }
    }

    public static void main(String[] args) {
        generateParenthesis generateParenthesis = new generateParenthesis();
        for (int i = 1; i <= 8; i++) {
            System.out.println(generateParenthesis.generateParenthesis(i));
        }
    }
}
