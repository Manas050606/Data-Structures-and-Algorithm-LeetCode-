class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> row = new ArrayList<>();
        row.add(1); // Base case: rowIndex = 0

        for (int i = 1; i <= rowIndex; i++) {
            // Update elements from right to left so previous row values aren't overwritten
            for (int j = i - 1; j >= 1; j--) {
                row.set(j, row.get(j) + row.get(j - 1));
            }
            // Every row ends with 1
            row.add(1);
        }

        return row;
    }
}
