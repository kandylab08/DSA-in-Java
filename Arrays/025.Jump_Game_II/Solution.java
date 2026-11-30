class Solution {
    public int jump(int[] nums) {
        if (nums.length <= 1) return 0;

        int index = 0;
        int permit = nums[0];
        int count = 1;

        while (permit < nums.length - 1) {
            int limit = permit;

            for (int i = index + 1; i <= limit; i++) {
                if (i + nums[i] > permit) {
                    permit = i + nums[i];
                }
            }

            index = limit;
            count++;
        }

        return count;
    }
}