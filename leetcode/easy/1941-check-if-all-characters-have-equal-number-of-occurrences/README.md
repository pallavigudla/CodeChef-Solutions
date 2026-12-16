# Check if All Characters Have Equal Number of Occurrences

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string `s`, return `true` *if* `s` *is a  **good**  string, or* `false` *otherwise*.

A string `s` is  **good**  if  **all**  the characters that appear in `s` have the  **same**  number of occurrences (i.e., the same frequency).

 

Original
Java
 **Example 1:** 

```
Input: s = "abacbc"
Output: true
Explanation: The characters that appear in s are 'a', 'b', and 'c'. All characters occur 2 times in s.

```

 **Example 2:** 

```
Input: s = "aaabb"
Output: false
Explanation: The characters that appear in s are 'a' and 'b'.
'a' occurs 3 times while 'b' occurs 2 times, which is not the same number of times.

```

 

 **Constraints:** 

- 1 <= s.length <= 1000
- s consists of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 64.04%)  
**Memory:** 42.5 MB (beats 79.51%)  
**Submitted:** 2026-12-16T16:18:38.146Z  

```java

class Solution {
    public boolean areOccurrencesEqual(String s) {
        int[] arr = new int[26];
        for (int i = 0; i < s.length(); i++) {
            arr[s.charAt(i) - 'a']++;
        }
        int count = 0;
        for (int i = 0; i < 26; i++) {
            if (arr[i] > 0) {
                if (count == 0) {
                    count = arr[i];
                }
                else if (count != arr[i]) {
                    return false;
                }
            }
        }
        return true;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/check-if-all-characters-have-equal-number-of-occurrences/)