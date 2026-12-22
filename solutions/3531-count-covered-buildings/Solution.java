import java.util.*;

public class Solution {
    public int countCoveredBuildings(int n, int[][] buildings) {
        Map<Integer, List<Integer>> rows = new HashMap<>();
        Map<Integer, List<Integer>> cols = new HashMap<>();
        for (int[] b : buildings) {
            int x = b[0];
            int y = b[1];
            rows.computeIfAbsent(x, k -> new ArrayList<>()).add(y);
            cols.computeIfAbsent(y, k -> new ArrayList<>()).add(x);
        }
        Map<Integer, int[]> rowArr = new HashMap<>();
        for (Map.Entry<Integer, List<Integer>> e : rows.entrySet()) {
            List<Integer> list = e.getValue();
            Collections.sort(list);
            int[] arr = new int[list.size()];
            for (int i = 0; i < list.size(); i++) arr[i] = list.get(i);
            rowArr.put(e.getKey(), arr);
        }
        Map<Integer, int[]> colArr = new HashMap<>();
        for (Map.Entry<Integer, List<Integer>> e : cols.entrySet()) {
            List<Integer> list = e.getValue();
            Collections.sort(list);
            int[] arr = new int[list.size()];
            for (int i = 0; i < list.size(); i++) arr[i] = list.get(i);
            colArr.put(e.getKey(), arr);
        }
        int count = 0;
        for (int[] b : buildings) {
            int x = b[0];
            int y = b[1];
            int[] row = rowArr.get(x);
            int posRow = Arrays.binarySearch(row, y);
            boolean left = posRow > 0;
            boolean right = posRow < row.length - 1;
            int[] col = colArr.get(y);
            int posCol = Arrays.binarySearch(col, x);
            boolean above = posCol > 0;
            boolean below = posCol < col.length - 1;
            if (left && right && above && below) {
                count++;
            }
        }
        return count;
    }
}
