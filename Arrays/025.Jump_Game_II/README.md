# Day 64 – Jump Game II

**LeetCode:** [45. Jump Game II]
**Difficulty:** Medium  
**Topic:** Greedy, Arrays

## Problem
Given an integer array `nums`, where each element represents the maximum jump length from that position, find the minimum number of jumps required to reach the last index.

It is guaranteed that the last index is reachable.

## Approach – Greedy (Range-Based Traversal)

- Maintain `permit` to track the farthest index reachable.
- Use `limit` to mark the boundary of the current jump range.
- Iterate through all indices within the current range and update `permit` whenever a farther position is discovered.
- Once the current range is completely explored, move `index` to the previous boundary and increment the jump count.
- Repeat until the farthest reachable position covers the last index.

The key observation is that we should explore the entire current reachable range before committing to the next jump. This ensures that we choose the position offering the maximum possible reach.

## Complexity Analysis

- **Time Complexity:** O(n) – Each index is examined at most once.
- **Space Complexity:** O(1) – Only a constant amount of extra space is used.

## Key Learnings

- Understood range-based Greedy traversal.
- Learned to distinguish the current reachable boundary from the farthest position discovered.
- Understood why the jump count should increase only after exploring the entire current range.
- Connected the Greedy concepts of Jump Game (LeetCode 55) and Jump Game II (LeetCode 45).

**Key Takeaway:** Explore the entire current jump range, find the farthest possible reach, and then commit to the next jump.
