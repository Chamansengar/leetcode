class Solution {
public:
    void rotate(vector<vector<int>>& matrix) {
        int r = matrix.size(); 
        int c = matrix[0].size(); 
        int rmatrix[c][r]; 
        for (int i = 0; i < r; i++) { 
            for (int j = 0; j < c; j++) { 
                rmatrix[j][r - 1 - i] = matrix[i][j]; 
            } 
        } 
        
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                matrix[i][j] = rmatrix[i][j];
            }
        }
    }
};