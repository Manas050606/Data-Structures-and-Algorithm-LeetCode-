class Solution {
    public int firstUniqChar(String s) {
        HashMap<Character, Integer> map1 = new HashMap<>();
        for(char ch : s.toCharArray()){
            if(map1.containsKey(ch)){
                map1.put(ch, map1.get(ch)+1);
            }else{
                map1.put(ch,1);
            }
        }
        for (int i = 0; i < s.length(); i++) {
            if (map1.get(s.charAt(i)) == 1) {
                return i;
            }
        }
        return -1;
    }
}