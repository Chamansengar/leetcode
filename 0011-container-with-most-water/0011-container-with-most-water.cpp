class Solution {
public:
    int maxArea(vector<int>& height) {
        int start = 0;
        int end = height.size()-1;

        int maxcap = 0;

        while(start<end){
            int heights = min(height[start],height[end]);
            int width = end - start;
            
            int currcap = heights*width;

            maxcap = max(currcap,maxcap);

            if(height[start]<height[end]){
                start++;
            }
            else{
                end--;
            }
 
        }
        return maxcap;
        
    }
};