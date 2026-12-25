class Solution {
    public boolean checkValidString(String s) {
        int low = 0;  // Minimum possible open '('
        int high = 0; // Maximum possible open '('

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c == '(') {
                low++;
                high++;
            } else if (c == ')') {
                low--;
                high--;
            } else { // c == '*'
                low--;  // Treat '*' as ')'
                high++; // Treat '*' as '('
            }

            // Too many ')' encountered; impossible to balance
            if (high < 0) {
                return false;
            }

            // Clamp low at 0 since we can treat '*' as empty string ""
            if (low < 0) {
                low = 0;
            }
        }

        // Valid if all open parentheses can be closed
        return low == 0;
    }
}
