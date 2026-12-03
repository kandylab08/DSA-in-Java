# Day 68 – Merge Intervals

**LeetCode:** [56. Merge Intervals](https://leetcode.com/problems/merge-intervals/)  
**Difficulty:** Medium  
**Topic:** Arrays, Sorting, Greedy

## Problem
Given an array of intervals, merge all overlapping intervals and return an array of non-overlapping intervals that cover all the intervals in the input.

## Approach

1. Sort the intervals based on their starting points in ascending order.
2. If two intervals have the same starting point, sort them by their ending points.
3. Initialize `start` and `end` using the first interval.
4. Traverse the sorted intervals:
   - If the next interval starts after the current ending point (`i[0] > end`), the intervals do not overlap. Add the current interval to the result and initialize a new interval.
   - Otherwise, merge the overlapping intervals by updating the ending point using `Math.max(end, i[1])`.
5. Add the final merged interval to the result.
6. Convert the result list into a 2D array.

## Complexity Analysis

- **Time Complexity:** O(n log n)
  - Sorting takes O(n log n).
  - Traversing the intervals takes O(n).

- **Space Complexity:** O(n) for storing the merged intervals in the result list, excluding sorting overhead.

## Key Learnings

- Sorting intervals by their starting points makes it possible to process them from left to right.
- Two intervals overlap when the next interval's starting point is less than or equal to the current ending point.
- Use `Math.max()` to maintain the farthest ending point while merging.
- The ending boundary must never decrease during the merging of overlapping intervals.
- Intervals sharing a boundary, such as `[1,4]` and `[4,5]`, are considered overlapping.

## Important Edge Case

Input:
`[[1,10],[2,3],[4,5]]`

Output:
`[[1,10]]`

Even though the subsequent intervals have smaller ending points, the merged interval must retain the maximum ending point.

---

**Day 68 completed!** 🚀