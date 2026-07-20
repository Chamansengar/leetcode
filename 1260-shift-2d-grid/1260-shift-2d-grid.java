import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<Integer>> shiftGrid(int[][] grid, int k) {
        int r = grid.length;
        int c = grid[0].length;
        int total = r * c;
        k %= total; 
        
        Integer[][] tempArray = new Integer[r][c];
        
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                int flatIndex = (i * c + j + k) % total;
                int newRow = flatIndex / c;
                int newCol = flatIndex % c;
                tempArray[newRow][newCol] = grid[i][j];
            }
        } 
        List<List<Integer>> result = new ArrayList<>();
        for (Integer[] row : tempArray) {
            result.add(Arrays.asList(row));
        }
        return result;
    }
}
