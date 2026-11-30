class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int totalGasDiff = 0;
        int currentTank = 0;
        int startIndex = 0;

        for (int i = 0; i < gas.length; i++) {
            int diff = gas[i] - cost[i];
            totalGasDiff += diff;
            currentTank += diff;

            if (currentTank < 0) {
                startIndex = i + 1;
                currentTank = 0;
            }
        }

        return totalGasDiff >= 0 ? startIndex : -1;
    }
}