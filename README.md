# DSA in Java 🚀

Welcome to my **DSA-Java repository**, where I regularly upload my solutions to Data Structures and Algorithms problems from LeetCode.

This repository documents my problem-solving journey using Java, focusing on efficient algorithms, optimized approaches, and understanding time and space complexity.

## 🛠️ Languages & Tools

- **Language:** Java
- **IDE:** Visual Studio Code
- **Practice Platform:** LeetCode
- **Version Control:** Git & GitHub

---

## 📂 Repository Structure

```text
DSA-Java/
│
├── Problems/
│   ├── BestTimeToBuyAndSellStock.java
│   ├── BestTimeToBuyAndSellStockIII.java
│   ├── CheckKnightTourConfiguration.java
│   ├── CombinationSum.java
│   ├── CombinationSumII.java
│   ├── ContainerWithMostWater.java
│   ├── CountTheNumberOfInversions.java
│   ├── FindDuplicateNumber.java
│   ├── FourSum.java
│   ├── GroupAnagrams.java
│   ├── KadaneAlgorithm.java
│   ├── LargestRectangleInHistogram.java
│   ├── LinkedListCycle.java
│   ├── LinkedListCycleII.java
│   ├── LongestCommonPrefix.java
│   ├── LongestHappyPrefix.java
│   ├── LongestPalindromicSubstring.java
│   ├── LongestSubstring.java
│   ├── MajorityElement.java
│   ├── MedianOfTwoSortedArrays.java
│   ├── MergeIntervals.java
│   ├── MergeKSortedLists.java
│   ├── MergeSortedArray.java
│   ├── MiddleOfTheLinkedList.java
│   ├── MinimizedMaximumOfProductsDistributedToAnyStore.java
│   ├── MinimumWindowSubstring.java
│   ├── NQueens.java
│   ├── NextPermutation.java
│   ├── PalindromePartitioning.java
│   ├── PeakIndexInMountainArray.java
│   ├── PermutationInString.java
│   ├── PowXN.java
│   ├── ProductOfArrayExceptSelf.java
│   ├── RemoveAllOccurrencesOfSubstring.java
│   ├── ReverseInteger.java
│   ├── ReverseLinkedList.java
│   ├── ReversePairs.java
│   ├── ReverseWordsInString.java
│   ├── RomanToInteger.java
│   ├── Search2DMatrixII.java
│   ├── SearchA2DMatrix.java
│   ├── SearchInRotatedSortedArray.java
│   ├── SetMatrixZeroes.java
│   ├── SingleElementInSortedArray.java
│   ├── SingleNumber.java
│   ├── SlidingWindowMaximum.java
│   ├── SortAnArray.java
│   ├── SortColors.java
│   ├── SpiralMatrix.java
│   ├── SubarraySumEqualsK.java
│   ├── SubsetsII.java
│   ├── SubstringWithConcatenationOfAllWords.java
│   ├── SudokuSolver.java
│   ├── StringCompression.java
│   ├── ThreeSum.java
│   ├── ThreeSumClosest.java
│   ├── TrappingRainWater.java
│   ├── ValidAnagram.java
│   └── ValidPalindrome.java
│
└── README.md
```

---

## 📚 Problems Solved

### 1. Arrays & Two Pointers

| LeetCode # | Problem | Approach | Time Complexity | Space Complexity |
|---|---|---|---|---|
| 11 | Container With Most Water | Two Pointers | O(n) | O(1) |
| 15 | 3Sum | Sorting + Two Pointers | O(n²) | O(1)* |
| 16 | 3Sum Closest | Sorting + Two Pointers | O(n²) | O(1)* |
| 18 | 4Sum | Sorting + Two Pointers | O(n³) | O(1)* |
| 31 | Next Permutation | Two Pointers | O(n) | O(1) |
| 42 | Trapping Rain Water | Two Pointers | O(n) | O(1) |
| 53 | Maximum Subarray | Kadane's Algorithm | O(n) | O(1) |
| 56 | Merge Intervals | Sorting | O(n log n) | O(n) |
| 88 | Merge Sorted Array | Two Pointers | O(m+n) | O(1) |
| 121 | Best Time to Buy and Sell Stock | Greedy | O(n) | O(1) |
| 123 | Best Time to Buy and Sell Stock III | Dynamic Programming | O(n) | O(1) |
| 169 | Majority Element | Boyer-Moore Voting | O(n) | O(1) |
| 238 | Product of Array Except Self | Prefix & Suffix Product | O(n) | O(1)* |

### 2. Matrix Problems

| LeetCode # | Problem | Approach | Time Complexity | Space Complexity |
|---|---|---|---|---|
| 54 | Spiral Matrix | Simulation | O(m × n) | O(1)* |
| 73 | Set Matrix Zeroes | In-place Matrix Manipulation | O(m × n) | O(1) |
| 74 | Search a 2D Matrix | Binary Search | O(log(m × n)) | O(1) |
| 240 | Search a 2D Matrix II | Staircase Search | O(m+n) | O(1) |

