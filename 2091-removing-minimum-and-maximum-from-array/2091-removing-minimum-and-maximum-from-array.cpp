#include <vector>
#include <algorithm>

class Solution {
public:
    int minimumDeletions(std::vector<int>& nums) {
        int n = nums.size();
        
        auto min_it = std::min_element(nums.begin(), nums.end());
        auto max_it = std::max_element(nums.begin(), nums.end());
        
        int min_idx = std::distance(nums.begin(), min_it);
        int max_idx = std::distance(nums.begin(), max_it);
        
        int left = std::min(min_idx, max_idx);
        int right = std::max(min_idx, max_idx);
        
        int op1 = right + 1;
        int op2 = n - left;
        int op3 = (left + 1) + (n - right);
        
        return std::min({op1, op2, op3});
    }
};
