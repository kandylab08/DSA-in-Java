## Day 76 – Maximum Length of Pair Chain

**LeetCode Problem:** [646. Maximum Length of Pair Chain]

**Topic:** Greedy, Sorting, Interval Scheduling

### Approach
- Sort all pairs in ascending order of their ending values.
- Initialize the chain length to 1 and keep track of the ending value of the last selected pair.
- Traverse the sorted pairs.
- Select a pair only if its starting value is strictly greater than the ending value of the previously selected pair.
- Update the ending value and increment the chain length whenever a pair is selected.

### Java Concepts Used
- Custom sorting using `Arrays.sort()` and a comparator.
- Greedy interval selection.
- Maintaining the ending point of the last selected pair.

### Complexity Analysis
- **Time Complexity:** O(n log n) – Sorting takes O(n log n), followed by a linear traversal.
- **Space Complexity:** O(log n) approximately – Auxiliary sorting space.

### Key Learning
Choosing the pair that finishes earliest leaves maximum room for subsequent pairs, allowing us to construct the longest possible chain.

**Greedy Insight:** Finish early to leave maximum flexibility for future choices.