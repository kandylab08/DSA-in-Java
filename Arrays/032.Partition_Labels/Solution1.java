import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

class Solution1 {
    public List<Integer> partitionLabels(String s) {
        List<Integer> result = new ArrayList<>();
        Map<Character, int[]> position = new LinkedHashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (position.containsKey(c)) {
                position.get(c)[1] = i;
            } else {
                position.put(c, new int[] { i, i });
            }
        }
        int start = 0;
        int end = position.get(s.charAt(0))[1];
        for (int[] interval : position.values()) {
            if (interval[0] <= end) {
                end = Math.max(end, interval[1]);
            } else {
                result.add(end - start + 1);
                start = interval[0];
                end = interval[1];
            }
        }
        result.add(end - start + 1);
        return result;
    }
}