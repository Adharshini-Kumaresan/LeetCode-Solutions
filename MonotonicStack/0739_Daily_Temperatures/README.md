# 739. Daily Temperatures

[Problem](https://leetcode.com/problems/daily-temperatures/) — Medium; Array / Monotonic Stack.

For each day, find the distance to the first later day with a strictly higher temperature, or zero if none exists.

Maintain a stack of unresolved day indices in non-increasing temperature order. When a warmer day arrives, pop cooler indices and record their distance. Each popped index has found its first warmer day because it was unresolved until now. Equal temperatures stay pending. Remaining indices retain zero.

Time O(n): each index is pushed once and popped at most once. Auxiliary space O(n), excluding output.

Example: [73,74,75,71,69,72,76,73] -> [1,1,4,2,1,1,0,0].
Equal temperatures: [70,70,71] -> [2,1,0]. Decreasing: [60,50,40] -> [0,0,0]. Single: [100] -> [0].

## Local verification (2026-12-15)
Run `javac Solution.java TestSolution.java` then `java TestSolution` in this directory.
Java 21.0.12.1: 10,006 checks passed, including five fixed cases, 10,000 seeded random comparisons against brute force, and a 100,000-element boundary case. LeetCode hidden tests and account submission are unverified.
