# Day 65 - Gas Station (LeetCode 134)

## Problem
There are `n` gas stations arranged in a circular route. Each station provides a certain amount of gas, and travelling to the next station requires a certain amount of gas.

Find the starting gas station index from which we can complete the entire circuit. Return `-1` if completing the circuit is impossible.

## Approach: Greedy

1. Calculate the gas difference at every station using `gas[i] - cost[i]`.
2. Maintain `totalGasDiff` to determine whether completing the entire circuit is possible.
3. Maintain `currentTank` to track the available gas from the current starting station.
4. If `currentTank` becomes negative, the current starting station and all stations visited since that starting point can be eliminated as potential starting positions.
5. Reset `currentTank` to `0` and choose the next station as the new starting candidate.
6. Finally, return `startIndex` if `totalGasDiff >= 0`; otherwise, return `-1`.

## Complexity Analysis

- **Time Complexity:** O(n) - We traverse the array exactly once.
- **Space Complexity:** O(1) - Only a constant number of variables are used.

## Key Learnings

- Greedy candidate elimination.
- Difference arrays and running sums.
- Understanding why a failed starting point eliminates all intermediate candidates.
- Using total sum to determine feasibility and running sum to identify the starting position.

## Pattern
**Greedy + Running Sum**

## Reflection
Initially, I tried selecting the station with the maximum individual gas difference. However, that doesn't guarantee a valid starting point.

I learned that whenever the running gas balance becomes negative, all stations between the previous starting point and the current station can be eliminated as possible starting positions.

This allowed me to find the valid candidate in a single traversal instead of checking every possible starting station.