class Solution {
    public int differenceOfSum(int[] nums) {
        int elementSum = 0;
        int digitSum = 0;
        
        for (int i = 0; i < nums.length; i++) {
            elementSum += nums[i];
            
            int currentNum = nums[i];
            while (currentNum > 0) {
                digitSum += currentNum % 10;
                currentNum /= 10;
            }
        }
        
        return Math.abs(elementSum - digitSum);
    }
}
