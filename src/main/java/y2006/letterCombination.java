package y2006;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class letterCombination {
    public List<String> letterCombinations(String digits) {
        Map<Character, char[]> digitMap = initMap();
        List<String> result = new ArrayList<>();
        StringBuilder path = new StringBuilder();
        backtrack(digitMap, digits, 0, result, path);
        return result;
    }

    private void backtrack(Map<Character, char[]> digitMap, String digits, int i, List<String> result, StringBuilder path) {
        if (i == digits.length()) {
            result.add(path.toString());
            return;
        }
        char[] chars = digitMap.get(digits.charAt(i));
        for (int k = 0; k < chars.length; k++) {
            path.append(chars[k]);
            backtrack(digitMap, digits, i + 1, result, path);
            path.deleteCharAt(path.length() - 1);
        }
    }

    private Map<Character, char[]> initMap() {
        Map<Character, char[]> map = new HashMap<>();
        map.put('2', new char[]{'a', 'b', 'c'});
        map.put('3', new char[]{'d', 'e', 'f'});
        map.put('4', new char[]{'g', 'h', 'i'});
        map.put('5', new char[]{'j', 'k', 'l'});
        map.put('6', new char[]{'m', 'n', 'o'});
        map.put('7', new char[]{'p', 'q', 'r', 's'});
        map.put('8', new char[]{'t', 'u', 'v'});
        map.put('9', new char[]{'w', 'x', 'y', 'z'});
        return map;
    }

    public static void main(String[] args) {
        letterCombination letterCombination = new letterCombination();
        System.out.println(letterCombination.letterCombinations("2"));
        System.out.println(letterCombination.letterCombinations("23"));
    }

}
