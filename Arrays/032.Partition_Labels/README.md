# Day 72 – Partition Labels

**LeetCode 763 – Partition Labels**

**Difficulty:** Medium  
**Topic:** Greedy, Strings

## Problem
Given a string `s`, partition it into as many parts as possible such that each letter appears in at most one part. Return a list containing the size of each partition.

## Approach: Greedy (Last Occurrence)

1. Create an integer array `lastSeen` of size 26 to store the last occurrence of every character.
2. Traverse the string and populate the last occurrence indices.
3. Initialize `start = 0` and `end` with the last occurrence of the first character.
4. Traverse the string while dynamically expanding `end` using the last occurrence of each encountered character.
5. When the current index exceeds `end`, the current partition is complete. Add its length to the result and start a new partition.
6. Add the final partition length after traversal.

## Java Concepts Used
- Character frequency indexing using `char - 'a'`
- Greedy boundary expansion
- Array traversal
- ArrayList

## Complexity Analysis

- **Time Complexity:** O(n) – Two traversals of the string.
- **Space Complexity:** O(1) – Fixed-size array of 26 elements, excluding the output list.

## Key Learnings
- Recognized the connection between Partition Labels and Merge Intervals.
- Learned that storing only the last occurrence of each character is sufficient.
- Understood greedy boundary expansion.
- A partition can only end when every character within it has its last occurrence inside that partition.

**Status:** Solved ✅