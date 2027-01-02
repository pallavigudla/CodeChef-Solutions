# Different Ways to Add Parentheses

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string `expression` of numbers and operators, return *all possible results from computing all the different possible ways to group numbers and operators*. You may return the answer in **any order**.

The test cases are generated such that the output values fit in a 32-bit integer and the number of different results does not exceed `104`.

 

Original
Java
 **Example 1:** 

```
Input: expression = "2-1-1"
Output: [0,2]
Explanation:
((2-1)-1) = 0 
(2-(1-1)) = 2

```

 **Example 2:** 

```
Input: expression = "2 *3-4* 5"
Output: [-34,-14,-10,-10,10]
Explanation:
(2 *(3-(4* 5))) = -34 
((2 *3)-(4* 5)) = -14 
((2 *(3-4))* 5) = -10 
(2 *((3-4)* 5)) = -10 
(((2 *3)-4)* 5) = 10

```

 

 **Constraints:** 

- `1 <= expression.length <= 20`
- `expression` consists of digits and the operator `'+'`, `'-'`, and `'*'`.
- All the integer values in the input expression are in the range `[0, 99]`.
- The integer values in the input expression do not have a leading `'-'` or `'+'` denoting the sign.

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 49.42%)  
**Memory:** 44.4 MB (beats 7.85%)  
**Submitted:** 2027-01-02T12:16:58.819Z  

```java
import java.util.*;

class Solution {
    public List<Integer> diffWaysToCompute(String expression) {
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < expression.length(); i++) {
            char ch = expression.charAt(i);
            if (ch == '+' || ch == '-' || ch == '*') {
                List<Integer> left =
                    diffWaysToCompute(expression.substring(0, i));
                List<Integer> right =
                    diffWaysToCompute(expression.substring(i + 1));
                for (int a : left) {
                    for (int b : right) {
                        if (ch == '+')
                            result.add(a + b);
                        else if (ch == '-')
                            result.add(a - b);
                        else
                            result.add(a * b);
                    }
                }
            }
        }
        if (result.isEmpty())
            result.add(Integer.parseInt(expression));
        return result;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/different-ways-to-add-parentheses/)