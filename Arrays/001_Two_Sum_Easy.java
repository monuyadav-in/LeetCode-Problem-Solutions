
package Arrays;

import java.util.HashMap;

// Question : 001_Two_Sum

// ==================== Problem Statement ============================
/*
Given an array of integers nums and an integer target,
return the indices of the two numbers such that they
add up to the target.

You may assume that each input has exactly one solution,
and you may not use the same element twice.

You can return the answer in any order.
*/


// ========================== Examples ==============================
/*
Example 1:
Input: nums = [2, 7, 11, 15], target = 9
Output: [0, 1]
Explanation: nums[0] + nums[1] = 2 + 7 = 9.

Example 2:
Input: nums = [3, 2, 4], target = 6
Output: [1, 2]
Explanation: nums[1] + nums[2] = 2 + 4 = 6.

Example 3:
Input: nums = [3, 3], target = 6
Output: [0, 1]
Explanation: nums[0] + nums[1] = 3 + 3 = 6.
*/


// ====================== Approach 1: Brute Force =====================
/*
Logic Process:

1. We use two nested loops to check every possible pair.
2. The first loop starts from index 0.
3. The second loop starts from i + 1 to avoid using
   the same element twice.
4. Check whether nums[i] + nums[j] == target.
5. If the condition is true, return both indices.
6. If no pair is found, return an empty array.

*/


// ========================= Brute Force Solution =====================
class Solution {

    public int[] twoSum(int[] nums, int target) {

        int n = nums.length;

        for (int i = 0; i < n; i++) {

            for (int j = i + 1; j < n; j++) {

                if (nums[i] + nums[j] == target) {
                    return new int[] {i, j};
                }
            }
        }

        return new int[] {};
    }
}


// ====================== Approach 2: Optimal =========================
/*
Logic Process (HashMap):

1. Create a HashMap to store array elements and their indices.
2. Traverse the array using a single loop.
3. Calculate the complement:

       complement = target - nums[i];

4. Check whether the complement already exists in the HashMap.
5. If it exists, return the index of the complement
   and the current index.
6. Otherwise, store the current element and its index
   in the HashMap.
7. If no pair is found, return an empty array.

Why HashMap?

Instead of checking every possible pair, we store
previously visited elements and search for the required
complement in O(1) average time.
*/


// ======================== Optimal Solution ==========================
class SolutionOptimal {

    public int[] twoSum(int[] nums, int target) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            int complement = target - nums[i];

            // Check whether the complement exists
            if (map.containsKey(complement)) {
                return new int[] {map.get(complement), i};
            }

            // Store current element and its index
            map.put(nums[i], i);
        }

        return new int[] {};
    }
}


// ======================= Dry Run (Optimal) ==========================
/*
Input:
nums = [2, 7, 11, 15]
target = 9

Step 1:
i = 0
nums[i] = 2
complement = 9 - 2 = 7

7 is not present in HashMap.
Store: {2 = 0}

Step 2:
i = 1
nums[i] = 7
complement = 9 - 7 = 2

2 is already present in HashMap.

Return: [0, 1]

Output: [0, 1]
*/


// ================= Time & Space Complexity =========================
/*
Brute Force Approach:

Time Complexity: O(n^2)
    - Two nested loops check all possible pairs.

Space Complexity: O(1)
    - No extra data structure is used.


Optimal Approach (HashMap):

Time Complexity: O(n) average
    - We traverse the array only once.
    - HashMap containsKey() and put() take O(1) average time.

Space Complexity: O(n)
    - HashMap can store up to n elements.


======================= Final Comparison =============================

Approach          Time Complexity       Space Complexity

Brute Force           O(n^2)                  O(1)
HashMap               O(n) average            O(n)


======================= Key Concepts ================================

1. Array Traversal
2. Nested Loops
3. HashMap
4. Complement Technique
5. Time and Space Complexity


======================= Interview Notes ==============================

Q1. Why do we use j = i + 1 in Brute Force?

Ans: To avoid checking the same element twice and
     prevent duplicate pairs.

Q2. Why do we check containsKey() before put()?

Ans: To ensure that we use two different array elements.
     It also handles duplicate values correctly.

Q3. Why do we store the index in HashMap?

Ans: Because the problem asks us to return the indices
     of the elements, not their values.

Q4. Can we solve Two Sum using Sorting and Two Pointers?

Ans: Yes, but sorting changes the original indices.
     We need to preserve the original indices using
     value-index pairs.

Q5. Which approach is optimal?

Ans: HashMap approach because it takes O(n) average
     time compared to O(n^2) in Brute Force.
*/
