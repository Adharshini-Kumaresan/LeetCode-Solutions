# 198. House Robber

[LeetCode problem](https://leetcode.com/problems/house-robber/) — Medium — Dynamic Programming / Array.

Maximize the sum of selected nonadjacent houses. At each house, either skip it (oneBack) or take it plus the optimum two houses back (twoBack + money). The maximum is the optimum for the current prefix. Both initial states are zero. Only the previous two states are needed, so time is O(n) and auxiliary space is O(1).

## Tests
Run `javac Solution.java TestSolution.java && java TestSolution` in this directory.
On December 16, 2026, javac 21.0.12.1 compiled the solution and all 10,006 tests passed: six fixed cases and 10,000 seeded random arrays compared against exhaustive recursive choices. Fixed cases: [1,2,3,1] -> 4; [2,7,9,3,1] -> 12; [0] -> 0; [5] -> 5; [2,1] -> 2; [2,1,1,2] -> 4. Hidden judge tests and maximum-length arrays were not verified. No account submission.