### 3. Strings & Sliding Window

| LeetCode # | Problem | Approach | Time Complexity | Space Complexity |
|---|---|---|---|---|
| 3 | Longest Substring Without Repeating Characters | Sliding Window + HashSet | O(n) | O(min(n, character set)) |
| 5 | Longest Palindromic Substring | Expand Around Center | O(n²) | O(1) |
| 14 | Longest Common Prefix | Vertical Scanning | O(n × m) | O(1) |
| 30 | Substring with Concatenation of All Words | Sliding Window + HashMap | O(n × L) | O(k × L) |
| 76 | Minimum Window Substring | Sliding Window + Frequency Array | O(n+m) | O(1) |
| 125 | Valid Palindrome | Two Pointers | O(n) | O(1) |
| 151 | Reverse Words in a String | Split + Reverse | O(n) | O(n) |
| 239 | Sliding Window Maximum | Monotonic Deque | O(n) | O(k) |
| 242 | Valid Anagram | Character Frequency Array | O(n) | O(1) |
| 443 | String Compression | Two Pointers (Read & Write) | O(n) | O(1) |
| 567 | Permutation in String | Sliding Window + Frequency Array | O(n+m) | O(1) |
| 1392 | Longest Happy Prefix | KMP + LPS Array | O(n) | O(n) |
| 1910 | Remove All Occurrences of a Substring | StringBuilder (Stack Technique) | O(n × m) | O(n) |

### 4. Stack & Monotonic Stack

| LeetCode # | Problem | Approach | Time Complexity | Space Complexity |
|---|---|---|---|---|
| 84 | Largest Rectangle in Histogram | Monotonic Stack | O(n) | O(n) |

### 5. Sorting & Merge Sort

| LeetCode # | Problem | Approach | Time Complexity | Space Complexity |
|---|---|---|---|---|
| 75 | Sort Colors | Dutch National Flag Algorithm | O(n) | O(1) |
| 493 | Reverse Pairs | Modified Merge Sort | O(n log n) | O(n) |
| 912 | Sort an Array | Comparison-Based Sorting | O(n log n) | Depends on implementation |

### 6. Hashing & Prefix Sum

| LeetCode # | Problem | Approach | Time Complexity | Space Complexity |
|---|---|---|---|---|
| 560 | Subarray Sum Equals K | Prefix Sum + HashMap | O(n) | O(n) |

### 7. Hashing & Anagrams

| LeetCode # | Problem | Approach | Time Complexity | Space Complexity |
|---|---|---|---|---|
| 49 | Group Anagrams | HashMap + Sorting | O(n × k log k) | O(n × k) |

### 8. Bit Manipulation

| LeetCode # | Problem | Approach | Time Complexity | Space Complexity |
|---|---|---|---|---|
| 136 | Single Number | XOR | O(n) | O(1) |

### 9. Binary Exponentiation

| LeetCode # | Problem | Approach | Time Complexity | Space Complexity |
|---|---|---|---|---|
| 50 | Pow(x, n) | Binary Exponentiation | O(log n) | O(1) |

### 10. Cycle Detection

| LeetCode # | Problem | Approach | Time Complexity | Space Complexity |
|---|---|---|---|---|
| 141 | Linked List Cycle | Floyd's Cycle Detection (Fast & Slow Pointers) | O(n) | O(1) |
| 142 | Linked List Cycle II | Floyd's Cycle Detection + Cycle Entry Identification | O(n) | O(1) |
| 287 | Find the Duplicate Number | Floyd's Cycle Detection | O(n) | O(1) |

### 11. Mathematical Algorithms

| LeetCode # | Problem | Approach | Time Complexity | Space Complexity |
|---|---|---|---|---|
| 7 | Reverse Integer | Digit Extraction + Overflow Checking | O(log₁₀ n) | O(1) |
| 13 | Roman to Integer | Greedy + Right-to-Left Traversal | O(n) | O(1) |

### 12. Binary Search

| LeetCode # | Problem | Approach | Time Complexity | Space Complexity |
|---|---|---|---|---|
| 4 | Median of Two Sorted Arrays | Binary Search on Partition | O(log(min(m,n))) | O(1) |
| 33 | Search in Rotated Sorted Array | Modified Binary Search | O(log n) | O(1) |
| 540 | Single Element in a Sorted Array | Modified Binary Search | O(log n) | O(1) |
| 852 | Peak Index in a Mountain Array | Binary Search | O(log n) | O(1) |
| 2064 | Minimized Maximum of Products Distributed to Any Store | Binary Search on Answer + Greedy | O(m log M) | O(1) |

### 13. Linked Lists & Priority Queue

| LeetCode # | Problem | Approach | Time Complexity | Space Complexity |
|---|---|---|---|---|
| 23 | Merge k Sorted Lists | Priority Queue + Min Heap | O(N log k) | O(k) |
| 206 | Reverse Linked List | Iterative Reversal + Pointer Manipulation | O(n) | O(1) |
| 876 | Middle of the Linked List | Slow & Fast Pointers | O(n) | O(1) |

