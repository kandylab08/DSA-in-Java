# Day 73 - Wiggle Subsequence

**Problem:** LeetCode 376 - Wiggle Subsequence

**Difficulty:** Medium

**Topic:** Greedy

## Problem Description
Given an integer array `nums`, find the length of the longest wiggle subsequence. A wiggle subsequence has differences between successive elements that strictly alternate between positive and negative.

## Approach: Greedy

1. Initialize the wiggle length to 1, since every non-empty array has at least one element in a subsequence.
2. Traverse the array and calculate the difference between consecutive elements.
3. Ignore zero differences because equal elements do not contribute to a wiggle.
4. Track the direction of the previous non-zero difference using `lastDiff`.
5. Whenever the direction changes from positive to negative or negative to positive, increment the wiggle length and update `lastDiff`.
6. Return the final wiggle length.

**Key Greedy Insight:**

When consecutive differences have the same direction, we can skip the intermediate elements and retain the latest peak or valley. Only direction changes contribute to the maximum wiggle subsequence length.

## Complexity Analysis

- **Time Complexity:** O(n) - Traverse the array once.
- **Space Complexity:** O(1) - Use only a constant number of extra variables.

## Concepts Learned

- Greedy Algorithm
- Sign of consecutive differences
- Peak and valley identification
- Optimal subsequence selection
- Constant-space optimization

## Key Takeaway

Sometimes, constructing a subsequence explicitly is unnecessary. By observing the direction of consecutive changes, we can determine the maximum wiggle length in a single traversal.

**Day 73 completed!** 🚀