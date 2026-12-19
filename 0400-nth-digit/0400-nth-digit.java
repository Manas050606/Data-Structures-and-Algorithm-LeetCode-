class Solution {
    public int findNthDigit(int n) {
        int len = 1;
        long count = 9;
        int start = 1;

        // 1. Narrow down to the tier with the right digit length
        while (n > len * count) {
            n -= len * count;
            len++;
            count *= 10;
            start *= 10;
        }

        // 2. Identify the exact number containing the nth digit
        start += (n - 1) / len;

        // 3. Extract the specific digit from that number
        String numStr = Integer.toString(start);
        return numStr.charAt((n - 1) % len) - '0';
    }
}