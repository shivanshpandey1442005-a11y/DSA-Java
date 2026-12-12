# DSA in Java 🚀

A collection of Data Structures and Algorithms problems solved using **Java**, primarily from LeetCode.

This repository documents my problem-solving journey, focusing on understanding optimized approaches, writing clean code, and analyzing time and space complexity.

## 🎯 Goals

- Strengthen Data Structures and Algorithms fundamentals.
- Improve problem-solving and logical thinking.
- Understand optimized algorithms and their applications.
- Strengthen Java programming skills.
- Prepare for technical interviews and software engineering internships.

## 💻 Language & Tools

- **Language:** Java
- **IDE:** Visual Studio Code
- **Version Control:** Git & GitHub
- **Practice Platform:** LeetCode

---

## 📚 Problems Solved

### Arrays

| # | LeetCode Problem | Approach / Algorithm | Time Complexity | Space Complexity |
|---|---|---|---|---|
| 1 | Two Sum? | — | — | — |
| 11 | Container With Most Water | Two Pointers | O(n) | O(1) |
| 15 | 3Sum | Sorting + Two Pointers | O(n²) | O(1)* |
| 31 | Next Permutation | Array Manipulation | O(n) | O(1) |
| 53 | Maximum Subarray | Kadane's Algorithm | O(n) | O(1) |
| 54 | Spiral Matrix | Boundary Traversal | O(m × n) | O(1)* |
| 56 | Merge Intervals | Sorting + Interval Merging | O(n log n) | O(n) |
| 73 | Set Matrix Zeroes | In-place Matrix Marking | O(m × n) | O(1) |
| 74 | Search a 2D Matrix | Binary Search | O(log(m × n)) | O(1) |
| 75 | Sort Colors | Dutch National Flag Algorithm | O(n) | O(1) |
| 88 | Merge Sorted Array | Two Pointers (Backward Traversal) | O(m + n) | O(1) |
| 121 | Best Time to Buy and Sell Stock | Greedy | O(n) | O(1) |
| 136 | Single Number | Bit Manipulation (XOR) | O(n) | O(1) |
| 169 | Majority Element | Boyer-Moore Voting Algorithm | O(n) | O(1) |
| 238 | Product of Array Except Self | Prefix and Suffix Products | O(n) | O(1)* |
| 287 | Find the Duplicate Number | Floyd's Cycle Detection | O(n) | O(1) |
| 560 | Subarray Sum Equals K | Prefix Sum + HashMap | O(n) | O(n) |

### Strings

| # | LeetCode Problem | Approach / Algorithm | Time Complexity | Space Complexity |
|---|---|---|---|---|
| 3 | Longest Substring Without Repeating Characters | Sliding Window + HashSet | O(n) | O(min(n, character set)) |

### Binary Exponentiation

| # | LeetCode Problem | Approach / Algorithm | Time Complexity | Space Complexity |
|---|---|---|---|---|
| 50 | Pow(x, n) | Binary Exponentiation | O(log n) | O(1) |

---

## 📂 Repository Structure

```text
DSA-Java-GitHub/
│
├── Arrays/
│   ├── BestTimeToBuyAndSellStock.java
│   ├── ContainerWithMostWater.java
│   ├── FindDuplicateNumber.java
│   ├── KadaneAlgorithm.java
│   ├── LongestSubstring.java
│   ├── MajorityElement.java
│   ├── MergeIntervals.java
│   ├── MergeSortedArray.java
│   ├── NextPermutation.java
│   ├── PowXN.java
│   ├── ProductOfArrayExceptSelf.java
│   ├── SearchA2DMatrix.java
│   ├── SetMatrixZeroes.java
│   ├── SingleNumber.java
│   ├── SortColors.java
│   ├── SpiralMatrix.java
│   ├── SubarraySumEqualsK.java
│   └── ThreeSum.java
│
└── README.md
```

---

## 🧠 Concepts Covered

- Arrays and Strings
- Two Pointers
- Sliding Window
- Greedy Algorithms
- Sorting and Searching
- Binary Search
- Prefix Sum
- HashMap and HashSet
- Bit Manipulation
- Matrix Traversal
- Dutch National Flag Algorithm
- Kadane's Algorithm
- Boyer-Moore Voting Algorithm
- Floyd's Cycle Detection
- Binary Exponentiation

---

## 📈 Progress

I am continuously adding new solutions as I practice more problems.

Each solution focuses on:

1. Understanding the problem.
2. Selecting an appropriate algorithm.
3. Writing an optimized Java implementation.
4. Analyzing time complexity.
5. Analyzing space complexity.

**My goal is to focus on consistency, optimization, and strong problem-solving fundamentals rather than simply counting solved problems.**

---

*Learning, solving, and improving one problem at a time.* 🚀

---

### Notes

- `*` Space complexity excludes the output array/list where applicable.
- For Spiral Matrix, auxiliary space is O(1), excluding the returned result.
- For Product of Array Except Self, auxiliary space is O(1), excluding the output array.
- For 3Sum, auxiliary space excludes the output list; sorting may use implementation-dependent stack space.