class Solution {
public:
    int searchInsert(vector<int>& nums, int target) {
        int position = 0;
        int i = 0;
        while(i<nums.size()){
            if(nums[i]<target){
                position++;
                i++;
            }
            else{
                return position;
            }
        }
        return position;

    }
};