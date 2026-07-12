class Solution {
    public int[] arrayRankTransform(int[] arr) {
        int[] sorted = arr.clone();
        Arrays.sort(sorted);
        
        Map<Integer, Integer> rank = new HashMap<>();
        for (int num : sorted) {
            rank.putIfAbsent(num, rank.size() + 1);
        }
        
        for (int i = 0; i < arr.length; i++) {
            arr[i] = rank.get(arr[i]);
        }
        
        return arr;
    }
}
