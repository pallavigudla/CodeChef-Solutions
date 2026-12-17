# Pascal's Triangle II

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer `rowIndex`, return the `rowIndexth` (**0-indexed**) row of the **Pascal's triangle**.

In **Pascal's triangle**, each number is the sum of the two numbers directly above it as shown:

 

Original
Java
 **Example 1:** 

```
Input: rowIndex = 3
Output: [1,3,3,1]

```

 **Example 2:** 

```
Input: rowIndex = 0
Output: [1]

```

 **Example 3:** 

```
Input: rowIndex = 1
Output: [1,1]

```

 

 **Constraints:** 

- `0 <= rowIndex <= 33`

 

 **Follow up:** Could you optimize your algorithm to use only `O(rowIndex)` extra space?

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 24.03%)  
**Memory:** 42.3 MB (beats 16.41%)  
**Submitted:** 2026-12-17T17:14:05.017Z  

```java
class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<List<Integer>> result = new ArrayList<>();
        for (int i = 0; i <= rowIndex; i++) {
            List<Integer> row = new ArrayList<>();
            for (int j = 0; j <= i; j++) {
                if (j == 0 || j == i) {
                    row.add(1);
                }
                else {
                    int sum = result.get(i - 1).get(j - 1)
                            + result.get(i - 1).get(j);

                    row.add(sum);
                }
            }
            result.add(row);
        }
        return result.get(rowIndex);
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/pascals-triangle-ii/)