# Day 75 – Minimum Number of Arrows to Burst Balloons

**LeetCode 452 | Medium | Greedy | Sorting | Intervals**

## Problem
Given a collection of balloon intervals, find the minimum number of vertical arrows required to burst all balloons.

Each balloon is represented by an interval `[xstart, xend]`. An arrow shot at coordinate `x` bursts every balloon whose interval contains `x`.

## Approach – Greedy with Interval Intersection

1. Sort the intervals by their starting coordinates.
2. Initialize the current intersection's ending coordinate using the first interval's ending coordinate.
3. Traverse the remaining intervals:
   - If the current interval starts after the existing intersection ends, the intervals cannot share an arrow. Increment the arrow count and start a new intersection.
   - Otherwise, the intervals overlap. Update the intersection's ending coordinate using `Math.min(end, points[i][1])`.
4. Add one final arrow for the last group.

### Important Observation
We maintain the common intersection of overlapping intervals rather than simply tracking the ending coordinate of the previous interval.

Since balloon intervals are inclusive, intervals such as `[1,5]` and `[5,8]` can be burst using one arrow at coordinate `5`.

Therefore, we use `points[i][0] > end` rather than `points[i][0] >= end`.

## Complexity Analysis

- **Time Complexity:** O(n log n) – Sorting takes O(n log n), followed by a linear traversal.
- **Space Complexity:** O(log n) auxiliary space typically for Java's sorting implementation.

## Key Concepts Learned
- Greedy algorithm
- Interval sorting
- Maintaining common interval intersections
- Handling inclusive interval boundaries
- Making locally optimal decisions to achieve a global minimum

## Reflection
Initially, the important observation was understanding that we don't need to choose an individual balloon to burst. Instead, we can maintain the common intersection of overlapping balloons and shoot one arrow anywhere within that intersection.

This problem strengthened my understanding of greedy algorithms and interval-based problem solving.

**Day 75 completed! 🚀**