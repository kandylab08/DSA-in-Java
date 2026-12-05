# Day 70 – Non-overlapping Intervals

**LeetCode 435 – Medium**

## Problem
Given an array of intervals, find the minimum number of intervals that must be removed to make the remaining intervals non-overlapping.

## Approach: Greedy + Sorting

- Sort intervals based on their ending points in ascending order.
- Select the interval that finishes earliest.
- Maintain an `end` variable to track the ending point of the last retained interval.
- Iterate through the remaining intervals:
  - If the current interval starts before `end`, it overlaps with the previously retained interval. Increment the removal count.
  - Otherwise, retain the current interval and update `end`.
- Return the total number of removed intervals.

## Complexity Analysis

- **Time Complexity:** O(n log n)
  - Sorting takes O(n log n).
  - Traversing the intervals takes O(n).

- **Space Complexity:** O(1) auxiliary space, excluding sorting implementation details.

## Key Concepts Learned

- Greedy Algorithm
- Interval Scheduling
- Sorting by Endpoints
- Overlap Detection
- Earliest Finishing Time Strategy

## Important Learning

When two intervals overlap, prioritizing the interval that finishes earliest leaves the maximum possible room for accommodating future intervals.

**Key condition:**
```java
intervals[i][0] < end
```

Intervals that touch at their boundaries are considered non-overlapping. For example, `[2,3]` and `[3,4]` can coexist.

## Day 70 Takeaway

Instead of trying to find which intervals should be removed directly, think about maximizing the number of intervals we can retain.

The minimum removals are:

`Total Intervals - Maximum Non-overlapping Intervals`
