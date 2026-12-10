# Average Salary Excluding the Minimum and Maximum Salary

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given an array of  **unique**  integers `salary` where `salary[i]` is the salary of the `ith` employee.

Return  *the average salary of employees excluding the minimum and maximum salary*. Answers within `10-5` of the actual answer will be accepted.

 

Original
Java
 **Example 1:** 

```
Input: salary = [4000,3000,1000,2000]
Output: 2500.00000
Explanation: Minimum salary and maximum salary are 1000 and 4000 respectively.
Average salary excluding minimum and maximum salary is (2000+3000) / 2 = 2500

```

 **Example 2:** 

```
Input: salary = [1000,2000,3000]
Output: 2000.00000
Explanation: Minimum salary and maximum salary are 1000 and 3000 respectively.
Average salary excluding minimum and maximum salary is (2000) / 1 = 2000

```

 

 **Constraints:** 

- 3 <= salary.length <= 100
- 1000 <= salary[i] <= 106
- All the integers of salary are unique.

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 45 MB (beats 86.04%)  
**Submitted:** 2026-12-10T16:39:56.673Z  

```java
class Solution {
    public double average(int[] salary) {
        int max =0;
        int min = Integer.MAX_VALUE;
        int sum =0;
        for(int i =0;i<salary.length;i++){
             if(max < salary[i]) {
                max = salary[i];
            }
        }
         for(int i = 0; i < salary.length; i++) {
            if(min > salary[i]) {
                min = salary[i];
            }
        }
        int c = salary.length-2;
         for(int i = 0; i < salary.length; i++) {
            sum += salary[i];
        }
        int remaining = sum - max - min;
        return (double) remaining / c;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/average-salary-excluding-the-minimum-and-maximum-salary/)