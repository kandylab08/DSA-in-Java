# Day 67 – Queue Reconstruction by Height

**LeetCode 406 | Medium | Greedy | Sorting | ArrayList**

## Problem
Given an array of people where `people[i] = [h, k]` represents a person's height and the number of people with height greater than or equal to theirs standing before them, reconstruct the original queue.

## Approach: Greedy + Sorting + Indexed Insertion

1. Sort people by height in descending order.
2. If two people have the same height, sort them by `k` in ascending order.
3. Create an empty `ArrayList`.
4. Iterate through the sorted array and insert each person at index `k` using `list.add(p[1], p)`.
5. Convert the list into a 2D array and return it.

## Complexity Analysis

- **Time Complexity:** O(n²)
  - Sorting takes O(n log n).
  - ArrayList indexed insertion takes O(n) in the worst case.
  - Repeated insertions result in O(n²) overall complexity.

- **Space Complexity:** O(n) for the resulting ArrayList.

## Key Learnings

- Understanding how processing order simplifies greedy problems.
- Sorting by multiple criteria using a custom comparator.
- Using `ArrayList.add(index, element)` for indexed insertion.
- Previously inserted people have heights greater than or equal to the current person.
- Inserting a person at index `k` ensures exactly `k` qualifying people are ahead of them.
- Equal-height people must be processed in ascending order of `k`.

## Pattern Learned

**Greedy + Sorting + Indexed Insertion**

The key observation was that sorting people by descending height allows us to reconstruct the queue by directly inserting each person at their required index.

---

**Day 67 Completed! 🚀**