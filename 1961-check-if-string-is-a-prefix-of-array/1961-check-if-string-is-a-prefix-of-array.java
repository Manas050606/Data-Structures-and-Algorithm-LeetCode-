class Solution {
    public boolean isPrefixString(String s, String[] words) {
     StringBuilder sb = new StringBuilder();
        
        for (String word : words) {
            sb.append(word);
            
            // Check if the concatenated string matches s
            if (sb.length() == s.length()) {
                return sb.toString().equals(s);
            }
            
            // Stop early if the built string is already longer than s
            if (sb.length() > s.length()) {
                return false;
            }
        }
        
        return false;   
    }
}