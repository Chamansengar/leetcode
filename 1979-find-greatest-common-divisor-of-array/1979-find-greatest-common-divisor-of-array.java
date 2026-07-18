class Solution {
    public static int getGCD(int a, int b) {
    if (b == 0) {
        return Math.abs(a); 
    }
    return getGCD(b, a % b);
}

    public int findGCD(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        int res = getGCD(nums[0],nums[n-1]);
        return res;
        
    }

}