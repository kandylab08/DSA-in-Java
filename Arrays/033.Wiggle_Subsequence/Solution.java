class Solution {
    public int wiggleMaxLength(int[] nums) {
        if(nums.length == 1)
            return 1;
        if(nums.length == 2){
            if(nums[0] == nums[1])
                return 1;
            return 2;
        }
        int wiggleLength = 1;
        int pos = 0;
        int neg = 1;
        int lastDiff = -1;
        for(int i = 1 ; i < nums.length ; i++){
            int diff = nums[i] - nums[i - 1];
            if(diff == 0)
                continue;
            int diffSign = (diff > 0) ? pos : neg;
            if(lastDiff != diffSign){
                wiggleLength++;
                lastDiff = diffSign;
            }
        }
        return wiggleLength;
    }
}