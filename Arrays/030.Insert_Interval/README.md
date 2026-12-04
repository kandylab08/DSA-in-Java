# Day 69 – Insert Interval

**Problem:** [LeetCode 57 – Insert Interval]

**Difficulty:** Medium

### Approach

Used a three-phase linear traversal to insert a new interval into an already sorted array of non-overlapping intervals.

1. **Add intervals before the new interval:** Add all intervals whose ending point is strictly smaller than the starting point of the new interval.
2. **Merge overlapping intervals:** Merge intervals whose starting point is less than or equal to the current ending point of the new interval. Dynamically update the starting and ending boundaries using `Math.min()` and `Math.max()`.
3. **Add remaining intervals:** Add the merged new interval, followed by all remaining intervals.

### Java Concepts Used
- ArrayList
- Two-pointer traversal
- Interval merging
- `Math.min()` and `Math.max()`
- Array conversion using `toArray()`

### Complexity Analysis
- **Time Complexity:** O(n) – Each existing interval is visited at most once.
- **Space Complexity:** O(n) – The result list stores the resulting intervals.

### Key Learning

Since the existing intervals are already sorted and non-overlapping, sorting is unnecessary.

The important observation is that the ending boundary of the new interval must be updated dynamically after every merge. This allows subsequent overlapping intervals to be detected correctly.

### Progress
- Day 69 completed.
- Solved independently in Java.
- Optimized linear-time solution.