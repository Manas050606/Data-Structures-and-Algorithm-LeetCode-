class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer, Integer> map = new HashMap<>();
        List<Integer> result = new ArrayList<>();
        // 1. Count frequencies
        for (int i : bulbs) {
            map.put(i, map.getOrDefault(i, 0) + 1);
        }
        for (int i: map.keySet()) {
            if (map.get(i)%2 == 1) {
                result.add(i);
            }
        }
        Collections.sort(result);
        return result;
    }
}