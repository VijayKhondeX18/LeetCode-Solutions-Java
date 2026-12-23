Problem

Find the longest common prefix string among an array of strings.

If there is no common prefix, return an empty string.

Approach

Sort the array of strings alphabetically.

Take the first and last strings.

Compare their characters one by one.

Append matching characters to the result.

Stop when characters do not match.

Return the common prefix.

Example

Input:

strs = ["flower", "flow", "flight"]

Output:

"fl"

Complexity Analysis

Time Complexity: O(n log n + m)

Space Complexity: Depends on the sorting implementation.

Where:

n = Number of strings

m = Length of the shortest string.