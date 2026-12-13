# 560. Subarray Sum Equals K

[Problem](https://leetcode.com/problems/subarray-sum-equals-k/) — Medium; Prefix Sum / Hash Map.

Count contiguous nonempty subarrays summing to k. If the current prefix is S, each earlier prefix equal to S-k identifies one valid subarray. Store frequencies, starting with zero occurring once to count subarrays beginning at index zero. Query before inserting the current prefix to avoid counting empty subarrays. Negative numbers are supported.

Expected time O(n), auxiliary space O(n).

Examples: [1,1,1], k=2 -> 2; [1,2,3], k=3 -> 2; [0,0,0], k=0 -> 6; [1,-1,1], k=0 -> 2; [5], k=5 -> 1; [5], k=0 -> 0.

Run javac Solution.java TestSolution.java and java TestSolution in this directory. Local Java 21.0.12.1 execution passed six explicit cases and 10,000 seeded random comparisons against a quadratic oracle. LeetCode judge and maximum-size tests are unverified.
