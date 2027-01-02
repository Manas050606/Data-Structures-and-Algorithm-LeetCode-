class Solution {
    public int secondHighest(String s) {
        String digitsOnly = s.replaceAll("[^0-9]", "");
        char[] ch = digitsOnly.toCharArray();
        int n = ch.length;
        
        if (n < 2) return -1;
        
        Arrays.sort(ch);
        
        for (int i = n - 2; i >= 0; i--) {
            if (ch[i] < ch[n - 1]) {
                return ch[i] - '0';
            }
        }
        
        return -1;
    }
}
