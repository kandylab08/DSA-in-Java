import java.util.ArrayList;
import java.util.List;

class Solution2 {
    public List<Integer> partitionLabels(String s) {
        List<Integer> result = new ArrayList<>();
        int[] lastSeen = new int[26];
        for (int i = 0; i < s.length(); i++)
            lastSeen[s.charAt(i) - 'a'] = i;

        int start = 0;
        int end = lastSeen[s.charAt(0) - 'a'];

        for (int i = 1; i < s.length(); i++) {
            char c = s.charAt(i);
            int lastOccurence = lastSeen[c - 'a'];
            if (i > end) {
                result.add(end - start + 1);
                start = i;
                end = lastOccurence;
            } else
                end = Math.max(end, lastOccurence);
        }
        result.add(end - start + 1);
        return result;
    }
}
