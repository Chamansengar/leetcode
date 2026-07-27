class Solution {
    public int maxProduct(int[] nums) {
        Arrays.sort(nums);
        int max=nums[nums.length-1]-1;
        int smax=nums[nums.length-2]-1;
        int maxproduct = max*smax;
        return maxproduct;

        
    }
}