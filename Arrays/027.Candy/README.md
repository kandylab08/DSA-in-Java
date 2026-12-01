# Day 66 – Candy

**Problem:** [LeetCode 135 – Candy]  
**Difficulty:** Hard  
**Topic:** Arrays, Greedy Algorithm

## Approach: Two-Pass Greedy

Used two traversals to satisfy both neighboring conditions while minimizing the total number of candies.

### 1. Left-to-Right Traversal
- Initialize every child with at least one candy.
- If the current child's rating is greater than the previous child's rating, assign one more candy than the previous child.
- This ensures the condition involving the left neighbor is satisfied.

### 2. Right-to-Left Traversal
- Traverse the array in reverse.
- If the current child's rating is greater than the next child's rating, ensure they receive at least one more candy than the next child.
- Use `Math.max()` to preserve any larger candy allocation made during the first traversal.

### Java Concepts Used
- Arrays
- `Arrays.fill()`
- Greedy Algorithm
- Two-Pass Traversal
- `Math.max()`

## Complexity Analysis

- **Time Complexity:** O(n) – Two linear traversals of the ratings array.
- **Space Complexity:** O(n) – An auxiliary candies array of size n.

## Key Learnings

- Sometimes a greedy decision made in one direction cannot account for conditions in the opposite direction.
- Two directional traversals can independently handle different constraints.
- `Math.max()` helps preserve previously satisfied conditions while updating allocations.
- Greedy algorithms can solve problems optimally without repeatedly reconsidering previous decisions.

**Day 66 completed!** 🚀