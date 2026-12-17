# Special Positions in a Binary Matrix

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an `m x n` binary matrix `mat`, return *the number of special positions in* `mat` *.* 

A position `(i, j)` is called **special** if `mat[i][j] == 1` and all other elements in row `i` and column `j` are `0` (rows and columns are **0-indexed**).

 

Original
Java
 **Example 1:** 

```
Input: mat = [[1,0,0],[0,0,1],[1,0,0]]
Output: 1
Explanation: (1, 2) is a special position because mat[1][2] == 1 and all other elements in row 1 and column 2 are 0.

```

 **Example 2:** 

```
Input: mat = [[1,0,0],[0,1,0],[0,0,1]]
Output: 3
Explanation: (0, 0), (1, 1) and (2, 2) are special positions.

```

 

 **Constraints:** 

- `m == mat.length`
- `n == mat[i].length`
- `1 <= m, n <= 100`
- `mat[i][j]` is either `0` or `1`.

## Solution

**Language:** Java  
**Runtime:** 5 ms (beats 14.79%)  
**Memory:** 46.7 MB (beats 45.95%)  
**Submitted:** 2026-12-17T17:26:17.933Z  

```java
class Solution {
    public int numSpecial(int[][] mat) {
        int count = 0;
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[0].length; j++) {
                if (mat[i][j] == 1) {
                    int rowCount = 0;
                    int colCount = 0;
                    for (int k = 0; k < mat[0].length; k++) {
                        if (mat[i][k] == 1) {
                            rowCount++;
                        }
                    }
                    for (int k = 0; k < mat.length; k++) {
                        if (mat[k][j] == 1) {
                            colCount++;
                        }
                    }
                    if (rowCount == 1 && colCount == 1) {
                        count++;
                    }
                }
            }
        }
        return count;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/special-positions-in-a-binary-matrix/)