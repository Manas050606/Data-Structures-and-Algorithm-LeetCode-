class Solution {
    public void moveZeroes(int[] nums) {
        int writeIndex = 0; // Next slot to place a unique element
        int count=0;

        for (int readIndex = 0; readIndex < nums.length; readIndex++) {
            if (nums[readIndex]!=0) {
                nums[writeIndex] = nums[readIndex];
                writeIndex++;
            } else{
                count++;
            }
        }
        for(int i = 0; i<count; i++){
            nums[writeIndex] = 0;
            writeIndex++;
        }
    }
}