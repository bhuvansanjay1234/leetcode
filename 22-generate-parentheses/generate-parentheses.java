import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        backtrack(result, new StringBuilder(), 0, 0, n);
        return result;
    }

    private void backtrack(List<String> result, StringBuilder current, int openCount, int closeCount, int maxPairs) {
        // Base case: we've used all n opening and n closing parentheses
        if (current.length() == maxPairs * 2) {
            result.add(current.toString());
            return;
        }

        // 1. Add an opening parenthesis if we still have some left
        if (openCount < maxPairs) {
            current.append('(');
            backtrack(result, current, openCount + 1, closeCount, maxPairs);
            current.deleteCharAt(current.length() - 1); // Undo choice
        }

        // 2. Add a closing parenthesis only if there is an unmatched opening one
        if (closeCount < openCount) {
            current.append(')');
            backtrack(result, current, openCount, closeCount + 1, maxPairs);
            current.deleteCharAt(current.length() - 1); // Undo choice
        }
    }
}
