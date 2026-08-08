class Solution {
public:
    int numberOfEmployeesWhoMetTarget(vector<int>& hours, int target) {
        int meet = 0;
        for(int i=0;i<hours.size() ;i++){
            if(hours[i]>=target){
                meet++;
            }
        }
        return meet;
        
    }
};