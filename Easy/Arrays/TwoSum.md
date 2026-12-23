# Two Sum Problem – Approaches & Logic

## 1. Brute Force Approach

### Logic

The Brute Force approach uses two nested loops to check every possible pair of numbers in the array.

**Steps:**

1. Start with the first element of the array.
2. Use a second loop to check all the elements that come after it.
3. Add both numbers.
4. Check whether their sum is equal to the given target.
5. If the sum matches the target, return the indices of both numbers.
6. If the sum does not match, continue checking the next pair.
7. Repeat until the correct pair is found or all pairs are checked.

### Example

Array: `[2, 7, 11, 15]`

Target: `9`

- Pick 2 and check with 7 → 2 + 7 = 9.
- The target is matched.
- Return indices `[0, 1]`.

### Complexity Analysis

- Time Complexity: O(n²)
- Space Complexity: O(1)

---

## 2. HashMap Approach (Optimized)

### Logic

The HashMap approach stores previously visited array elements along with their indices.

Instead of checking every possible pair, it calculates the required number and checks whether that number already exists in the HashMap.

**Important Formula:**

`Required Number = Target - Current Number`

### Steps

1. Create a HashMap to store array elements and their indices.
2. Traverse the array from the beginning.
3. Pick the current element.
4. Calculate the required number by subtracting the current element from the target.
5. Check whether the required number already exists in the HashMap.
6. If it exists, return the index of the required number and the current index.
7. If it does not exist, store the current element and its index in the HashMap.
8. Continue until the required pair is found or the array ends.

### Example

Array: `[2, 7, 11, 15]`

Target: `9`

**Step 1:**

- Current number = 2
- Required number = 9 - 2 = 7
- 7 is not present in HashMap.
- Store 2 with index 0.

**Step 2:**

- Current number = 7
- Required number = 9 - 7 = 2
- 2 is already present in HashMap.
- Return indices `[0, 1]`.

### Complexity Analysis

- Time Complexity: O(n) average
- Space Complexity: O(n)

---

## 3. Difference Between Both Approaches

| Brute Force | HashMap |
|---|---|
| Uses two nested loops. | Uses a single loop. |
| Checks every possible pair. | Searches for the required number. |
| Does not require extra data structures. | Uses HashMap to store elements and indices. |
| Time complexity is O(n²). | Average time complexity is O(n). |
| Slower for large arrays. | Faster for large arrays. |

## 4. Key Learning

- Brute Force helps understand the basic problem-solving logic.
- HashMap helps optimize the solution.
- HashMap stores elements as key-value pairs.
- `Target - Current Number` gives the required number.
- Always check whether the required number exists before storing the current element.

**Conclusion:** Brute Force checks all possible pairs, while HashMap efficiently finds the required pair by storing previously visited elements. 
