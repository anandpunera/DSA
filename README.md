# DSA
data structures and algorithms problems in java and golang

## Java problems

| Topic | Problem | Folder | Time | Space |
|---|---|---|---|---|
| Graphs (multi-source BFS) | Rotting Oranges (LC 994) | `java/puntech/dsa/rotting_oranges` | O(rows·cols) | O(rows·cols) |
| Sliding window | Longest Substring Without Repeating Characters (LC 3) | `java/puntech/dsa/longest_substring_without_repeating` | O(n) | O(alphabet) |
| Trees (recursion) | Lowest Common Ancestor of a Binary Tree (LC 236) | `java/puntech/dsa/lowest_common_ancestor` | O(n) | O(height) |
| Arrays (Kadane's) | Maximum Subarray (LC 53) | `java/puntech/dsa/maximum_subarray` | O(n) | O(1) |
| Arrays | Move Zeroes to Beginning | `java/puntech/dsa/move_zeroes_to_beginning` | O(n) | O(1) |

### Key points

- **Rotting Oranges:** put every rotten orange in the queue at once; each BFS level is one minute. Save the queue size before the inner loop. Stop when no fresh oranges remain. Return -1 if any fresh one is left.
- **Longest Substring:** map char → last index. On a repeat, `left = max(left, last + 1)`; the `max` stops left moving backwards (`"abba"`).
- **LCA:** return the node if it is null, p or q. If both subtrees return non-null, the current node is the answer; otherwise pass up the non-null side.
- **Maximum Subarray:** `current = max(num, current + num)`, `best = max(best, current)`. Start both at `nums[0]` so all-negative arrays work.
