import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> {
            if (a[0] != b[0])
                return Integer.compare(a[0], b[0]);
            return Integer.compare(a[1], b[1]);
        });

        List<int[]> result = new ArrayList<>();

        int start = intervals[0][0];
        int end = intervals[0][1];

        for (int[] i : intervals) {
            if (i[0] > end) {
                result.add(new int[] { start, end });
                start = i[0];
                end = i[1];
            } else {
                end = Math.max(i[1], end);
            }
        }

        result.add(new int[] { start, end });

        return result.toArray(new int[result.size()][2]);
    }
}