### 14. Backtracking & Recursion

| LeetCode # | Problem | Approach | Time Complexity | Space Complexity |
|---|---|---|---|---|
| 37 | Sudoku Solver | Backtracking + Constraint Checking | O(9^E) worst case | O(E) |
| 39 | Combination Sum | Backtracking + Recursion | Exponential (output-dependent) | O(target/minCandidate) |
| 40 | Combination Sum II | Backtracking + Sorting + Duplicate Handling | O(2ⁿ × n) | O(n) |
| 51 | N-Queens | Backtracking + Diagonal Tracking | O(n × n!) | O(n²)* |
| 90 | Subsets II | Sorting + Backtracking + Duplicate Handling | O(n × 2ⁿ) | O(n)* |
| 131 | Palindrome Partitioning | Backtracking + Palindrome Checking | O(n² × 2ⁿ) | O(n²)* |

### 15. Matrix Validation & Simulation

| LeetCode # | Problem | Approach | Time Complexity | Space Complexity |
|---|---|---|---|---|
| 2596 | Check Knight Tour Configuration | Coordinate Mapping + Simulation | O(n²) | O(n²) |

### 16. Dynamic Programming & Combinatorics

| LeetCode # | Problem | Approach | Time Complexity | Space Complexity |
|---|---|---|---|---|
| 3193 | Count the Number of Inversions | Dynamic Programming + Prefix Sum Optimization | O(n³) | O(n²) |

---

## 🧠 DSA Concepts Covered

### Arrays & Searching
- Arrays
- Two Pointers
- Sorting
- Binary Search
- Binary Search on Answer
- Binary Search on Partition
- Modified Binary Search
- Search in Rotated Arrays
- Mountain Array Search
- Matrix Traversal
- Matrix Manipulation
- Staircase Search
- In-place Array Modification
- Three Sum
- Three Sum Closest
- Four Sum
- K-Sum Problems
- Pair-Based Searching
- Duplicate Handling

### Sliding Window & Strings
- Sliding Window
- Fixed Size Sliding Window
- Variable Size Sliding Window
- String Manipulation
- StringBuilder
- Character Frequency Array
- Anagrams
- Vertical Scanning
- KMP Algorithm
- LPS Array
- Expand Around Center
- Palindrome Checking
- Monotonic Deque

### Hashing & Prefix Sum
- HashMap
- HashSet
- Prefix Sum
- Frequency Mapping
- Subarray Sum

### Sorting & Stack
- Merge Sort
- Dutch National Flag Algorithm
- Monotonic Stack
- Monotonic Deque
- Comparison-Based Sorting

### Mathematical & Bit Manipulation
- Bit Manipulation
- XOR
- Binary Exponentiation
- Roman Numeral Conversion
- Integer Overflow Handling
- Digit Extraction
- Floyd's Cycle Detection
- Boyer-Moore Voting Algorithm
- Kadane's Algorithm

### Linked Lists & Heaps
- Linked List
- Linked List Reversal
- Linked List Cycle Detection
- Cycle Entry Identification
- Floyd's Tortoise and Hare Algorithm
- Slow and Fast Pointers
- Pointer Manipulation
- In-place Pointer Manipulation
- Linked List Traversal
- Middle Node Detection
- Priority Queue
- Min Heap
- K-Way Merge

### Backtracking & Recursion
- Backtracking
- Recursion
- Constraint Satisfaction
- Decision Tree Exploration
- Diagonal Tracking
- Combination Sum
- Combination Sum II
- Subset Generation
- Duplicate Handling
- Palindrome Partitioning
- Sudoku Solving
- Pruning
- Recursion Tree

### Dynamic Programming
- State-Based Dynamic Programming
- Stock Buy/Sell DP
- Inversion Counting
- Prefix Sum Optimization
- Combinatorics

### Graph & Simulation Concepts
- Coordinate Mapping
- Knight Tour Validation
- Chessboard Simulation
- Valid Move Checking

---

## 📊 Progress Tracker

| Metric | Count |
|---|---:|
| Total Problems Solved | **59** |
| Programming Language | Java |
| Practice Platform | LeetCode |
| Main Folder | Problems |

---

## 🎯 Goals

- Strengthen DSA fundamentals.
- Solve problems across different difficulty levels.
- Improve time and space complexity optimization.
- Develop strong problem-solving skills.
- Master important DSA patterns.
- Prepare for technical interviews and coding assessments.
- Maintain consistency in problem-solving and GitHub contributions.

---

## 📌 Notes

- All solutions are implemented in Java.
- Each problem has its own separate `.java` file.
- Problem numbers refer to LeetCode.
- Each solution includes its problem name, approach, and complexity.
- Solutions are regularly updated as I continue learning.
- The repository covers multiple DSA patterns and problem-solving techniques.

---

⭐ **This repository represents my continuous journey of learning and mastering Data Structures and Algorithms using Java.**

*Note: Space complexity marked with `*` excludes returned output. Auxiliary space conventions may exclude output storage and implementation-specific sorting space.*