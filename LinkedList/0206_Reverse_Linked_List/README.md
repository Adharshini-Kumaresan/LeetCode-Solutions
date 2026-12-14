# 206. Reverse Linked List

[LeetCode problem](https://leetcode.com/problems/reverse-linked-list/) — Easy; Linked List.

Reverse a singly linked list in place. Save the next node before redirecting the current node's next pointer to the reversed prefix. Advance both pointers; previous is the new head when current becomes null.

Time O(n), auxiliary space O(1). LeetCode supplies ListNode; the local test file supplies a minimal stand-in.

| Input | Expected |
|---|---|
| [1,2,3,4,5] | [5,4,3,2,1] |
| [1,2] | [2,1] |
| [] | [] |
| [7] | [7] |
| [2,2,2] | [2,2,2] |
| [-1,0,1] | [1,0,-1] |

Run `javac Solution.java TestSolution.java` and `java TestSolution` in this directory. Locally executed with javac 21.0.12.1: all six explicit and 10,000 seeded randomized cases passed, checking node identity, values and null termination. Hidden LeetCode tests and maximum-length input not verified; no account submission.
