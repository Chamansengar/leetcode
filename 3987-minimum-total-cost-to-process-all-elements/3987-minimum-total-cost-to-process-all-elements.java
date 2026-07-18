class Solution {
    public int minimumCost(int[] nums, int k) {
        
        
        long sum = 0;
        for (int num : nums) sum += num;
        if (sum <= k) return 0;
        
        long ops = (sum - k + k - 1) / k;
        long MOD = 1_000_000_007;
        
        if (ops % 2 == 0) {
            return (int) (((ops / 2 % MOD) * ((ops + 1) % MOD)) % MOD);
        } else {
            return (int) (((ops % MOD) * (((ops + 1) / 2) % MOD)) % MOD);
        }
    }
}

        
    
