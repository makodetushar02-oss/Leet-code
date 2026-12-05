class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);
            if (stack.length() > 0) {
                char top = stack.charAt(stack.length() - 1);
                if (isConsecutive(top, curr)) {
                    stack.deleteCharAt(stack.length() - 1);
                    continue;
                }
            }
            stack.append(curr);
        }

        return stack.toString();
    }

    private boolean isConsecutive(char a, char b) {
        int diff = Math.abs(a - b);
        return diff == 1 || diff == 25;
    }
}