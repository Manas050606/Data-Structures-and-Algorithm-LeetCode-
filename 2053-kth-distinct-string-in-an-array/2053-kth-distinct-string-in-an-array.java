class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> distinct = new HashMap<>();
        
        for (String s : arr) {
            distinct.put(s, distinct.getOrDefault(s, 0) + 1);
        }
        
        int count = 0;
        for (String s : arr) {
            if (distinct.get(s) == 1) {
                count++;
                if (count == k) {
                    return s;
                }
            }
        }
        
        return "";
    }
}
